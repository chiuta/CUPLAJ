import Foundation
#if canImport(Darwin)
import Darwin
#endif

public final class Peer {
    public let id: String
    public var conn: Conn?
    public var name = ""
    public var role = "spectator"
    public var number = ""
    public var group = ""
    public var tok = ""
    public var line = 0
    public var slot = 0
    public var src = 0
    public var callId = 0
    public var listening = false
    public var talking = false
    public var silent = false
    public var offhook = false
    public var muted = false
    public var bat = -1
    public var zone = 0
    public var zoneAt: Int64 = 0
    public var nMsgs = 0
    public var nCalls = 0
    public var nZones = 0
    public var fx = ""
    public var noise = 0
    public var coins = 0
    public var coinSet = false
    public var nListen = 0
    public var nKnock = 0
    public var nYield = 0
    public var era = 0
    public var listenAt: Int64 = 0
    public var knockAt: Int64 = 0
    var recs = [CallRec]()
    func rec(_ num: String, _ name: String, _ secs: Int, _ kind: String) {
        if recs.count < 60 { recs.append(CallRec(num: num, name: name, secs: secs, kind: kind)) }
    }
    public var p2p = false
    public var udp: sockaddr_in?
    public var local = false
    public var smsgw = false
    public var lan = ""
    public var seen: Int64 = nowMs()
    private var winStart: Int64 = 0
    private var jsonCnt = 0
    private var audCnt = 0

    public init(_ id: String) { self.id = id }
    public var online: Bool { conn?.open == true }

    /// Rate limit: kind 0 = JSON (40/s), 1 = audio (90/s).
    func allow(_ kind: Int, _ now: Int64) -> Bool {
        if now - winStart >= 1000 { winStart = now; jsonCnt = 0; audCnt = 0 }
        if kind == 0 { jsonCnt += 1; return jsonCnt <= 40 }
        audCnt += 1
        return audCnt <= 90
    }
}

/// One line of the telephone bill: kind = out, in, missed, noans, listen.
struct CallRec { let num: String; let name: String; let secs: Int; let kind: String }

final class Call {
    let id: Int
    var a: Peer
    var b: Peer
    var blind = false
    var ansA = false
    var ansB = false
    var connected = false
    let t0 = nowMs()
    var tConn: Int64 = 0
    var listeners = [Peer]()
    var p2pKey: Data?
    init(id: Int, a: Peer, b: Peer) { self.id = id; self.a = a; self.b = b }
    func members() -> [Peer] { [a, b] }
}

private final class Fail { var n = 0; var first: Int64 = 0; var until: Int64 = 0 }
private final class Poll {
    let id: String, q: String, opts: [String], rec: Set<String>
    var votes = [String: Int]()
    init(id: String, q: String, opts: [String], rec: Set<String>) { self.id = id; self.q = q; self.opts = opts; self.rec = rec }
}
private final class MeterState {
    let id: String, kind: String, rec: Set<String>
    var vals = [String: Int]()
    init(id: String, kind: String, rec: Set<String>) { self.id = id; self.kind = kind; self.rec = rec }
}
private final class Chain {
    let id: String, orig: String, order: [String]
    var hop = 0
    var texts = [String]()
    init(id: String, orig: String, order: [String]) { self.id = id; self.orig = orig; self.order = order }
}
private final class Secret {
    let phrase: String, rec: Set<String>
    var solved = false
    var tries = [String: Int]()
    init(phrase: String, rec: Set<String>) { self.phrase = phrase; self.rec = rec }
}

/// The hub runs on the Regie phone. It is the exchange: numbers, calls, party lines, messages, cues, audio routing.
/// All state changes happen under one recursive lock. (Direct P2P audio is negotiated by the hub;
/// relayed audio is the fallback when the direct path cannot be established.)
public final class Hub {
    private let key: Data?
    public var idleTimeoutMs = 60000
    private let hubName: String
    private let pin: String
    private let room: String
    private let port: Int
    private let trustLoopback: Bool
    private let lock = NSRecursiveLock()
    private var peers = [String: Peer]()
    private var order = [String]()
    private var calls = [Int: Call]()
    private var callSeq = 0, lineSeq = 0, srcSeq = 0, nReg = 0, nAct = 0, nSpec = 0
    private var allowListen = true, clickOnJoin = true, peerMsg = true
    private var congest = 0, trace = 0, showNo = 1
    private var gapOn = false
    private var coinsOn = false, coinStart = 3
    private var opOn = false
    private final class OpReq { let id: Int; let from: Peer; let to: String; let at = nowMs(); init(_ i: Int, _ f: Peer, _ t: String) { id = i; from = f; to = t } }
    private var opQ = [OpReq]()
    private var opSeq = 0
    private var sockets = [(String, String)]()
    private var services = [(String, String, String)]()   // (number, name, spoken text)
    private var cross = Set<String>()                      // "idA|idB" pairs of phones with crossed lines
    /// Seconds out of every 7 during which the foreign call is heard (public for tests).
    public var crossDuty = 3
    private var bottles = [(Int, String)]()
    private var bottled = Set<String>()
    public var p2pMode = 1
    private var log = [String]()
    public var ringTimeoutMs: Int64 = 40000
    public var onPersist: ((String) -> Void)?
    public private(set) var error: String?
    public var lockLoopback = false
    private var listenFd: Int32 = -1
    private var running = false
    private var rules = [Rule]()
    private var fired = [String: Int64]()
    private var poll: Poll?
    private var pollSeq = 0
    private var meter: MeterState?
    private var meterSeq = 0
    private let startedAt = nowMs()
    private var cueCount = 0
    private var chain: Chain?
    private var secret: Secret?
    private var tapeFrames = [Data]()
    private var tapeBytes = 0
    private var tapeSrc: String?
    private var tapePlaying = false
    private var tapeUntil: Int64 = 0
    private var waves = 0
    private var fails = [String: Fail]()
    private var conns = [String: Int]()
    private var preauth = 0
    private var smsWinStart: Int64 = 0
    private var smsCount = 0

    public init(hubName: String, pin: String, room: String = "", port: Int = PORT, restore: String? = nil, trustLoopback: Bool = true, netKey: String = "") {
        self.key = Sec.deriveKey(netKey)
        self.hubName = String(hubName.replacingOccurrences(of: "|", with: " ").prefix(40))
        self.pin = pin
        self.room = room
        self.port = port
        self.trustLoopback = trustLoopback
        if let r = restore, !r.isEmpty, let o = parseJSON(Data(r.utf8)) { restoreState(o) }
    }

    // ------------------------------------------------------------------ lifecycle

    public func start() {
        lock.lock(); defer { lock.unlock() }
        if running { return }
        running = true
        spawn { [self] in acceptLoop() }
        spawn { [self] in beaconLoop() }
        spawn { [self] in rendezvousLoop() }
        spawn { [self] in
            while isRunning() {
                Thread.sleep(forTimeInterval: 1)
                lock.lock(); sweep(); lock.unlock()
            }
        }
    }

    private func isRunning() -> Bool { lock.lock(); defer { lock.unlock() }; return running }

    public func stop() {
        lock.lock()
        running = false
        let fd = listenFd
        listenFd = -1
        let cs = peers.values.compactMap { $0.conn }
        lock.unlock()
        if fd >= 0 { Darwin.close(fd) }
        for c in cs { c.close() }
    }

    private func spawn(_ f: @escaping () -> Void) {
        let t = Thread(block: f)
        t.start()
    }

    // ------------------------------------------------------------------ persistence

    private func plist() -> [Peer] { order.compactMap { peers[$0] } }

    private func exportState() -> String {
        let arr: [Any] = plist().map { q in
            jo(["id": q.id, "name": q.name, "role": q.role, "number": q.number, "group": q.group, "tok": q.tok,
                "line": q.line, "slot": q.slot, "src": q.src, "muted": q.muted])
        }
        return jsonString(jo(["peers": arr, "nReg": nReg, "nAct": nAct, "nSpec": nSpec, "lineSeq": lineSeq, "srcSeq": srcSeq,
                              "listen": allowListen, "click": clickOnJoin, "peerMsg": peerMsg, "p2p": p2pMode,
                              "congest": congest, "gapOn": gapOn, "opOn": opOn, "trace": trace, "showNo": showNo, "coinsOn": coinsOn, "coinStart": coinStart,
                              "sockets": sockets.map { jo(["id": $0.0, "num": $0.1]) } as [Any],
                              "services": services.map { jo(["num": $0.0, "name": $0.1, "text": $0.2]) } as [Any],
                              "bottles": bottles.map { jo(["s": $0.0, "x": $0.1]) } as [Any]]))
    }

