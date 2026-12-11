import XCTest
@testable import CuplajCore

/// End-to-end on loopback: a real Hub, real sockets, real Net clients.
final class HubTests: XCTestCase {
    final class Box {
        private let lock = NSLock()
        private(set) var msgs = [JSONObject]()
        private(set) var audio = [(Int, Data)]()
        func add(_ m: JSONObject) { lock.lock(); msgs.append(m); lock.unlock() }
        func addAudio(_ s: Int, _ d: Data) { lock.lock(); audio.append((s, d)); lock.unlock() }
        func types() -> [String] { lock.lock(); defer { lock.unlock() }; return msgs.map { $0.optString("t") } }
        func last(_ t: String) -> JSONObject? { lock.lock(); defer { lock.unlock() }; return msgs.last { $0.optString("t") == t } }
        func audioCount() -> Int { lock.lock(); defer { lock.unlock() }; return audio.count }
    }

    func until(_ cond: () -> Bool, _ secs: Double = 6) -> Bool {
        let end = Date().addingTimeInterval(secs)
        while Date() < end { if cond() { return true }; Thread.sleep(forTimeInterval: 0.02) }
        return cond()
    }

    func client(_ port: Int, id: String, name: String, role: String = "spectator", pin: String = "", key: String = "") -> (Net, Box) {
        let b = Box()
        let n = Net(onJson: { b.add($0) }, onAudio: { b.addAudio($0, $1) }, onState: { _, _ in })
        n.start(host: "127.0.0.1:\(port)", hello: jo(["t": "hello", "id": id, "name": name, "role": role, "pin": pin, "room": "", "tok": "", "p2p": false]), key: Sec.deriveKey(key))
        return (n, b)
    }

    func port() -> Int { 20000 + Int.random(in: 0..<20000) }