    private func restoreState(_ o: JSONObject) {
        nReg = o.optInt("nReg"); nAct = o.optInt("nAct"); nSpec = o.optInt("nSpec")
        lineSeq = o.optInt("lineSeq"); srcSeq = o.optInt("srcSeq")
        allowListen = o.optBool("listen", true)
        p2pMode = o.optInt("p2p", 1)
        clickOnJoin = o.optBool("click", true)
        peerMsg = o.optBool("peerMsg", true)
        congest = min(max(o.optInt("congest"), 0), 100)
        gapOn = o.optBool("gapOn")
        trace = min(max(o.optInt("trace"), 0), 3)
        showNo = min(max(o.optInt("showNo", 1), 1), 100000)
        coinsOn = o.optBool("coinsOn")
        coinStart = min(max(o.optInt("coinStart", 3), 0), 20)
        opOn = o.optBool("opOn")
        setSockets(o.optArray("sockets"))
        setServices(o.optArray("services"))
        for e in (o.optArray("bottles") ?? []).prefix(200) {
            if let j = e as? JSONObject { bottles.append((j.optInt("s"), cleanText(j.optString("x"), 200))) }
        }
        for e in o.optArray("peers") ?? [] {
            guard let j = e as? JSONObject else { continue }
            let id = j.optString("id")
            if id.isEmpty { continue }
            let p = Peer(id)
            p.name = j.optString("name"); p.role = j.optString("role", "spectator"); p.number = j.optString("number")
            p.group = j.optString("group"); p.tok = j.optString("tok"); p.line = j.optInt("line"); p.slot = j.optInt("slot")
            p.src = j.optInt("src"); p.muted = j.optBool("muted")
            peers[id] = p
            order.append(id)
        }
    }

    private func persist() { if let cb = onPersist { cb(exportState()) } }

    // ------------------------------------------------------------------ log

    private func logEvent(_ s: String) {
        let f = DateFormatter()
        f.dateFormat = "HH:mm:ss"
        let line = f.string(from: Date()) + "  " + s
        log.append(line)
        while log.count > 300 { log.removeFirst() }
        let j = jo(["t": "log", "line": line])
        for q in plist() where q.role == "regie" && q.online { sendTo(q, j) }
    }

    private func label(_ p: Peer) -> String { p.name + " (" + p.number + ")" }
    private func isStaff(_ p: Peer) -> Bool { p.role == "regie" || p.role == "actor" }

    // ------------------------------------------------------------------ network

    private func acceptLoop() {
        let fd = socket(AF_INET, SOCK_STREAM, 0)
        if fd < 0 { error = "socket"; return }
        var one: Int32 = 1
        setsockopt(fd, SOL_SOCKET, SO_REUSEADDR, &one, socklen_t(MemoryLayout<Int32>.size))
        var tv = timeval(tv_sec: 1, tv_usec: 0)
        setsockopt(fd, SOL_SOCKET, SO_RCVTIMEO, &tv, socklen_t(MemoryLayout<timeval>.size))
        var addr = sockaddr_in()
        addr.sin_family = sa_family_t(AF_INET)
        addr.sin_port = in_port_t(UInt16(port).bigEndian)
        addr.sin_addr = in_addr(s_addr: INADDR_ANY.bigEndian)
        let br = withUnsafePointer(to: &addr) { p in
            p.withMemoryRebound(to: sockaddr.self, capacity: 1) { bind(fd, $0, socklen_t(MemoryLayout<sockaddr_in>.size)) }
        }
        if br != 0 || listen(fd, 64) != 0 { error = "bind"; Darwin.close(fd); return }
        lock.lock(); listenFd = fd; lock.unlock()
        while isRunning() {
            let c = accept(fd, nil, nil)
            if c < 0 {
                if errno == EAGAIN || errno == EWOULDBLOCK || errno == EINTR { continue }
                if !isRunning() { break }
                Thread.sleep(forTimeInterval: 0.1)
                continue
            }
            adopt(TcpChan(fd: c))
        }
    }

    private func beaconLoop() {
        let s = socket(AF_INET, SOCK_DGRAM, 0)
        if s < 0 { return }
        defer { Darwin.close(s) }
        var one: Int32 = 1
        setsockopt(s, SOL_SOCKET, SO_BROADCAST, &one, socklen_t(MemoryLayout<Int32>.size))
        let msg = Array("CUPLAJ1|\(hubName)|\(port)|\(room.isEmpty ? "0" : "1")|\(key == nil ? "0" : "1")".utf8)
        while isRunning() {
            var targets = ["255.255.255.255"]
            targets.append(contentsOf: Hub.broadcastAddresses())
            for t in Set(targets) {
                var a = sockaddr_in()
                a.sin_family = sa_family_t(AF_INET)
                a.sin_port = in_port_t(UInt16(BEACON_PORT).bigEndian)
                if inet_pton(AF_INET, t, &a.sin_addr) == 1 {
                    _ = withUnsafePointer(to: &a) { p in
                        p.withMemoryRebound(to: sockaddr.self, capacity: 1) { sendto(s, msg, msg.count, 0, $0, socklen_t(MemoryLayout<sockaddr_in>.size)) }
                    }
                }
            }
            Thread.sleep(forTimeInterval: 2)
        }
    }

    /// Directed broadcast addresses of the up, non-loopback IPv4 interfaces.
    public static func broadcastAddresses() -> [String] {
        var out = [String]()
        var ifap: UnsafeMutablePointer<ifaddrs>?
        guard getifaddrs(&ifap) == 0, let first = ifap else { return out }
        defer { freeifaddrs(ifap) }
        var p: UnsafeMutablePointer<ifaddrs>? = first
        while let i = p {
            let fl = Int32(i.pointee.ifa_flags)
            if let da = i.pointee.ifa_dstaddr, (fl & IFF_UP) != 0, (fl & IFF_LOOPBACK) == 0, (fl & IFF_BROADCAST) != 0, da.pointee.sa_family == sa_family_t(AF_INET) {
                var buf = [CChar](repeating: 0, count: Int(INET_ADDRSTRLEN))
                let sin = da.withMemoryRebound(to: sockaddr_in.self, capacity: 1) { $0.pointee }
                var ad = sin.sin_addr
                if inet_ntop(AF_INET, &ad, &buf, socklen_t(INET_ADDRSTRLEN)) != nil { out.append(String(cString: buf)) }
            }
            p = i.pointee.ifa_next
        }
        return out
    }

    /// This device's private IPv4 addresses (for invitations and the screen).
    public static func localAddresses() -> [String] {
        var out = [String]()
        var ifap: UnsafeMutablePointer<ifaddrs>?
        guard getifaddrs(&ifap) == 0, let first = ifap else { return out }
        defer { freeifaddrs(ifap) }
        var p: UnsafeMutablePointer<ifaddrs>? = first
        while let i = p {
            let fl = Int32(i.pointee.ifa_flags)
            if let a = i.pointee.ifa_addr, (fl & IFF_UP) != 0, (fl & IFF_LOOPBACK) == 0, a.pointee.sa_family == sa_family_t(AF_INET) {
                var buf = [CChar](repeating: 0, count: Int(INET_ADDRSTRLEN))
                let sin = a.withMemoryRebound(to: sockaddr_in.self, capacity: 1) { $0.pointee }
                var ad = sin.sin_addr
                if inet_ntop(AF_INET, &ad, &buf, socklen_t(INET_ADDRSTRLEN)) != nil {
                    let s = String(cString: buf)
                    if isPrivateHost(s) { out.append(s) }
                }
            }
            p = i.pointee.ifa_next
        }
        return out
    }

    private func deny(_ c: Conn, _ code: String) {
        c.startWriter()
        c.sendJson(jo(["t": "denied", "why": code]))
        Thread.sleep(forTimeInterval: 0.3)
        c.close()
    }

    // ------------------------------------------------------------------ abuse defence

    private func blocked(_ o: String) -> Bool { (fails[o]?.until ?? 0) > nowMs() }

    /// Five or six failed tries within a minute block the origin for a minute.
    private func failed(_ o: String) {
        let now = nowMs()
        lock.lock(); defer { lock.unlock() }
        if fails.count > 2000 { fails.removeAll() }
        let f = fails[o] ?? Fail()
        fails[o] = f
        if now - f.first > 60_000 { f.n = 0; f.first = now }
        f.n += 1
        if f.n >= 6 { f.until = now + 60_000 }
    }

    /// Takes over a new channel (TCP or other) and handles it on its own thread.
    public func adopt(_ ch: Chan) {
        let o = ch.origin
        let loop = ch.loopback
        lock.lock()
        if (!loop || lockLoopback) && blocked(o) { lock.unlock(); ch.close(); return }
        let cnt = conns[o] ?? 0
        if preauth >= 64 || (!loop && cnt >= 60) { lock.unlock(); ch.close(); return }
        conns[o] = cnt + 1
        lock.unlock()
        spawn { [self] in
            handle(ch)
            lock.lock(); conns[o] = max(0, (conns[o] ?? 1) - 1); lock.unlock()
        }
    }

    private func handle(_ ch: Chan) {
        let c = Conn(chan: ch, key: key, server: true)
        var me: Peer?
        let origin = ch.origin
        let loop = ch.loopback
        var counted = true
        lock.lock(); preauth += 1; lock.unlock()
        defer {
            lock.lock()
            if counted { preauth -= 1 }
            lock.unlock()
            if let q = me {
                q.seen = nowMs(); q.zone = 0
                lock.lock()
                if q.conn === c {
                    hangup(q)
                    q.conn = nil
                    logEvent("− " + label(q))
                    broadcastPeers()
                }
                lock.unlock()
            }
            c.close()
        }
        do {
            ch.setIdleTimeout(ms: 10000)
            if try !c.serverHandshake() {
                if !loop || lockLoopback { failed(origin) }
                c.startWriter()
                c.sendJsonPlain(jo(["t": "denied", "why": key == nil ? "no_key" : "bad_key"]))
                Thread.sleep(forTimeInterval: 0.3)
                return
            }
            let f = try c.readFrame()
            if f.bad {
                if !loop || lockLoopback { failed(origin) }
                c.startWriter()
                c.sendJsonPlain(jo(["t": "denied", "why": "bad_key"]))
                Thread.sleep(forTimeInterval: 0.3)
                return
            }
            guard f.type == T_JSON, let m = parseJSON(f.data), m.optString("t") == "hello" else { return }
            let id = cleanText(m.optString("id"), 64)
            if id.isEmpty { return }
            var role = m.optString("role", "spectator")
            let local = trustLoopback && ch.loopback
            if !local && !room.isEmpty && !Sec.same(m.optString("room"), room) {
                if !loop || lockLoopback { failed(origin) }
                Thread.sleep(forTimeInterval: 1)
                deny(c, "bad_room")
                return
            }
            if !local && (role == "actor" || role == "regie" || role == "gateway") && !Sec.same(m.optString("pin"), pin) {
                if !loop || lockLoopback { failed(origin) }
                Thread.sleep(forTimeInterval: 1)
                deny(c, "bad_pin")
                return
            }
            ch.setIdleTimeout(ms: idleTimeoutMs)
            c.maxFrame = 32768
            lock.lock()
            if counted { counted = false; preauth -= 1 }
            lock.unlock()
            if role != "regie" && role != "actor" && role != "gateway" { role = "spectator" }
            c.startWriter()
            var refused: String?
            lock.lock()
            var q = peers[id]
            if q == nil && peers.count >= 400 {
                // full: make room by dropping the oldest offline spectator on no line, else refuse
                if let old = plist().filter({ !$0.online && $0.role == "spectator" && $0.line == 0 }).min(by: { $0.seen < $1.seen }) {
                    peers[old.id] = nil
                    order.removeAll { $0 == old.id }
                }
            }
            if q == nil && peers.count >= 400 {
                refused = "full"
            } else if let qq = q, !local, !qq.tok.isEmpty, qq.tok != m.optString("tok") {
                refused = "dup"
            } else {
                if q == nil {
                    let np = Peer(id)
                    peers[id] = np
                    order.append(id)
                    srcSeq += 1
                    np.src = srcSeq % 250 + 1
                    q = np
                }
                let qq = q!
                qq.conn?.close()
                if qq.number.isEmpty || qq.role != role {
                    qq.role = role
                    qq.number = newNumber(role)
                }
                if qq.tok.isEmpty { qq.tok = newToken() }
                let nm = cleanText(m.optString("name", "?"), 40)
                qq.name = nm.isEmpty ? "?" : nm
                qq.p2p = m.optBool("p2p") && role != "regie"
                qq.smsgw = role == "regie" && m.optBool("smsgw")
                qq.local = local || (loop && (role == "regie" || role == "gateway"))
                qq.lan = ""
                qq.conn = c
                me = qq
                sendTo(qq, welcome(qq))
                pushLine(qq)
                if coinsOn && qq.role == "spectator" { pushCoins(qq) }
                if qq.role == "regie" { for l in log { sendTo(qq, jo(["t": "log", "line": l])) } }
                logEvent("+ " + label(qq))
                broadcastPeers()
                persist()
            }
            lock.unlock()
            if let why = refused {
                c.sendJson(jo(["t": "denied", "why": why]))
                Thread.sleep(forTimeInterval: 0.3)
                return
            }
            while true {
                let fr = try c.readFrame()
                if fr.bad { break }
                guard let who = me else { break }
                let now = nowMs()
                if fr.type == T_JSON {
                    guard let jm = parseJSON(fr.data) else { continue }
                    lock.lock(); if who.allow(0, now) { onJson(who, jm) }; lock.unlock()
                } else if (fr.type == T_AUDIO || fr.type == T_AUDIO_U) && fr.data.count > 1 {
                    lock.lock(); if who.allow(1, now) { onAudio(who, fr.data, fr.type) }; lock.unlock()
                }
            }
        } catch {
            // connection ended
        }
    }

    // ------------------------------------------------------------------ helpers

    private func newToken() -> String { hex(Sec.randomBytes(12)) }

    private func newNumber(_ role: String) -> String {
        while true {
            let n: String
            switch role {
            case "regie": n = "10" + String(nReg); nReg += 1
            case "gateway": n = "90"
            case "actor": nAct += 1; n = "2" + String(format: "%02d", nAct)
            default: nSpec += 1; n = "21" + String(format: "%04d", 1000 + nSpec)
            }
            if !peers.values.contains(where: { $0.number == n }) { return n }
            if role == "gateway" { return n }
        }
    }

    private func norm(_ s: String) -> String {
        let d = s.lowercased().decomposedStringWithCanonicalMapping
        return String(String.UnicodeScalarView(d.unicodeScalars.filter { $0.value < 128 && CharacterSet.alphanumerics.contains($0) }))
    }

    private func pollJson(_ pl: Poll, _ open: Bool) -> JSONObject {
        var counts = [Int](repeating: 0, count: pl.opts.count)
        for v in pl.votes.values where v >= 0 && v < counts.count { counts[v] += 1 }
        return jo(["t": "pollres", "id": pl.id, "q": pl.q, "opts": pl.opts, "counts": counts, "n": pl.votes.count, "of": pl.rec.count, "open": open])
    }

    private func pushPoll(_ pl: Poll, _ open: Bool) {
        let j = pollJson(pl, open)
        for q in plist() where isStaff(q) && q.online { sendTo(q, j) }
    }

    private func chainStep(_ c: Chain) {
        if c.hop >= c.order.count {
            let j = jo(["t": "chainres", "id": c.id, "orig": c.orig, "hops": c.texts])
            for q in plist() where isStaff(q) && q.online { sendTo(q, j) }
            logEvent("telefon fără fir: \"" + c.orig + "\" → \"" + (c.texts.last ?? c.orig) + "\"")
            chain = nil
            return
        }
        let cur = c.texts.last ?? c.orig
        guard let q = peers[c.order[c.hop]], q.online else {
            c.texts.append(cur); c.hop += 1; chainStep(c); return
        }
        sendTo(q, jo(["t": "chainmsg", "id": c.id, "text": cur, "hop": c.hop + 1, "of": c.order.count]))
        let h = c.hop
        spawn { [self] in
            Thread.sleep(forTimeInterval: 90)
            lock.lock(); defer { lock.unlock() }
            if chain === c && c.hop == h {
                c.texts.append(cur); c.hop += 1
                logEvent("telefon fără fir: " + label(q) + " nu a răspuns, sărit")
                chainStep(c)
            }
        }
    }

    private func reportMd() -> String {
        let ps = plist().map { RPeer(name: $0.name, role: $0.role, number: $0.number, online: $0.online, bat: $0.bat, zone: $0.zone, calls: $0.nCalls, msgs: $0.nMsgs, zones: $0.nZones) }
        return Report.markdown(hub: hubName, startMs: startedAt, nowMs: nowMs(), peers: ps, events: log,
                               counters: [("cues sent", cueCount), ("calls placed", ps.reduce(0) { $0 + $1.calls }), ("messages", ps.reduce(0) { $0 + $1.msgs })])
    }

    private func waveSend(_ list: [Peer], _ m: JSONObject, _ stepMs: Int) {
        let ord = list.sorted { (Int64($0.number) ?? Int64.max) < (Int64($1.number) ?? Int64.max) }
        if waves >= 4 { for r in ord { sendTo(r, m) }; return }
        let step = min(Int64(stepMs), 20_000 / Int64(max(1, ord.count - 1)))
        waves += 1
        spawn { [self] in
            for (i, r) in ord.enumerated() {
                if i > 0 { Thread.sleep(forTimeInterval: Double(step) / 1000) }
                lock.lock(); sendTo(r, m); lock.unlock()
            }
            lock.lock(); waves -= 1; lock.unlock()
        }
    }

    private func fire(_ r: Rule, _ who: Peer?) {
        let key = r.id + ":" + (who?.id ?? "")
        let now = nowMs()
        if let prev = fired[key], r.once || now - prev < 3000 { return }
        fired[key] = now
        let to: [Peer]
        if r.to == "self" { to = (who != nil && who!.online) ? [who!] : [] }
        else { to = targets(r.to, nil).filter { $0.role != "regie" || r.kind == "goto" } }
        if r.kind == "goto" {
            for q in plist() where q.role == "regie" && q.online { sendTo(q, jo(["t": "goto", "step": r.text])) }
        } else {
            let cue = jo(["t": "cue", "kind": r.kind, "text": r.text, "from": "rule"])
            for q in to { sendTo(q, cue) }
        }
        logEvent("regulă " + r.id + " (" + r.on + ") → " + r.to + " " + r.kind + (who != nil ? " [" + label(who!) + "]" : ""))
    }