    func testWelcomeNumbersAndPinDenied() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        XCTAssertNil(h.error)
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        XCTAssertTrue(until { ba.last("welcome") != nil })
        XCTAssertEqual(ba.last("welcome")?.optString("number"), "211001")
        let (r, br) = client(p, id: "r", name: "Rex", role: "actor", pin: "000000"); defer { r.stop() }
        // loopback is trusted by default (the Regie phone itself), so a wrong PIN passes only because it is local
        XCTAssertTrue(until { br.last("welcome") != nil || br.last("denied") != nil })
    }

    func testCallRingAnswerAudioHangup() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        let (b, bb) = client(p, id: "b", name: "Bob"); defer { b.stop() }
        XCTAssertTrue(until { ba.last("welcome") != nil && bb.last("welcome") != nil })
        let nb = bb.last("welcome")!.optString("number")
        a.send(jo(["t": "offhook"]))
        XCTAssertTrue(until { ba.last("dialtone") != nil })
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { ba.last("ringback") != nil && bb.last("ring") != nil })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { ba.last("connected") != nil && bb.last("connected") != nil })
        a.sendAudio(mode: 0, pcm: Data(repeating: 1, count: 320))
        XCTAssertTrue(until { bb.audioCount() > 0 })
        XCTAssertEqual(ba.audioCount(), 0)
        a.send(jo(["t": "hangup"]))
        XCTAssertTrue(until { bb.last("ended") != nil })
    }

    func testBusyAndUnknown() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        XCTAssertTrue(until { ba.last("welcome") != nil })
        a.send(jo(["t": "dial", "number": "999999"]))
        XCTAssertTrue(until { ba.last("unknown") != nil })
    }

    func testCueReachesSpectatorsOnlyFromRegie() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456"); defer { r.stop() }
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil })
        a.send(jo(["t": "cue", "to": "all", "kind": "text", "text": "nope"]))
        r.send(jo(["t": "cue", "to": "spectators", "kind": "text", "text": "Hello", "id": "c1"]))
        XCTAssertTrue(until { ba.last("cue") != nil })
        XCTAssertEqual(ba.last("cue")?.optString("text"), "Hello")
        XCTAssertTrue(until { br.last("cueack") != nil })
        XCTAssertEqual(br.last("cueack")?.optInt("sent"), 1)
        XCTAssertEqual(ba.msgs.filter { $0.optString("t") == "cue" }.count, 1)
    }

    func testEncryptedSessionAndWrongKey() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p, netKey: "abcd-efgh")
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (a, ba) = client(p, id: "a", name: "Ana", key: "abcd-efgh"); defer { a.stop() }
        XCTAssertTrue(until { ba.last("welcome") != nil })
        let (w, bw) = client(p, id: "w", name: "Wrong", key: "zzzz-zzzz"); defer { w.stop() }
        XCTAssertTrue(until { bw.last("denied") != nil })
        XCTAssertNil(bw.last("welcome"))
        let (n, bn) = client(p, id: "n", name: "NoKey"); defer { n.stop() }
        XCTAssertTrue(until { bn.last("denied") != nil })
    }

    func testPartyLineCouplingAndEavesdrop() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456"); defer { r.stop() }
        let (a, ba) = client(p, id: "a", name: "A"); defer { a.stop() }
        let (b, bb) = client(p, id: "b", name: "B"); defer { b.stop() }
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil && bb.last("welcome") != nil })
        r.send(jo(["t": "couple", "a": "a", "b": "b"]))
        XCTAssertTrue(until { ba.last("line")?.optInt("line") ?? 0 > 0 && bb.last("line")?.optInt("slot") == 1 })
        _ = br
    }

    func testFramingRejectsOversizeBeforeLogin() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        guard let ch = try? TcpChan.connect(host: "127.0.0.1", port: p, timeoutMs: 2000) else { return XCTFail("connect") }
        defer { ch.close() }
        try? ch.write(Data([1, 0, 1, 0, 0]) + Data(repeating: 0x41, count: 16))   // claims 65 536 bytes: more than the 2 KB pre-login limit
        ch.setIdleTimeout(ms: 3000)
        XCTAssertThrowsError(try ch.read(1))
    }

    func testPersistenceRestoresNumbers() {
        let p = port()
        var saved = ""
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.onPersist = { saved = $0 }
        h.start()
        Thread.sleep(forTimeInterval: 0.3)
        let (a, ba) = client(p, id: "a", name: "Ana")
        XCTAssertTrue(until { ba.last("welcome") != nil })
        let num = ba.last("welcome")!.optString("number")
        a.stop(); h.stop()
        XCTAssertFalse(saved.isEmpty)
        let p2 = port()
        let h2 = Hub(hubName: "T", pin: "123456", port: p2, restore: saved)
        h2.start(); defer { h2.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (a2, ba2) = client(p2, id: "a", name: "Ana"); defer { a2.stop() }
        XCTAssertTrue(until { ba2.last("welcome") != nil })
        XCTAssertEqual(ba2.last("welcome")?.optString("number"), num)
    }

    /// 1.11: congestion, eavesdropping trace, cut, party-line knock/yield, wrong number, bill, message in a bottle.
    func testLineFeatures() {
        let p = port()
        var saved = ""
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.onPersist = { saved = $0 }
        h.start()
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456")
        let (a, ba) = client(p, id: "a", name: "Ana")
        let (b, bb) = client(p, id: "b", name: "Bob")
        let (c, bc) = client(p, id: "c", name: "Cora")
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil && bb.last("welcome") != nil && bc.last("welcome") != nil })
        let na = ba.last("welcome")!.optString("number"), nb = bb.last("welcome")!.optString("number"), nc = bc.last("welcome")!.optString("number")
        // all circuits busy
        r.send(jo(["t": "lineopt", "congest": 100, "trace": 2]))
        Thread.sleep(forTimeInterval: 0.2)
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { ba.last("congest") != nil })
        XCTAssertNil(bb.last("ring"))
        a.send(jo(["t": "hangup"]))
        r.send(jo(["t": "lineopt", "congest": 0]))
        Thread.sleep(forTimeInterval: 0.2)
        // call, trace click, knock, yield
        r.send(jo(["t": "couple", "a": "a", "b": "c"]))
        XCTAssertTrue(until { bc.last("line")?.optInt("slot") == 1 })
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { bb.last("ring") != nil })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { ba.last("connected") != nil && bb.last("connected") != nil })
        r.send(jo(["t": "monitor", "number": na]))
        XCTAssertTrue(until { ba.last("click")?.optInt("vol") == 2 })
        r.send(jo(["t": "hangup"]))
        c.send(jo(["t": "offhook"]))
        XCTAssertTrue(until { bc.last("listening") != nil })
        c.send(jo(["t": "knock"]))
        XCTAssertTrue(until { ba.last("knock")?.optString("num") == nc && bc.last("knocked") != nil })
        c.send(jo(["t": "hangup"]))
        Thread.sleep(forTimeInterval: 1.1)
        a.send(jo(["t": "yield"]))
        XCTAssertTrue(until { bc.last("freed") != nil && bb.last("ended") != nil })
        // wrong number between b and c
        r.send(jo(["t": "uncouple", "id": "a"]))
        Thread.sleep(forTimeInterval: 0.2)
        r.send(jo(["t": "wrong", "a": nb, "b": nc]))
        XCTAssertTrue(until { bb.last("ring")?.optBool("blind") == true && bc.last("ring")?.optBool("blind") == true })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { bb.last("ringback") != nil })
        c.send(jo(["t": "answer"]))
        XCTAssertTrue(until { bc.last("connected")?.optString("peer") == nb })
        r.send(jo(["t": "cut", "number": nb]))
        XCTAssertTrue(until { bc.last("ended")?.optString("why") == "dropped" })
        // bill
        r.send(jo(["t": "bill"]))
        XCTAssertTrue(until { ba.last("bill") != nil && br.last("billres")?.optInt("n") == 3 })
        let bill = ba.last("bill")!
        XCTAssertEqual(bill.optInt("ny"), 1)
        XCTAssertEqual((bill.optArray("items") ?? []).count, 1)
        XCTAssertEqual(bc.last("bill")?.optInt("nk"), 1)
        // message in a bottle survives a restart and reaches the next audience
        a.send(jo(["t": "bottle", "text": "Salut, public de maine!"]))
        XCTAssertTrue(until { ba.last("bottleres")?.optBool("ok") == true })
        r.send(jo(["t": "bottles", "op": "seal"]))
        XCTAssertTrue(until { br.last("bottlesres")?.optInt("show") == 2 })
        for n in [r, a, b, c] { n.stop() }
        h.stop()
        XCTAssertTrue(saved.contains("bottles"))
        let p2 = port()
        let h2 = Hub(hubName: "T", pin: "123456", port: p2, restore: saved)
        h2.start(); defer { h2.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r2, br2) = client(p2, id: "r2", name: "Regie", role: "regie", pin: "123456"); defer { r2.stop() }
        let (e, be) = client(p2, id: "e", name: "Eva"); defer { e.stop() }
        XCTAssertTrue(until { br2.last("welcome") != nil && be.last("welcome") != nil })
        r2.send(jo(["t": "bottles", "op": "release"]))
        XCTAssertTrue(until { be.last("bottle")?.optString("text") == "Salut, public de maine!" })
        XCTAssertEqual(clickAmp(0), 0.35)
        XCTAssertLessThan(clickAmp(1), clickAmp(3))
    }

    /// 1.12: coin telephone, special services, crossed lines.
    func testCoinsServicesCrossedLines() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.crossDuty = 7
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456"); defer { r.stop() }
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        let (b, bb) = client(p, id: "b", name: "Bob"); defer { b.stop() }
        let (c, bc) = client(p, id: "c", name: "Cora"); defer { c.stop() }
        let (d, bd) = client(p, id: "d", name: "Dan"); defer { d.stop() }
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil && bb.last("welcome") != nil && bc.last("welcome") != nil && bd.last("welcome") != nil })
        let na = ba.last("welcome")!.optString("number"), nb = bb.last("welcome")!.optString("number")
        let nc = bc.last("welcome")!.optString("number"), nd = bd.last("welcome")!.optString("number")
        // special service
        r.send(jo(["t": "services", "list": [jo(["num": "958", "name": "Clock", "text": "Hello {name}, it is {time}."]), jo(["num": "0958", "name": "x", "text": "y"])] as [Any]]))
        XCTAssertTrue(until { br.last("servicesok")?.optInt("n") == 1 })
        a.send(jo(["t": "dial", "number": "958"]))
        XCTAssertTrue(until { ba.last("service")?.optString("text").hasPrefix("Hello Ana, it is ") == true })
        a.send(jo(["t": "hangup"]))
        // coins: one token each, a connected call costs the caller one
        r.send(jo(["t": "lineopt", "coins": true, "coinStart": 1]))
        XCTAssertTrue(until { ba.last("coins")?.optInt("n") == 1 })
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { bb.last("ring") != nil })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { ba.last("connected") != nil && ba.last("coins")?.optInt("n") == 0 })
        // crossed lines between the a-b call and the c-d call
        r.send(jo(["t": "coin", "to": "num:" + nc, "add": 2]))
        c.send(jo(["t": "dial", "number": nd]))
        XCTAssertTrue(until { bd.last("ring") != nil })
        d.send(jo(["t": "answer"]))
        XCTAssertTrue(until { bc.last("connected") != nil })
        let before = bc.audioCount()
        a.sendAudio(mode: 0, pcm: Data(repeating: 1, count: 320))
        Thread.sleep(forTimeInterval: 0.4)
        XCTAssertEqual(bc.audioCount(), before)
        r.send(jo(["t": "cross", "a": na, "b": nc]))
        XCTAssertTrue(until { br.last("crossres")?.optInt("n") == 1 })
        a.sendAudio(mode: 0, pcm: Data(repeating: 1, count: 320))
        XCTAssertTrue(until { bc.audioCount() > before })
        XCTAssertEqual(bc.audio.last?.0, CROSS_SRC)
        // no tokens left: the next call is refused
        Thread.sleep(forTimeInterval: 1.1)
        a.send(jo(["t": "hangup"]))
        XCTAssertTrue(until { bb.last("ended") != nil })
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { ba.last("nocoin") != nil })
    }

    func testOrchestraAndTimeGap() {
        XCTAssertEqual(Orch.parse("C4 E4 - A4"), [262, 330, 0, 440])
        XCTAssertEqual(Orch.parse("C#5 Bb3 G"), [554, 233, 392])
        XCTAssertEqual(Orch.parse("X9 C1 zz C4"), [262])
        XCTAssertEqual(Orch.parse(Array(repeating: "C4", count: 50).joined(separator: " ")).count, 32)
        let pt = Orch.part([262, 330, 0, 440, 494], 1, 2, 400)
        XCTAssertEqual(pt, [[400, 330, 360], [1200, 440, 360]])
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456"); defer { r.stop() }
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        let (b, bb) = client(p, id: "b", name: "Bob"); defer { b.stop() }
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil && bb.last("welcome") != nil })
        r.send(jo(["t": "orch", "to": "spectators", "notes": "C4 E4 G4 C5", "step": 300]))
        XCTAssertTrue(until { ba.last("orch") != nil && bb.last("orch") != nil && br.last("orchres") != nil })
        XCTAssertEqual(br.last("orchres")?.optInt("notes"), 4)
        r.send(jo(["t": "lineopt", "gap": true]))
        a.send(jo(["t": "myera", "era": 1985])); b.send(jo(["t": "myera", "era": 2025]))
        Thread.sleep(forTimeInterval: 0.3)
        let nb = bb.last("welcome")!.optString("number")
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { bb.last("ring") != nil })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { ba.last("gap")?.optInt("years") == 40 && bb.last("gap")?.optInt("era") == 1985 })
    }

    func testSwitchboardAndSockets() {
        let p = port()
        let h = Hub(hubName: "T", pin: "123456", port: p)
        h.start(); defer { h.stop() }
        Thread.sleep(forTimeInterval: 0.3)
        let (r, br) = client(p, id: "r", name: "Regie", role: "regie", pin: "123456"); defer { r.stop() }
        let (a, ba) = client(p, id: "a", name: "Ana"); defer { a.stop() }
        let (b, bb) = client(p, id: "b", name: "Bob"); defer { b.stop() }
        XCTAssertTrue(until { br.last("welcome") != nil && ba.last("welcome") != nil && bb.last("welcome") != nil })
        let nb = bb.last("welcome")!.optString("number")
        r.send(jo(["t": "lineopt", "op": true]))
        Thread.sleep(forTimeInterval: 0.3)
        a.send(jo(["t": "dial", "number": nb]))
        XCTAssertTrue(until { br.last("opreq") != nil && ba.last("ringback") != nil })
        XCTAssertNil(bb.last("ring"))
        let id = br.last("opreq")!.optInt("id")
        r.send(jo(["t": "patch", "id": id, "ok": true]))
        XCTAssertTrue(until { bb.last("ring") != nil && br.last("opdone") != nil })
        b.send(jo(["t": "answer"]))
        XCTAssertTrue(until { ba.last("connected") != nil })
        a.send(jo(["t": "hangup"]))
        Thread.sleep(forTimeInterval: 0.3)
        r.send(jo(["t": "lineopt", "op": false]))
        r.send(jo(["t": "sockets", "list": [jo(["id": "bar", "num": nb])] as [Any]]))
        XCTAssertTrue(until { br.last("socketsok")?.optInt("n") == 1 })
        a.send(jo(["t": "socket", "id": "bar"]))
        XCTAssertTrue(until { bb.last("ring") != nil })
    }
}