    private func fireRules(_ on: String, _ who: Peer?, _ arg: Int, mk: String = "", v: Int = 0) {
        for r in rules where r.on == on {
            let ok: Bool
            switch on {
            case "solved", "knock", "listen": ok = true
            case "zone", "pollwin": ok = r.arg == arg
            case "meter": ok = r.meterKind == mk && v >= r.arg
            default: ok = false
            }
            if ok { fire(r, who) }
        }
    }

    private func meterJson(_ m: MeterState, _ open: Bool) -> JSONObject {
        let v = Array(m.vals.values)
        return jo(["t": "meterres", "id": m.id, "kind": m.kind, "avg": v.isEmpty ? 0 : v.reduce(0, +) / v.count, "max": v.max() ?? 0, "n": v.count, "of": m.rec.count, "open": open])
    }

    private func closeMeter(_ m: MeterState) {
        lock.lock(); defer { lock.unlock() }
        if meter !== m { return }
        meter = nil
        let j = meterJson(m, false)
        for q in plist() where isStaff(q) && q.online { sendTo(q, j) }
        if !m.vals.isEmpty { fireRules("meter", nil, 0, mk: m.kind, v: j.optInt("avg")) }
        logEvent("contor \(m.kind): medie \(j.optInt("avg")), max \(j.optInt("max")), \(m.vals.count)/\(m.rec.count)")
    }

    private func welcome(_ q: Peer) -> JSONObject {
        jo(["t": "welcome", "number": q.number, "name": q.name, "src": q.src, "hub": hubName, "role": q.role, "tok": q.tok, "group": q.group, "fx": q.fx])
    }

    private func sendTo(_ p: Peer, _ o: JSONObject) { p.conn?.sendJson(o) }

    private func partnerOf(_ p: Peer) -> Peer? {
        p.line == 0 ? nil : plist().first { $0 !== p && $0.line == p.line }
    }

    private func pushLine(_ p: Peer) {
        sendTo(p, jo(["t": "line", "line": p.line, "slot": p.slot, "partner": partnerOf(p)?.number ?? ""]))
    }

    private func targets(_ to: String, _ from: Peer?) -> [Peer] {
        let on = plist().filter { $0.online && $0 !== from }
        if to == "all" { return on }
        if to == "staff" { return on.filter { isStaff($0) } }
        if to == "spectators" { return on.filter { $0.role == "spectator" } }
        if to == "actors" { return on.filter { $0.role == "actor" } }
        if to.hasPrefix("num:") { return on.filter { $0.number == String(to.dropFirst(4)) } }
        if to.hasPrefix("id:") { return on.filter { $0.id == String(to.dropFirst(3)) } }
        if to.hasPrefix("grp:") { return on.filter { !$0.group.isEmpty && $0.group == String(to.dropFirst(4)) } }
        return []
    }

    private func peersJson() -> JSONObject {
        let arr: [Any] = plist().map { q in
            jo(["id": q.id, "name": q.name, "role": q.role, "number": q.number, "group": q.group, "line": q.line, "slot": q.slot,
                "online": q.online, "muted": q.muted, "bat": q.bat, "zone": q.zone, "fx": q.fx, "noise": q.noise, "coins": (coinsOn && q.role == "spectator") ? coinsOf(q) : -1, "nl": q.nListen, "nk": q.nKnock, "ny": q.nYield,
                "busy": q.callId != 0 || q.offhook, "mon": q.callId != 0 && calls[q.callId]?.connected == true])
        }
        return jo(["t": "peers", "list": arr, "listen": allowListen, "click": clickOnJoin, "peerMsg": peerMsg, "p2p": p2pMode,
                   "congest": congest, "gap": gapOn, "trace": trace, "showNo": showNo, "bottles": bottles.count,
                   "coinsOn": coinsOn, "coinStart": coinStart, "services": services.count, "cross": cross.count, "op": opOn, "opq": opQ.count, "sockets": sockets.count])
    }

    private func broadcastPeers() {
        let j = peersJson()
        for q in plist() where isStaff(q) && q.online { sendTo(q, j) }
    }

    // ------------------------------------------------------------------ JSON messages

    private func strList(_ a: [Any]?, max: Int, len: Int) -> [String] {
        var out = [String]()
        for e in (a ?? []).prefix(max) {
            let s = cleanText((e as? String) ?? "", len)
            if !s.isEmpty { out.append(s) }
        }
        return out
    }

    private func onJson(_ p: Peer, _ m0: JSONObject) {
        var m = m0
        let reg = p.role == "regie"
        switch m.optString("t") {
        case "msg":
            var to = m.optString("to", "all")
            if !isStaff(p) && to == "all" { to = "staff" }
            let out = jo(["t": "msg", "from": p.name, "num": p.number, "role": p.role, "text": String(m.optString("text").prefix(500)), "to": to])
            p.nMsgs += 1
            var list = targets(to, p)
            if p.role == "spectator" && !peerMsg { list = list.filter { isStaff($0) } }
            for r in list { sendTo(r, out) }
        case "cue":
            if !reg { break }
            m["from"] = p.number
            let list = targets(m.optString("to", "all"), p)
            cueCount += 1
            let wave = min(max(m.optInt("wave", 0), 0), 3000)
            m["wave"] = nil
            if wave > 0 && list.count > 1 { waveSend(list, m, wave) } else { for r in list { sendTo(r, m) } }
            logEvent("cue " + m.optString("kind") + " → " + m.optString("to"))
            let cid = cleanText(m.optString("id"), 16)
            if !cid.isEmpty {
                sendTo(p, jo(["t": "cueack", "id": cid, "sent": list.count, "online": plist().filter { $0.online && $0 !== p }.count]))
            }
        case "media":
            if !reg { break }
            let mid = m.optString("mid")
            if Media.validId(mid) && Media.KINDS[m.optString("kind")] != nil && m.optString("b64").count <= Media.MAX_B64 && m.optInt("i", -1) >= 0 {
                var out = jo(["t": "media", "mid": mid, "kind": m.optString("kind"), "i": m.optInt("i"), "n": m.optInt("n"), "b64": m.optString("b64")])
                if m.optInt("i") == 0 { out["size"] = m.optLong("size"); out["sha"] = m.optString("sha") }
                for r in targets(m.optString("to", "all"), p) { sendTo(r, out) }
                if m.optInt("i") == 0 { logEvent("media " + m.optString("kind") + " " + mid + " → " + m.optString("to")) }
            }
        case "rules":
            if !reg { break }
            rules = Rules.fromJson(m.optArray("list"))
            fired.removeAll()
            sendTo(p, jo(["t": "rulesok", "n": rules.count]))
        case "zone":
            if reg { break }
            let z = m.optInt("z", -1)
            let now = nowMs()
            if z >= 0 && z <= 99 && z != p.zone && now - p.zoneAt > 2000 {
                p.zone = z; p.zoneAt = now; p.nZones += 1
                logEvent(label(p) + " → zona \(z)")
                broadcastPeers()
                if z > 0 { earn(p, 1); fireRules("zone", p, z) }
            }
        case "setfx":
            if !reg { break }
            let k = m.optString("k")
            if let q = peers[m.optString("id")], k.isEmpty || VoiceFx.KINDS.contains(k) {
                q.fx = k
                sendTo(q, jo(["t": "fx", "k": k]))
                broadcastPeers()
            }
        case "meter":
            if !reg { break }
            let kind = m.optString("kind")
            let secs = min(max(m.optInt("secs", 5), 1), 30)
            if kind == "noise" || kind == "motion" {
                let rec = targets(m.optString("to", "all"), p).filter { $0.role != "regie" }
                meterSeq += 1
                let mt = MeterState(id: "m\(meterSeq)", kind: kind, rec: Set(rec.map { $0.id }))
                meter = mt
                let req = jo(["t": "meterreq", "id": mt.id, "kind": kind, "secs": secs])
                for r in rec { sendTo(r, req) }
                spawn { [self] in
                    Thread.sleep(forTimeInterval: Double(secs) + 3)
                    closeMeter(mt)
                }
                sendTo(p, meterJson(mt, true))
            }
        case "meterval":
            let v = m.optInt("v", -1)
            if let mt = meter, !reg, m.optString("id") == mt.id, mt.rec.contains(p.id), v >= 0 && v <= 100 {
                mt.vals[p.id] = v
                let j = meterJson(mt, true)
                for q in plist() where isStaff(q) && q.online { sendTo(q, j) }
            }
        case "report":
            if reg { sendTo(p, jo(["t": "reportres", "md": reportMd()])) }
        case "chain":
            if !reg { break }
            let text = cleanText(m.optString("text"), 200)
            var ord = [String]()
            for e in (m.optArray("nums") ?? []).prefix(20) {
                let num = (e as? String) ?? ""
                if let q = plist().first(where: { $0.number == num && $0.role != "regie" }), !ord.contains(q.id) { ord.append(q.id) }
            }
            if !text.isEmpty && ord.count >= 2 {
                let c = Chain(id: "c" + String(nowMs() % 100000), orig: text, order: ord)
                chain = c
                chainStep(c)
                logEvent("telefon fără fir pornit: \(ord.count) persoane")
            }
        case "chainfwd":
            if let c = chain, c.hop < c.order.count, c.order[c.hop] == p.id, m.optString("id") == c.id {
                c.texts.append(cleanText(m.optString("text"), 200))
                c.hop += 1
                chainStep(c)
            }
        case "secret":
            if !reg { break }
            let phrase = cleanText(m.optString("phrase"), 120)
            let words = phrase.split(whereSeparator: { $0.isWhitespace }).map(String.init)
            let rec = targets(m.optString("to", "spectators"), p).filter { $0.role != "regie" }
            if words.count >= 2 && !rec.isEmpty && norm(phrase).count >= 4 {
                secret = Secret(phrase: phrase, rec: Set(rec.map { $0.id }))
                let sh = rec.sorted { (Int64($0.number) ?? Int64.max) < (Int64($1.number) ?? Int64.max) }
                for (i, r) in sh.enumerated() {
                    let k = i % words.count
                    sendTo(r, jo(["t": "cue", "kind": "text", "text": "Fragment \(k + 1)/\(words.count): \(words[k])  (găsiți restul și spuneți fraza întreagă)", "from": "secret"]))
                }
                logEvent("secret fragmentat: \(words.count) cuvinte la \(rec.count) telefoane")
            }
        case "guess":
            if let s = secret, !s.solved, !reg, s.rec.contains(p.id) {
                let n = (s.tries[p.id] ?? 0) + 1
                s.tries[p.id] = n
                if n <= 20 && norm(m.optString("text")) == norm(s.phrase) && !norm(s.phrase).isEmpty {
                    s.solved = true
                    sendTo(p, jo(["t": "guessres", "ok": true]))
                    for q in plist() where isStaff(q) && q.online { sendTo(q, jo(["t": "secretres", "by": label(p), "phrase": s.phrase])) }
                    logEvent("secret rezolvat de " + label(p))
                    fireRules("solved", p, 0)
                } else { sendTo(p, jo(["t": "guessres", "ok": false])) }
            }
        case "tape":
            if !reg { break }
            switch m.optString("a") {
            case "rec":
                if let q = peers[m.optString("id")], q.role != "regie" {
                    tapeFrames.removeAll(); tapeBytes = 0
                    tapeSrc = q.id
                    tapeUntil = nowMs() + Int64(min(max(m.optInt("secs", 60), 1), 90)) * 1000
                    logEvent("casetofon: înregistrez " + label(q))
                }
            case "stop":
                tapeSrc = nil
                logEvent("casetofon: oprit (\(tapeFrames.count) cadre)")
            case "play":
                let rec = targets(m.optString("to", "all"), p).filter { $0.role != "regie" }
                let frames = tapeFrames
                if !frames.isEmpty && !rec.isEmpty && !tapePlaying {
                    tapePlaying = true
                    spawn { [self] in
                        for f in frames {
                            var b = [UInt8](f.dropFirst())
                            if b.isEmpty { continue }
                            b[0] = UInt8(TAPE_SRC)
                            let ty = Int(f[f.startIndex]) == T_AUDIO_U ? T_AUDIO_U : T_AUDIO
                            for r in rec { r.conn?.send(Frame(type: ty, data: Data(b))) }
                            Thread.sleep(forTimeInterval: 0.02)
                        }
                        lock.lock(); tapePlaying = false; lock.unlock()
                    }
                    logEvent("casetofon: redau \(frames.count) cadre → \(rec.count)")
                }
            default: break
            }
        case "sync":
            sendTo(p, jo(["t": "sync", "c": m.optLong("c"), "s": nowMs()]))
        case "poll":
            if !reg { break }
            let opts = strList(m.optArray("opts"), max: 6, len: 40)
            let q = cleanText(m.optString("q"), 120)
            if opts.count >= 2 && !q.isEmpty {
                let rec = targets(m.optString("to", "all"), p).filter { !isStaff($0) || $0.role == "actor" }
                var id = cleanText(m.optString("id"), 16)
                if id.isEmpty { pollSeq += 1; id = "p\(pollSeq)" }
                let pl = Poll(id: id, q: q, opts: opts, rec: Set(rec.map { $0.id }))
                poll = pl
                let out = jo(["t": "poll", "id": id, "q": q, "opts": opts])
                for r in rec { sendTo(r, out) }
                pushPoll(pl, true)
                logEvent("sondaj \"\(q)\" → \(rec.count)")
            }
        case "vote":
            let o = m.optInt("o", -1)
            if let pl = poll, !reg, m.optString("id") == pl.id, pl.rec.contains(p.id), o >= 0 && o < pl.opts.count {
                if pl.votes[p.id] == nil { earn(p, 1) }
                pl.votes[p.id] = o
                pushPoll(pl, true)
            }
        case "pollend":
            if !reg { break }
            if let pl = poll {
                pushPoll(pl, false)
                logEvent("sondaj încheiat: \(pl.votes.count)/\(pl.rec.count)")
                var cnt = [Int](repeating: 0, count: pl.opts.count)
                for v in pl.votes.values where v >= 0 && v < cnt.count { cnt[v] += 1 }
                let mx = cnt.max() ?? 0
                if mx > 0 && cnt.filter({ $0 == mx }).count == 1, let wi = cnt.firstIndex(of: mx) { fireRules("pollwin", nil, wi) }
                poll = nil
            }
        case "offhook": offhook(p); broadcastPeers()
        case "onhook", "hangup": hangup(p); broadcastPeers()
        case "dial": dial(p, m.optString("number").filter { $0.isASCII && $0.isNumber }); broadcastPeers()
        case "answer": answer(p); broadcastPeers()
        case "intervene": if p.listening { p.talking = m.optBool("on") }
        case "monitor": if reg { monitor(p, m.optString("number")); broadcastPeers() }
        case "couple": if reg { couple(m.optString("a"), m.optString("b")) }
        case "uncouple": if reg { uncouple(m.optString("id")) }
        case "autocouple": if reg { autoCouple() }
        case "setnum": if reg { setNum(m.optString("id"), m.optString("number").filter { $0.isASCII && $0.isNumber }) }
        case "setgroup":
            if reg, let q = peers[m.optString("id")] {
                q.group = cleanText(m.optString("group"), 24)
                persist(); broadcastPeers()
            }
        case "mute":
            if reg, let q = peers[m.optString("id")] {
                q.muted = m.optBool("on")
                persist(); broadcastPeers()
            }
        case "forget": if reg { forget(m.optString("id")) }
        case "ping": sendTo(p, jo(["t": "pong"]))
        case "udp": let l = cleanText(m.optString("lan"), 64); p.lan = privateCand(l) ? l : ""
        case "sms": if isStaff(p) { smsOut(p, m) }
        case "smsin":
            if p.smsgw {
                let from = String(m.optString("from").filter { ($0.isASCII && $0.isNumber) || $0 == "+" }.prefix(20))
                let text = cleanText(m.optString("text"), 500)
                if !from.isEmpty && !text.isEmpty {
                    let out = jo(["t": "msg", "from": "SMS", "num": from, "role": "sms", "text": text, "to": "staff"])
                    for q in plist() where isStaff(q) && q.online { sendTo(q, out) }
                    logEvent("SMS ← " + from)
                }
            }
        case "stat":
            p.bat = m.optInt("bat", -1)
            broadcastPeers()
        case "getlog": if reg { for l in log { sendTo(p, jo(["t": "log", "line": l])) } }
        case "opt":
            if reg {
                allowListen = m.optBool("listen", true)
                let pm = min(max(m.optInt("p2p", p2pMode), 0), 2)
                if pm == 0 && p2pMode != 0 { for c in calls.values { stopP2p(c) } }
                p2pMode = pm
                clickOnJoin = m.optBool("click", true)
                peerMsg = m.optBool("peerMsg", true)
                persist(); broadcastPeers()
            }
        case "peers": if isStaff(p) { sendTo(p, peersJson()) }
        case "lineopt":
            if reg {
                if m["gap"] != nil { gapOn = m.optBool("gap") }
                if m["op"] != nil { opOn = m.optBool("op"); if !opOn { for r in opQ { sendTo(r.from, jo(["t": "busy"])) }; opQ.removeAll() } }
                congest = min(max(m.optInt("congest", congest), 0), 100)
                trace = min(max(m.optInt("trace", trace), 0), 3)
                if m["coins"] != nil {
                    coinStart = min(max(m.optInt("coinStart", coinStart), 0), 20)
                    let on = m.optBool("coins")
                    if on != coinsOn {
                        coinsOn = on
                        for q in plist() where q.role == "spectator" { q.coinSet = false; if q.online { pushCoins(q) } }
                    }
                }
                logEvent("linie: circuite ocupate \(congest) %, urmă de ascultare \(trace)")
                persist(); broadcastPeers()
            }
        case "noise":
            if reg {
                let lv = min(max(m.optInt("level"), 0), 3)
                for q in targets(cleanText(m.optString("to"), 60), nil) {
                    q.noise = lv
                    sendTo(q, jo(["t": "lineq", "level": lv]))
                }
                broadcastPeers()
            }
        case "cut":
            if reg, let q = plist().first(where: { $0.number == m.optString("number") }), let c = calls[q.callId] {
                endCall(c, nil, "dropped"); broadcastPeers()
            }
        case "wrong":
            if reg {
                let ok = wrongNumber(m.optString("mode"), m.optString("a"), m.optString("b"))
                sendTo(p, jo(["t": "wrongres", "ok": ok]))
                broadcastPeers()
            }
        case "coin":
            if reg && coinsOn {
                let add = min(max(m.optInt("add"), -5), 5)
                for q in targets(cleanText(m.optString("to"), 60), nil) where q.role == "spectator" { earn(q, add) }
                broadcastPeers()
            }
        case "sockets":
            if reg {
                setSockets(m.optArray("list"))
                persist()
                sendTo(p, jo(["t": "socketsok", "n": sockets.count]))
                broadcastPeers()
            }
        case "socket":
            let sid = String(m.optString("id").filter { $0.isLetter || $0.isNumber || $0 == "-" || $0 == "_" }.prefix(24))
            if let s = sockets.first(where: { $0.0 == sid }) { dial(p, s.1); broadcastPeers() } else { sendTo(p, jo(["t": "unknown"])) }
        case "patch":
            if isStaff(p), let r = opQ.first(where: { $0.id == m.optInt("id") }) {
                opQ.removeAll { $0 === r }
                if m.optBool("ok", true) && r.from.online && r.from.callId == 0 { dial(r.from, r.to, true) } else { sendTo(r.from, jo(["t": "busy"])) }
                for s in plist() where isStaff(s) && s.online { sendTo(s, jo(["t": "opdone", "id": r.id])) }
                broadcastPeers()
            }
        case "services":
            if reg {
                setServices(m.optArray("list"))
                persist()
                sendTo(p, jo(["t": "servicesok", "n": services.count]))
                broadcastPeers()
            }
        case "cross":
            if reg {
                if m.optBool("clear") { cross.removeAll() }
                else if let a = plist().first(where: { $0.number == m.optString("a") }), let b = plist().first(where: { $0.number == m.optString("b") }), a !== b {
                    let k = crossKey(a, b)
                    if !m.optBool("on", true) { cross.remove(k) }
                    else if cross.count < 20 {
                        cross.insert(k)
                        for x in [a, b] { if let c = calls[x.callId] { stopP2p(c) } }
                        logEvent("fire încrucișate: " + label(a) + " ≈ " + label(b))
                    }
                }
                sendTo(p, jo(["t": "crossres", "n": cross.count]))
                broadcastPeers()
            }
        case "myera":
            let e = m.optInt("era")
            p.era = (e >= 1900 && e <= 2200) ? e : 0
        case "orch":
            if reg {
                let fr = Orch.parse(m.optString("notes"))
                let step = min(max(m.optInt("step", 400), 150), 2000)
                let on = targets(cleanText(m.optString("to"), 60), nil).filter { $0.role == "spectator" || $0.role == "actor" }.sorted { $0.number < $1.number }
                for (i, q) in on.enumerated() {
                    let seq: [Any] = Orch.part(fr, i, on.count, step).map { $0 as [Any] }
                    sendTo(q, jo(["t": "orch", "seq": seq]))
                }
                sendTo(p, jo(["t": "orchres", "n": on.count, "notes": fr.count]))
                logEvent("orchestra de sonerii: \(fr.count) note pe \(on.count) telefoane")
            }
        case "knock": knock(p)
        case "yield":
            if let c = calls[p.callId], c.connected, !p.listening, let pa = partnerOf(p) {
                p.nYield += 1
                hangup(p)
                sendTo(pa, jo(["t": "freed"]))
                logEvent("cedează linia " + label(p) + " → " + label(pa))
                broadcastPeers()
            }
        case "bill":
            if reg {
                var n = 0
                for q in plist() where q.online && q.role != "regie" { sendTo(q, billJson(q)); n += 1 }
                sendTo(p, jo(["t": "billres", "n": n]))
                logEvent("facturi trimise: \(n)")
            }
        case "bottle":
            let x = cleanText(m.optString("text"), 200)
            var ok = false
            if !x.isEmpty && p.role == "spectator" && !bottled.contains(p.id) && bottles.count < 200 {
                bottled.insert(p.id)
                bottles.append((showNo, x))
                ok = true
                persist()
                logEvent("mesaj în sticlă de la " + label(p))
            }
            sendTo(p, jo(["t": "bottleres", "ok": ok]))
        case "bottles":
            if reg {
                switch m.optString("op") {
                case "ask": for q in plist() where q.online && q.role == "spectator" && !bottled.contains(q.id) { sendTo(q, jo(["t": "bottleask"])) }
                case "seal": showNo += 1; bottled.removeAll(); persist()
                case "clear": bottles.removeAll(); bottled.removeAll(); persist()
                case "release":
                    let old = bottles.filter { $0.0 < showNo }.shuffled()
                    let to = plist().filter { $0.online && $0.role == "spectator" }
                    if !old.isEmpty {
                        for (i, q) in to.enumerated() {
                            let b = old[i % old.count]
                            sendTo(q, jo(["t": "bottle", "text": b.1, "show": b.0]))
                        }
                    }
                    logEvent("mesaje în sticlă livrate: \(old.isEmpty ? 0 : to.count)")
                default: break
                }
                sendTo(p, jo(["t": "bottlesres", "n": bottles.count, "old": bottles.filter { $0.0 < showNo }.count, "show": showNo]))
            }
        default: break
        }
    }

    // ------------------------------------------------------------------ telephony

    private func coinsOf(_ q: Peer) -> Int {
        if !q.coinSet { q.coinSet = true; q.coins = coinStart }
        return q.coins
    }

    private func pushCoins(_ q: Peer) { sendTo(q, jo(["t": "coins", "n": coinsOn ? coinsOf(q) : -1])) }

    private func earn(_ q: Peer, _ n: Int) {
        if !coinsOn || q.role != "spectator" || n == 0 { return }
        q.coins = min(max(coinsOf(q) + n, 0), 20)
        pushCoins(q)
    }

    private func crossKey(_ a: Peer, _ b: Peer) -> String { a.id < b.id ? a.id + "|" + b.id : b.id + "|" + a.id }

    private func crossed(_ q: Peer) -> Bool { cross.contains { $0.hasPrefix(q.id + "|") || $0.hasSuffix("|" + q.id) } }

    /// Short numbers answered by a robot: number, name, spoken text.
    private func setSockets(_ a: [Any]?) {
        sockets.removeAll()
        for e in (a ?? []).prefix(60) {
            guard let o = e as? JSONObject else { continue }
            let id = String(o.optString("id").filter { $0.isLetter || $0.isNumber || $0 == "-" || $0 == "_" }.prefix(24))
            let num = String(o.optString("num").filter { $0.isASCII && $0.isNumber }.prefix(16))
            if !id.isEmpty && !num.isEmpty { sockets.removeAll { $0.0 == id }; sockets.append((id, num)) }
        }
    }

    private func dropOp(_ p: Peer) {
        let gone = opQ.filter { $0.from === p }
        if gone.isEmpty { return }
        opQ.removeAll { $0.from === p }
        for r in gone { for s in plist() where isStaff(s) && s.online { sendTo(s, jo(["t": "opdone", "id": r.id])) } }
    }

    private func setServices(_ a: [Any]?) {
        services.removeAll()
        for e in (a ?? []).prefix(12) {
            guard let o = e as? JSONObject else { continue }
            let num = String(o.optString("num").filter { $0.isASCII && $0.isNumber })
            let text = cleanText(o.optString("text"), 300)
            if !(2...5).contains(num.count) || num.hasPrefix("0") || text.isEmpty { continue }
            if plist().contains(where: { $0.number == num }) || services.contains(where: { $0.0 == num }) { continue }
            services.append((num, cleanText(o.optString("name"), 40), text))
        }
    }

    private func idle(_ q: Peer) -> Bool {
        if !q.online || q.callId != 0 || q.offhook { return false }
        if let pa = partnerOf(q), pa.callId != 0 || pa.offhook { return false }
        return true
    }

    /// "Wrong number": links two free spectators; both phones ring and the call connects once both have answered.
    private func wrongNumber(_ mode: String, _ na: String, _ nb: String) -> Bool {
        var a: Peer?
        var b: Peer?
        if !na.isEmpty && !nb.isEmpty {
            a = plist().first { $0.number == na }
            b = plist().first { $0.number == nb }
        } else {
            let free = plist().filter { $0.role == "spectator" && idle($0) }.shuffled()
            search: for x in free {
                for y in free {
                    if x === y || partnerOf(x) === y { continue }
                    let ok: Bool
                    switch mode {
                    case "zone": ok = x.zone != 0 && x.zone == y.zone
                    case "far": ok = x.zone != y.zone
                    default: ok = true
                    }
                    if ok { a = x; b = y; break search }
                }
            }
        }
        guard let pa = a, let pb = b, pa !== pb, idle(pa), idle(pb), partnerOf(pa) !== pb else { return false }
        callSeq += 1
        let c = Call(id: callSeq, a: pa, b: pb)
        c.blind = true
        calls[c.id] = c
        pa.callId = c.id
        pb.callId = c.id
        sendTo(pa, jo(["t": "ring", "num": pb.number, "name": "", "pat": pa.slot, "who": pa.number, "blind": true]))
        sendTo(pb, jo(["t": "ring", "num": pa.number, "name": "", "pat": pb.slot, "who": pb.number, "blind": true]))
        logEvent("greșeală de număr: " + label(pa) + " ↔ " + label(pb))
        return true
    }

    /// The party-line neighbour taps the hook: the people in the call hear it and see that the line is wanted.
    private func knock(_ p: Peer) {
        guard let pa = partnerOf(p), let c = calls[pa.callId] else { return }
        let now = nowMs()
        if !c.connected || pa.listening || (p.callId != 0 && !p.listening) || now - p.knockAt < 3000 { return }
        p.knockAt = now
        p.nKnock += 1
        for x in c.members() { sendTo(x, jo(["t": "knock", "num": p.number])) }
        sendTo(p, jo(["t": "knocked"]))
        logEvent("bate în furcă " + label(p))
        fireRules("knock", p, 0)
        broadcastPeers()
    }

    private func billJson(_ q: Peer) -> JSONObject {
        var total = 0
        let arr: [Any] = q.recs.map { r in
            if r.kind == "out" || r.kind == "in" { total += r.secs }
            return jo(["n": r.num, "name": r.name, "s": r.secs, "k": r.kind])
        }
        return jo(["t": "bill", "items": arr, "total": total, "nl": q.nListen, "nk": q.nKnock, "ny": q.nYield, "number": q.number, "show": showNo])
    }

    private func reset(_ x: Peer) {
        x.callId = 0; x.listening = false; x.talking = false; x.silent = false; x.offhook = false
    }

    private func joinListen(_ p: Peer, _ c: Call, _ silent: Bool) {
        p.callId = c.id; p.listening = true; p.talking = false; p.silent = silent; p.offhook = true
        c.listeners.append(p)
        sendTo(p, jo(["t": "listening"]))
        logEvent((silent ? "monitor " : "ascultă ") + label(p) + " @ " + label(c.a) + "↔" + label(c.b))
        if clickOnJoin && !silent { for x in c.members() { sendTo(x, jo(["t": "click"])) } }
        if silent && trace > 0 { for x in c.members() { sendTo(x, jo(["t": "click", "vol": trace])) } }
        if !silent {
            p.nListen += 1
            p.listenAt = nowMs()
            fireRules("listen", p, 0)
        }
    }

    /// Lifting the receiver: dial tone, busy, or - on a party line - listening in on the neighbour's call.
    private func offhook(_ p: Peer) {
        if p.callId != 0 || p.offhook { return }
        let pa = partnerOf(p)
        let c = pa.flatMap { calls[$0.callId] }
        if let pa = pa, let c = c, c.connected, allowListen, !pa.listening {
            joinListen(p, c, false)
        } else if let pa = pa, pa.callId != 0 || pa.offhook {
            sendTo(p, jo(["t": "busy"]))
        } else {
            p.offhook = true
            sendTo(p, jo(["t": "dialtone"]))
        }
    }

    private func dial(_ p: Peer, _ number: String, _ viaOp: Bool = false) {
        p.nCalls += 1
        if number.isEmpty || number.count > 16 || p.callId != 0 { return }
        if !p.offhook {
            offhook(p)
            if !p.offhook || p.callId != 0 { return }
        }
        if let svc = services.first(where: { $0.0 == number }) {
            let f = DateFormatter()
            f.locale = Locale(identifier: "en_US_POSIX")
            f.dateFormat = "HH:mm"
            let text = expandTokens(svc.2, name: p.name, number: p.number).replacingOccurrences(of: "{time}", with: f.string(from: Date()))
            sendTo(p, jo(["t": "service", "num": number, "name": svc.1, "text": text]))
            p.rec(number, svc.1, 0, "out")
            logEvent("serviciu " + number + " ← " + label(p))
            return
        }
        if opOn && !viaOp && p.role == "spectator" && !number.hasPrefix("0") {
            guard let to = plist().first(where: { $0.number == number }), to.online, to !== p else { sendTo(p, jo(["t": "unknown"])); return }
            if opQ.contains(where: { $0.from === p }) { return }
            if opQ.count >= 30 || !plist().contains(where: { isStaff($0) && $0.online }) { sendTo(p, jo(["t": "busy"])); return }
            opSeq += 1
            let r = OpReq(opSeq, p, number)
            opQ.append(r)
            sendTo(p, jo(["t": "ringback"]))
            for s in plist() where isStaff(s) && s.online { sendTo(s, jo(["t": "opreq", "id": r.id, "from": p.number, "fromName": p.name, "to": number, "toName": to.name])) }
            logEvent("centrală: " + label(p) + " cere " + number)
            return
        }
        var dest = ""
        var t = plist().first { $0.number == number }
        if number.count > 1 && number.hasPrefix("0") {
            t = isStaff(p) ? plist().first { $0.role == "gateway" && $0.online } : nil
            dest = String(number.dropFirst())
        }
        guard let tt = t, tt.online, tt !== p else { sendTo(p, jo(["t": "unknown"])); return }
        let tp = partnerOf(tt)
        if tt.callId != 0 || tt.offhook || (tp != nil && (tp!.callId != 0 || tp!.offhook)) {
            sendTo(p, jo(["t": "busy"]))
            return
        }
        if coinsOn && p.role == "spectator" && coinsOf(p) <= 0 {
            sendTo(p, jo(["t": "nocoin"]))
            logEvent("fără fise: " + label(p))
            return
        }
        if congest > 0 && !isStaff(p) && Int.random(in: 0..<100) < congest {
            sendTo(p, jo(["t": "congest"]))
            logEvent("circuite ocupate pentru " + label(p))
            return
        }
        callSeq += 1
        let c = Call(id: callSeq, a: p, b: tt)
        calls[c.id] = c
        p.callId = c.id
        tt.callId = c.id
        sendTo(p, jo(["t": "ringback"]))
        sendTo(tt, jo(["t": "ring", "num": p.number, "name": p.name, "pat": tt.slot, "who": tt.number, "dest": dest]))
        if let tp = tp, tp.online {
            sendTo(tp, jo(["t": "ring", "num": p.number, "name": "", "pat": tt.slot, "who": tt.number, "party": true]))
        }
        logEvent("apel " + label(p) + " → " + label(tt))
    }

    private func smsOut(_ p: Peer, _ m: JSONObject) {
        let to = String(m.optString("to").filter { ($0.isASCII && $0.isNumber) || $0 == "+" })
        let text = cleanText(m.optString("text"), 320)
        let gw = plist().first { $0.smsgw && $0.online }
        var why = ""
        if !(5...16).contains(to.count) || text.isEmpty { why = "bad_number" }
        else if gw == nil { why = "no_gateway" }
        else {
            let now = nowMs()
            if now - smsWinStart > 60000 { smsWinStart = now; smsCount = 0 }
            smsCount += 1
            if smsCount > 20 { why = "limit" }
        }
        if !why.isEmpty { sendTo(p, jo(["t": "smsres", "ok": false, "why": why])); return }
        sendTo(gw!, jo(["t": "smsout", "to": to, "text": text]))
        sendTo(p, jo(["t": "smsres", "ok": true]))
        logEvent("SMS → \(to) (" + label(p) + ")")
    }

    /// UDP rendezvous: a client sends "CUPLAJP|id|tok"; the hub records the address it sees (after NAT) and answers CUPLAJP-OK.
    private func rendezvousLoop() {
        guard port > 0, port + 2 < 65536, let d = UdpPort(bind: port + 2, reuse: true) else { return }
        defer { d.close() }   // the loop owns the descriptor; it wakes every 300 ms
        while isRunning() {
            guard let (data, from) = d.receive() else { continue }
            let t = (String(data: data, encoding: .utf8) ?? "").components(separatedBy: "|")
            if t.count == 3 && t[0] == "CUPLAJP" {
                var ok = false
                lock.lock()
                if let q = peers[t[1]], q.online, !q.tok.isEmpty, q.tok == t[2] { q.udp = from; ok = true }
                lock.unlock()
                if ok { d.send(Data("CUPLAJP-OK".utf8), to: from) }
            }
        }
    }

    private func sameNet(_ a: sockaddr_in, _ b: sockaddr_in) -> Bool {
        let x = addrString(a).0, y = addrString(b).0
        return x == y || (isPrivateHost(x) && isPrivateHost(y))
    }

    private func tryP2p(_ c: Call) {
        if p2pMode == 0 || !c.listeners.isEmpty || c.p2pKey != nil { return }
        if !cross.isEmpty && (crossed(c.a) || crossed(c.b)) { return }
        let a = c.a, b = c.b
        if !a.p2p || !b.p2p || a.local || b.local || a.muted || b.muted { return }
        guard let ua = a.udp, let ub = b.udp else { return }
        if p2pMode == 1 && !sameNet(ua, ub) { return }
        let key = Sec.randomBytes(16)
        c.p2pKey = key
        func cands(_ p: Peer, _ u: sockaddr_in) -> [String] {
            let (h, pt) = addrString(u)
            return (p.lan.isEmpty ? [] : [p.lan]) + ["\(h):\(pt)"]
        }
        sendTo(a, jo(["t": "p2p", "key": hex(key), "cand": cands(b, ub), "init": true]))
        sendTo(b, jo(["t": "p2p", "key": hex(key), "cand": cands(a, ua), "init": false]))
        logEvent("P2P " + label(a) + " ↔ " + label(b))
    }

    private func stopP2p(_ c: Call) {
        if c.p2pKey == nil { return }
        c.p2pKey = nil
        sendTo(c.a, jo(["t": "p2pstop"]))
        sendTo(c.b, jo(["t": "p2pstop"]))
        logEvent("P2P oprit " + label(c.a) + " ↔ " + label(c.b))
    }

    private func connect(_ c: Call, _ forNum: String) {
        c.connected = true
        c.tConn = nowMs()
        c.a.offhook = true
        c.b.offhook = true
        sendTo(c.a, jo(["t": "connected", "peer": c.b.number, "name": c.b.name]))
        sendTo(c.b, jo(["t": "connected", "peer": c.a.number, "name": c.a.name, "forNum": forNum]))
        if let pb = partnerOf(c.b), pb.callId == 0 { sendTo(pb, jo(["t": "stopring"])) }
        tryP2p(c)
        if gapOn && c.a.era > 0 && c.b.era > 0 && Era.kind(c.a.era) != Era.kind(c.b.era) {
            let yrs = abs(c.a.era - c.b.era)
            for (x, y) in [(c.a, c.b), (c.b, c.a)] {
                sendTo(x, jo(["t": "lineq", "level": 2]))
                sendTo(x, jo(["t": "gap", "years": yrs, "era": y.era]))
            }
        }
        if coinsOn && !c.blind { earn(c.a, -1) }
        logEvent("conectat " + label(c.a) + " ↔ " + label(c.b) + (forNum.isEmpty ? "" : " (răspuns greșit, era pentru \(forNum))"))
    }

    private func answer(_ p: Peer) {
        if let c = calls[p.callId] {
            if c.blind && !c.connected {
                if p === c.a { c.ansA = true } else if p === c.b { c.ansB = true }
                if c.ansA && c.ansB { connect(c, "") } else { p.offhook = true; sendTo(p, jo(["t": "ringback"])) }
            } else if c.b === p && !c.connected { connect(c, "") }
            return
        }
        if p.offhook { return }
        guard let pa = partnerOf(p), let c2 = calls[pa.callId] else { return }
        if c2.b === pa && !c2.connected {
            let old = c2.b
            c2.b = p
            old.callId = 0
            p.callId = c2.id
            sendTo(old, jo(["t": "stopring"]))
            connect(c2, old.number)
        }
    }

    private func endCall(_ c: Call, _ by: Peer?, _ why: String) {
        stopP2p(c)
        calls[c.id] = nil
        var all = [c.a, c.b]
        all.append(contentsOf: c.listeners)
        let pb = partnerOf(c.b)
        for x in all {
            reset(x)
            sendTo(x, jo(["t": "ended", "why": why, "by": by?.number ?? ""]))
            if gapOn { sendTo(x, jo(["t": "lineq", "level": x.noise])) }
        }
        if !c.connected, let pb = pb { sendTo(pb, jo(["t": "stopring"])) }
        let dur = c.connected ? (nowMs() - c.tConn) / 1000 : 0
        if c.connected {
            c.a.rec(c.b.number, c.b.name, Int(dur), c.blind ? "in" : "out")
            c.b.rec(c.a.number, c.a.name, Int(dur), "in")
            for l in c.listeners where !l.silent { l.rec(c.a.number, c.a.name, Int((nowMs() - l.listenAt) / 1000), "listen") }
        } else if !c.blind {
            c.a.rec(c.b.number, c.b.name, 0, "noans")
            c.b.rec(c.a.number, c.a.name, 0, "missed")
        }
        logEvent("încheiat " + label(c.a) + " ↔ " + label(c.b) + " [" + why + (c.connected ? ", \(dur)s" : "") + "]")
    }

    private func hangup(_ p: Peer) {
        guard let c = calls[p.callId] else { dropOp(p); reset(p); return }
        if p.listening {
            c.listeners.removeAll { $0 === p }
            let wasSilent = p.silent
            if !wasSilent { p.rec(c.a.number, c.a.name, Int((nowMs() - p.listenAt) / 1000), "listen") }
            reset(p)
            sendTo(p, jo(["t": "ended", "why": "left"]))
            if clickOnJoin && !wasSilent { for x in c.members() { sendTo(x, jo(["t": "click"])) } }
            return
        }
        let rejected = !c.connected && p === c.b
        endCall(c, p, rejected ? "rejected" : "hangup")
    }

    private func sweep() {
        let now = nowMs()
        for c in Array(calls.values) where !c.connected && now - c.t0 > ringTimeoutMs { endCall(c, nil, "noanswer") }
        for r in opQ where now - r.at > 60000 {
            opQ.removeAll { $0 === r }
            if r.from.online && r.from.callId == 0 { sendTo(r.from, jo(["t": "busy"])); r.from.offhook = false }
            for s in plist() where isStaff(s) && s.online { sendTo(s, jo(["t": "opdone", "id": r.id])) }
        }
    }

    private func monitor(_ p: Peer, _ number: String) {
        if p.callId != 0 { return }
        guard let t = plist().first(where: { $0.number == number }), let c = calls[t.callId], c.connected else { return }
        stopP2p(c)
        joinListen(p, c, true)
    }

    // ------------------------------------------------------------------ party lines

    private func couple(_ a: String, _ b: String) {
        guard let pa = peers[a], let pb = peers[b], pa !== pb else { return }
        detach(pa, push: false)
        detach(pb, push: false)
        lineSeq += 1
        pa.line = lineSeq; pa.slot = 0
        pb.line = lineSeq; pb.slot = 1
        pushLine(pa); pushLine(pb)
        logEvent("cuplaj " + label(pa) + " ⇄ " + label(pb))
        persist()
        broadcastPeers()
    }

    private func detach(_ p: Peer, push: Bool = true) {
        let pa = partnerOf(p)
        p.line = 0; p.slot = 0
        if let pa = pa { pa.line = 0; pa.slot = 0; pushLine(pa) }
        if push { pushLine(p) }
    }

    private func uncouple(_ id: String) {
        guard let p = peers[id] else { return }
        detach(p)
        persist()
        broadcastPeers()
    }

    private func autoCouple() {
        let sp = plist().filter { $0.role == "spectator" }
        for x in plist() { x.line = 0; x.slot = 0 }
        var i = 0
        while i + 1 < sp.count {
            lineSeq += 1
            sp[i].line = lineSeq; sp[i].slot = 0
            sp[i + 1].line = lineSeq; sp[i + 1].slot = 1
            i += 2
        }
        for x in plist() { pushLine(x) }
        logEvent("auto-perechi: \(sp.count / 2)")
        persist()
        broadcastPeers()
    }

    private func setNum(_ id: String, _ number: String) {
        guard let p = peers[id], !number.isEmpty, number.count <= 12 else { return }
        if plist().contains(where: { $0 !== p && $0.number == number }) { return }
        p.number = number
        sendTo(p, welcome(p))
        persist()
        broadcastPeers()
    }

    private func forget(_ id: String) {
        guard let p = peers[id] else { return }
        if p.role == "regie" && p.online { return }
        hangup(p)
        if let pa = partnerOf(p) { pa.line = 0; pa.slot = 0; pushLine(pa) }
        peers[id] = nil
        order.removeAll { $0 == id }
        p.conn?.close()
        logEvent("eliminat " + label(p))
        persist()
        broadcastPeers()
    }

    // ------------------------------------------------------------------ audio

    private func onAudio(_ p: Peer, _ data: Data, _ type: Int) {
        if p.muted { return }
        if tapeSrc == p.id {
            if nowMs() > tapeUntil || tapeBytes > 6_000_000 { tapeSrc = nil }
            else { tapeFrames.append(Data([UInt8(type)]) + data); tapeBytes += data.count + 1 }
        }
        var b = [UInt8](data)
        let mode = Int(b[0])
        b[0] = UInt8(mode == 1 ? MEDIA_PA_SRC : p.src)
        let f = Frame(type: type, data: Data(b))
        var dest = [Peer]()
        switch mode {
        case 0:
            if let c = calls[p.callId], c.connected, !(p.listening && !p.talking) {
                dest = (c.members() + c.listeners).filter { $0 !== p }
            }
        case 1: if isStaff(p) { dest = plist().filter { $0 !== p } }
        case 2: dest = plist().filter { $0 !== p && isStaff($0) }
        default: break
        }
        for d in dest { d.conn?.send(f) }
        // crossed lines: the call is heard faintly, on and off, inside another call
        if mode == 0, !cross.isEmpty, !dest.isEmpty, Int((nowMs() / 1000) % 7) < crossDuty, let c = calls[p.callId] {
            var xb = b
            xb[0] = UInt8(CROSS_SRC)
            let xf = Frame(type: type, data: Data(xb))
            for m in c.members() {
                for k in cross {
                    let parts = k.components(separatedBy: "|")
                    if parts.count != 2 { continue }
                    let other: String
                    if parts[0] == m.id { other = parts[1] } else if parts[1] == m.id { other = parts[0] } else { continue }
                    guard let q = peers[other], let qc = calls[q.callId], qc !== c, qc.connected, !q.listening else { continue }
                    q.conn?.send(xf)
                }
            }
        }
    }
}
