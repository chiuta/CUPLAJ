import SwiftUI
import UniformTypeIdentifiers
import CuplajCore

struct MainView: View {
    @EnvironmentObject var m: AppModel
    @State private var sel = 0
    var body: some View {
        TabView(selection: $sel) {
            PhoneTab().tabItem { Label(L.t("tab_phone"), systemImage: "phone.fill") }.tag(0)
            MsgsTab().tabItem { Label(L.t("tab_msgs"), systemImage: "message.fill") }.tag(1)
            VoiceTab().tabItem { Label(L.t("tab_voice"), systemImage: "mic.fill") }.tag(2)
            if m.role == "regie" {
                RegieTab().tabItem { Label(L.t("tab_regie"), systemImage: "slider.horizontal.3") }.tag(3)
                ScriptTab().tabItem { Label(L.t("tab_script"), systemImage: "list.number") }.tag(4)
            }
            SettingsTab().tabItem { Label("⚙︎", systemImage: "gearshape") }.tag(5)
        }
        .accentColor(gold)
        .sheet(item: Binding(get: { m.pollCur.map { PollBox(m: $0) } }, set: { if $0 == nil { m.pollCur = nil } })) { PollSheet(box: $0) }
        .sheet(item: Binding(get: { m.chainCur.map { PollBox(m: $0) } }, set: { if $0 == nil { m.chainCur = nil } })) { ChainSheet(box: $0) }
        .sheet(isPresented: Binding(get: { !m.billText.isEmpty }, set: { if !$0 { m.billText = "" } })) { BillSheet(text: m.billText) }
        .sheet(isPresented: $m.bottleAsk) { BottleSheet() }
    }
}

/// End-of-show telephone bill: plain text the spectator can keep or share.
struct BillSheet: View {
    let text: String
    var body: some View {
        ScrollView {
            VStack(alignment: .leading, spacing: 12) {
                Text(text).font(.system(.body, design: .monospaced))
                ShareLink(item: text) { Label(L.t("share"), systemImage: "square.and.arrow.up") }
            }.padding()
        }
    }
}

/// A few words for tomorrow's audience, asked for by the control phone.
struct BottleSheet: View {
    @EnvironmentObject var m: AppModel
    @State private var text = ""
    var body: some View {
        VStack(spacing: 16) {
            Text(L.t("bottle_title")).font(.headline)
            TextField(L.t("bottle_hint"), text: $text).textFieldStyle(.roundedBorder)
            HStack {
                Button(L.t("cancel")) { m.bottleAsk = false }
                Spacer()
                Button(L.t("ok")) {
                    let s = text.trimmingCharacters(in: .whitespacesAndNewlines)
                    if !s.isEmpty { m.sendBottle(s) }
                    m.bottleAsk = false
                }
            }
        }.padding()
    }
}

struct PollBox: Identifiable { let id = UUID(); let m: JSONObject }

struct PollSheet: View {
    @EnvironmentObject var m: AppModel
    let box: PollBox
    var body: some View {
        VStack(spacing: 14) {
            Text(box.m.optString("q")).font(.title2).multilineTextAlignment(.center).padding()
            ForEach(Array((box.m.optArray("opts") ?? []).enumerated()), id: \.offset) { i, o in
                Button((o as? String) ?? "") { m.vote(i) }.frame(maxWidth: .infinity).padding().background(curtain).foregroundColor(.white).cornerRadius(10)
            }
        }.padding()
    }
}

struct ChainSheet: View {
    @EnvironmentObject var m: AppModel
    let box: PollBox
    @State private var text = ""
    var body: some View {
        VStack(spacing: 14) {
            Text(L.t("chain_title")).font(.headline)
            Text(box.m.optString("text")).font(.title2).padding().background(Color(white: 0.15)).cornerRadius(10)
            TextField(L.t("chain_text"), text: $text).textFieldStyle(.roundedBorder)
            Button(L.t("chain_send")) { m.chainForward(text.isEmpty ? box.m.optString("text") : text) }.padding().background(curtain).foregroundColor(.white).cornerRadius(10)
        }.padding()
    }
}

// ====================================================================== phone

struct PhoneTab: View {
    @EnvironmentObject var m: AppModel
    private let keys: [[Character]] = [["1", "2", "3"], ["4", "5", "6"], ["7", "8", "9"], ["*", "0", "#"]]

    var phaseText: String {
        switch m.ph {
        case "idle": return m.line == 0 && m.era >= 2000 ? L.t("ph_idle") : (m.connected ? L.t("ph_idle") : L.t("ph_noline"))
        case "dialtone": return L.t("ph_dialtone")
        case "dialing": return L.t("ph_dialing")
        case "ringback": return L.t("ph_ringback")
        case "ringing": return (m.ringParty || m.era < 1990) ? L.t("ph_ringing_plain") : L.t("ph_ringing", m.ringName.isEmpty ? m.ringNum : m.ringName)
        case "talking": return (m.knockFrom.isEmpty ? "" : L.t("ph_knock") + "\n") + L.t("ph_talking", m.peerName.isEmpty ? m.peerNumber : m.peerName) + (m.forNum.isEmpty ? "" : "  " + L.t("ph_for", m.forNum))
        case "listening": return L.t("ph_listening")
        case "busy": return m.noCoin ? L.t("ph_nocoin") : (m.congested ? L.t("ph_congest") : L.t("ph_busy"))
        case "unknown": return L.t("ph_unknown")
        default: return ""
        }
    }

    @StateObject private var shake = ShakeDetector()
    private var k: Int { Era.kind(m.era) }

    private var eraTitle: String {
        switch k {
        case Era.rotary: return L.t("era_title_80")
        case Era.keypad: return L.t("era_title_90")
        case Era.mobile: return L.t("era_title_00")
        case Era.smart: return L.t("era_title_25")
        case Era.wear: return L.t("era_title_45")
        default: return L.t("era_title_mind")
        }
    }

    private var eraBg: Color {
        switch k {
        case Era.smart: return Color(red: 0.055, green: 0.067, blue: 0.086)
        case Era.wear: return Color(red: 0.02, green: 0.03, blue: 0.05)
        case Era.mind: return Color(red: 0.04, green: 0.03, blue: 0.06)
        default: return Color.clear
        }
    }

    private var eraInk: Color {
        switch k {
        case Era.wear: return Color(red: 0.62, green: 0.82, blue: 1)
        case Era.mind: return gold
        default: return Color.primary
        }
    }

    private func tapAnswer() { if m.ph == "ringing" { m.lift() } else if m.ph == "talking" { m.hang() } }

    private var people: some View {
        VStack(alignment: .leading, spacing: 8) {
            Text(L.t(k == Era.smart ? "agenda_25" : (k == Era.wear ? "agenda_45" : "agenda_mind"))).font(.footnote).foregroundColor(eraInk)
            if m.contacts.isEmpty { Text(L.t("agenda_empty")).font(.footnote).foregroundColor(.secondary) }
            ForEach(Array(m.contacts.enumerated()), id: \.offset) { _, c in
                Button { m.callNumber(c.1) } label: {
                    Text(k == Era.mind ? "◎  " + c.0 : c.0 + " · " + c.1).font(.title3).foregroundColor(eraInk)
                        .frame(maxWidth: .infinity, minHeight: 48, alignment: .leading).padding(.horizontal, 12).background(Color(white: 0.16)).cornerRadius(12)
                }
            }
        }.padding(.horizontal, 20)
    }

    var body: some View {
        VStack(spacing: 12) {
            Text(eraTitle).font(.caption).foregroundColor(eraInk)
            Text(m.status).font(.footnote).foregroundColor(.secondary)
            Text(L.t("hdr_num", m.number)).font(.system(.title, design: .monospaced)).foregroundColor(gold)
            Text(phaseText).font(.headline).multilineTextAlignment(.center).frame(minHeight: 44)
            Text(m.dialed.isEmpty ? " " : m.dialed).font(.system(size: 34, design: .monospaced))
            if k >= Era.smart { people }
            if k == Era.wear { Text(L.t("btn_nod")).font(.footnote).foregroundColor(.secondary) }
            if Era.hasDigits(m.era) { ForEach(0..<4, id: \.self) { r in
                HStack(spacing: 14) {
                    ForEach(keys[r], id: \.self) { k in
                        Button { m.digit(k) } label: { Text(String(k)).font(.title).frame(width: 76, height: 56).background(Color(white: 0.16)).cornerRadius(12) }
                    }
                }
            } }
            HStack(spacing: 14) {
                Button { m.backspace() } label: { Image(systemName: "delete.left").frame(width: 56, height: 48) }
                if m.ph == "ringing" {
                    Button(L.t("btn_answer_big")) { m.lift() }.buttonStyle(CallStyle(color: .green))
                    Button(L.t("reject")) { m.hang() }.buttonStyle(CallStyle(color: .red))
                } else if m.ph == "idle" {
                    Button(L.t("btn_lift")) { m.dialed.isEmpty ? m.lift() : m.placeCall() }.buttonStyle(CallStyle(color: .green))
                } else if m.ph == "dialing" || m.ph == "dialtone" {
                    Button(L.t("btn_call")) { m.placeCall() }.buttonStyle(CallStyle(color: .green))
                    Button(L.t("btn_hang")) { m.hang() }.buttonStyle(CallStyle(color: .red))
                } else {
                    Button(L.t("btn_hang")) { m.hang() }.buttonStyle(CallStyle(color: .red))
                }
            }
            if m.ph == "listening" { Button(m.intervening ? L.t("btn_inter_off") : L.t("btn_inter")) { m.toggleIntervene() }.padding(8).background(Color(white: 0.2)).cornerRadius(8) }
            if m.coins >= 0 && m.ph == "idle" { Text(L.t("coins_n", m.coins)).font(.footnote) }
            if m.line != 0 && (m.ph == "listening" || (m.ph == "busy" && !m.congested && !m.noCoin)) {
                Button(L.t("btn_knock")) { m.knock() }.padding(8).background(Color(white: 0.2)).cornerRadius(8)
            }
            if m.line != 0 && m.ph == "talking" && !m.knockFrom.isEmpty {
                Button(L.t("btn_yield")) { m.yieldLine() }.padding(8).background(Color(white: 0.2)).cornerRadius(8)
            }
            Toggle(m.speaker ? L.t("spk_on") : L.t("spk_off"), isOn: Binding(get: { m.speaker }, set: { m.changeSpeaker($0) })).padding(.horizontal, 30)
            Spacer()
        }.padding(.top, 8)
        .background(eraBg.ignoresSafeArea())
        .contentShape(Rectangle())
        .onTapGesture { if k >= Era.wear { tapAnswer() } }
        .onAppear { shake.onShake = { tapAnswer() }; if k == Era.wear { shake.start() } }
        .onChange(of: m.era) { _ in if Era.kind(m.era) == Era.wear { shake.onShake = { tapAnswer() }; shake.start() } else { shake.stop() } }
        .onDisappear { shake.stop() }
    }
}

struct CallStyle: ButtonStyle {
    let color: Color
    func makeBody(configuration: Configuration) -> some View {
        configuration.label.font(.headline).foregroundColor(.white).frame(minWidth: 120, minHeight: 48).background(color.opacity(configuration.isPressed ? 0.6 : 0.85)).cornerRadius(24)
    }
}

// ====================================================================== messages, voice

struct MsgsTab: View {
    @EnvironmentObject var m: AppModel
    @State private var text = ""
    @State private var to = "all"
    var body: some View {
        VStack {
            if m.role != "spectator" || true {
                Picker("", selection: $to) {
                    Text(L.t("tgt_all")).tag("all")
                    Text(L.t("tgt_staff")).tag("staff")
                    if m.role != "spectator" { Text(L.t("tgt_spectators")).tag("spectators"); Text(L.t("tgt_actors")).tag("actors") }
                }.pickerStyle(.segmented).padding(.horizontal)
            }
            ScrollView {
                LazyVStack(alignment: .leading, spacing: 8) {
                    ForEach(m.msgs) { g in
                        VStack(alignment: g.mine ? .trailing : .leading) {
                            Text(g.from + (g.num.isEmpty ? "" : " · " + g.num)).font(.caption).foregroundColor(.secondary)
                            Text(g.text).padding(8).background(g.mine ? curtain : Color(white: 0.18)).cornerRadius(10)
                        }.frame(maxWidth: .infinity, alignment: g.mine ? .trailing : .leading)
                    }
                }.padding()
            }
            HStack {
                TextField(L.t("msg_hint"), text: $text).textFieldStyle(.roundedBorder)
                    .onChange(of: text) { t in let lim = Era.msgLimit(m.era); if t.count > lim { text = String(t.prefix(lim)) } }
                Button(L.t("btn_send")) { m.sendMsg(to: to, text: text); text = "" }
            }.padding()
        }
    }
}

struct PressButton: View {
    let title: String
    let color: Color
    let onChange: (Bool) -> Void
    @GestureState private var down = false
    var body: some View {
        Text(title).font(.headline).foregroundColor(.white).multilineTextAlignment(.center).frame(maxWidth: .infinity, minHeight: 90)
            .background(color.opacity(down ? 1 : 0.7)).cornerRadius(16)
            .gesture(DragGesture(minimumDistance: 0).updating($down) { _, s, _ in s = true }.onChanged { _ in onChange(true) }.onEnded { _ in onChange(false) })
    }
}

struct VoiceTab: View {
    @EnvironmentObject var m: AppModel
    var body: some View {
        VStack(spacing: 16) {
            Text(L.t("voice_title")).font(.title2)
            if m.role == "regie" || m.role == "actor" {
                Text(L.t("voice_hint_staff")).font(.footnote).foregroundColor(.secondary)
                PressButton(title: L.t("voice_pa_btn"), color: curtain) { m.ptt(1, down: $0) }
                PressButton(title: L.t("voice_sp_btn"), color: .blue) { m.ptt(2, down: $0) }
            } else {
                Text(L.t("voice_hint_sp")).font(.footnote).foregroundColor(.secondary)
            }
            Spacer()
        }.padding()
    }
}

// ====================================================================== Regie

struct RegieTab: View {
    @EnvironmentObject var m: AppModel
    @State private var kind = "text"
    @State private var to = "all"
    @State private var text = ""
    @State private var showTools = false
    @State private var showSvc = false
    @State private var showOrch = false
    @State private var orchText = ""
    @State private var svcText = ""
    @State private var picking: String?
    @State private var pickTarget = "all"
    var body: some View {
        NavigationView {
            List {
                Section(header: Text(L.t("sec_cues"))) {
                    Picker(L.t("sec_cues"), selection: $kind) { ForEach(CUE_KINDS, id: \.self) { Text(L.t("cue_" + $0)).tag($0) } }
                    TextField(L.t("grp_hint"), text: $to).autocapitalization(.none).disableAutocorrection(true)
                    TextField(L.t("hint_" + kind), text: $text).autocapitalization(.none)
                    HStack {
                        Button(L.t("btn_send_cue")) { m.sendCue(to: to, kind: kind, text: text) }.buttonStyle(.borderedProminent).tint(curtain)
                        Spacer()
                        Button("PANIC") { m.sendCue(to: "all", kind: "panic", text: "") }.buttonStyle(.borderedProminent).tint(.red)
                    }
                    if Media.KINDS[kind] != nil { Button(L.t("media_send")) { picking = kind; pickTarget = to } }
                    Button(L.t("btn_era_sweep")) { m.sendCue(to: "all", kind: "era", text: "1985,1995,2003,2025,2045,2080;4000") }
                }
                Section(header: Text(L.t("line_tools"))) {
                    Menu(L.t("line_congest", m.optCongest)) {
                        ForEach([0, 30, 60, 100], id: \.self) { v in Button("\(v) %") { m.send(jo(["t": "lineopt", "congest": v])) } }
                    }
                    Menu(L.t("line_trace", m.optTrace)) {
                        ForEach(0..<4, id: \.self) { v in Button("\(v)") { m.send(jo(["t": "lineopt", "trace": v])) } }
                    }
                    Menu(L.t("line_noise")) {
                        ForEach(0..<4, id: \.self) { v in Button("\(v)") { m.send(jo(["t": "noise", "to": to, "level": v])) } }
                    }
                    Button(L.t("line_cut")) {
                        let num = to.hasPrefix("num:") ? String(to.dropFirst(4)) : (m.peers.first { "id:" + $0.id == to }?.number ?? "")
                        if num.isEmpty { m.showToast(L.t("sel_one")) } else { m.send(jo(["t": "cut", "number": num])) }
                    }
                    Menu(L.t("line_wrong")) {
                        Button(L.t("wrong_rand")) { m.send(jo(["t": "wrong", "mode": "rand"])) }
                        Button(L.t("wrong_zone")) { m.send(jo(["t": "wrong", "mode": "zone"])) }
                        Button(L.t("wrong_far")) { m.send(jo(["t": "wrong", "mode": "far"])) }
                    }
                    Button(L.t("line_bill")) { m.send(jo(["t": "bill"])) }
                    Menu(L.t("line_coins")) {
                        Button(L.t("coins_on")) { m.send(jo(["t": "lineopt", "coins": true, "coinStart": 3])) }
                        Button(L.t("coins_off")) { m.send(jo(["t": "lineopt", "coins": false])) }
                        Button(L.t("coins_plus")) { m.send(jo(["t": "coin", "to": to, "add": 1])) }
                        Button(L.t("coins_minus")) { m.send(jo(["t": "coin", "to": to, "add": -1])) }
                    }
                    Button(L.t("line_services")) { svcText = m.servicesText.isEmpty ? L.t("svc_default") : m.servicesText; showSvc = true }
                    Button(L.t("cross_clear")) { m.send(jo(["t": "cross", "clear": true])) }
                    Button(L.t("line_orch")) { orchText = "E5 E5 - E5 - C5 E5 - G5 - - - G4"; showOrch = true }
                    Menu(L.t("line_op")) {
                        Button(L.t(m.optOp ? "op_off" : "op_on")) { m.send(jo(["t": "lineopt", "op": !m.optOp])) }
                        ForEach(m.opReqs, id: \.0) { r in
                            Button(r.1 + " → " + r.2) { m.send(jo(["t": "patch", "id": r.0, "ok": true])); m.opReqs.removeAll { $0.0 == r.0 } }
                        }
                    }
                    Button(L.t("line_gap")) { m.send(jo(["t": "lineopt", "gap": !m.optGap])) }
                    Menu(L.t("line_breath")) {
                        Button(L.t("breath_noise")) { m.setBreath("noise") }
                        Button(L.t("breath_motion")) { m.setBreath("motion") }
                        Button(L.t("breath_off")) { m.setBreath("") }
                    }
                    Menu(L.t("line_bottles")) {
                        Button(L.t("bottles_ask")) { m.send(jo(["t": "bottles", "op": "ask"])) }
                        Button(L.t("bottles_release")) { m.send(jo(["t": "bottles", "op": "release"])) }
                        Button(L.t("bottles_seal")) { m.send(jo(["t": "bottles", "op": "seal"])) }
                        Button(L.t("bottles_clear")) { m.send(jo(["t": "bottles", "op": "clear"])) }
                    }
                }
                Section(header: Text(L.t("tools18"))) {
                    Button(L.t("tool_chain")) { showTools = true }
                    HStack {
                        Button(L.t("meter_noise_btn")) { m.sendMeter("noise", to: to) }
                        Spacer()
                        Button(L.t("meter_motion_btn")) { m.sendMeter("motion", to: to) }
                    }.buttonStyle(.bordered)
                    HStack {
                        Button(L.t("tape_rec")) { m.tape("rec", id: to.hasPrefix("id:") ? String(to.dropFirst(3)) : "") }
                        Button(L.t("tape_stop")) { m.tape("stop") }
                        Button(L.t("tape_play")) { m.tape("play", to: to) }
                    }.buttonStyle(.bordered)
                    Button(L.t("report_btn")) { m.requestReport() }
                    if !m.reportMd.isEmpty { ShareLink(item: m.reportMd) { Label("Report (Markdown)", systemImage: "square.and.arrow.up") } }
                    if !m.chainSummary.isEmpty { Text(m.chainSummary).font(.footnote) }
                    if !m.pollSummary.isEmpty { Text(m.pollSummary).font(.footnote) }
                }
                Section(header: Text(L.t("sec_devices"))) {
                    HStack {
                        Button(L.t("btn_auto")) { m.autoCouple() }
                        Spacer()
                        ShareLink(item: m.makeInvite(role: "spectator")) { Label(L.t("btn_invite_sp"), systemImage: "person.badge.plus") }
                        ShareLink(item: m.makeInvite(role: "actor")) { Label(L.t("btn_invite_ac"), systemImage: "theatermasks") }
                    }.buttonStyle(.bordered).labelStyle(.iconOnly)
                    if m.peers.isEmpty { Text(L.t("no_devices")).foregroundColor(.secondary) }
                    ForEach(m.peers) { p in PeerRow(p: p, onSelect: { to = "id:" + p.id }) }
                }
                if !m.log.isEmpty {
                    Section(header: Text(L.t("btn_journal"))) {
                        ForEach(Array(m.log.suffix(40).enumerated()), id: \.offset) { _, l in Text(l).font(.system(.caption, design: .monospaced)) }
                    }
                }
            }
            .navigationTitle(L.t("tab_regie"))
            .sheet(isPresented: $showTools) { ChainSetup() }
            .sheet(isPresented: $showOrch) {
                VStack(alignment: .leading, spacing: 12) {
                    Text(L.t("line_orch")).font(.headline)
                    Text(L.t("orch_hint")).font(.footnote)
                    TextEditor(text: $orchText).frame(minHeight: 100).border(Color.gray.opacity(0.4))
                    HStack {
                        Button(L.t("cancel")) { showOrch = false }
                        Spacer()
                        Button(L.t("ok")) { m.send(jo(["t": "orch", "to": "all", "notes": orchText, "step": 350])); showOrch = false }
                    }
                }.padding()
            }
            .sheet(isPresented: $showSvc) {
                VStack(alignment: .leading, spacing: 12) {
                    Text(L.t("line_services")).font(.headline)
                    Text(L.t("svc_hint")).font(.footnote)
                    TextEditor(text: $svcText).frame(minHeight: 140).border(Color.gray.opacity(0.4))
                    HStack {
                        Button(L.t("cancel")) { showSvc = false }
                        Spacer()
                        Button(L.t("ok")) { m.sendServices(svcText); showSvc = false }
                    }
                }.padding()
            }
            .fileImporter(isPresented: Binding(get: { picking != nil }, set: { if !$0 { picking = nil } }), allowedContentTypes: [.image, .movie, .audio]) { r in
                if case .success(let u) = r, let k = picking {
                    let ok = u.startAccessingSecurityScopedResource()
                    defer { if ok { u.stopAccessingSecurityScopedResource() } }
                    if let d = try? Data(contentsOf: u) { m.pushMedia(kind: k, data: d, to: [pickTarget]) }
                }
                picking = nil
            }
        }.navigationViewStyle(.stack)
    }
}

struct PeerRow: View {
    @EnvironmentObject var m: AppModel
    let p: PeerInfo
    let onSelect: () -> Void
    var detail: String {
        var parts: [String] = [p.role]
        if p.line > 0 { parts.append("line \(p.line)") }
        if p.muted { parts.append("muted") }
        if p.busy { parts.append("busy") }
        if !p.fx.isEmpty { parts.append("fx " + p.fx) }
        if p.noise > 0 { parts.append("〰\(p.noise)") }
        if p.coins >= 0 { parts.append("🪙\(p.coins)") }
        if p.nl + p.nk + p.ny > 0 { parts.append("👂\(p.nl) ✊\(p.nk) 🤝\(p.ny)") }
        return parts.joined(separator: " · ")
    }
    var body: some View {
        VStack(alignment: .leading, spacing: 4) {
            HStack {
                Circle().fill(p.online ? Color.green : Color.gray).frame(width: 9, height: 9)
                Text(p.name).bold()
                Text(p.number).font(.system(.footnote, design: .monospaced)).foregroundColor(gold)
                if !p.group.isEmpty { Text("[" + p.group + "]").font(.caption) }
                Spacer()
                if p.bat >= 0 { Text("\(p.bat)%").font(.caption).foregroundColor(p.bat < 20 ? .red : .secondary) }
            }
            Text(detail).font(.caption).foregroundColor(.secondary)
        }
        .contentShape(Rectangle()).onTapGesture(perform: onSelect)
        .contextMenu {
            Button(L.t("btn_call_sel")) { m.callNumber(p.number) }
            if p.mon { Button(L.t("btn_listen")) { m.monitor(p.number) } }
            Button(p.muted ? "Unmute" : L.t("btn_mute")) { m.mute(p.id, !p.muted) }
            if p.line > 0 { Button(L.t("btn_uncouple")) { m.uncouple(p.id) } }
            Menu(L.t("fx_btn", "")) {
                Button(L.t("fx_none")) { m.setFx(p.id, "") }
                ForEach(VoiceFx.KINDS, id: \.self) { k in Button(L.t("fx_" + k)) { m.setFx(p.id, k) } }
            }
            Button(L.t("btn_forget"), role: .destructive) { m.forget(p.id) }
        }
    }
}

struct ChainSetup: View {
    @EnvironmentObject var m: AppModel
    @Environment(\.dismiss) var dismiss
    @State private var text = ""
    @State private var nums = ""
    @State private var phrase = ""
    var body: some View {
        NavigationView {
            Form {
                Section(header: Text(L.t("tool_chain"))) {
                    TextField(L.t("chain_text"), text: $text)
                    TextField(L.t("chain_nums"), text: $nums).keyboardType(.numbersAndPunctuation)
                    Button(L.t("chain_send")) {
                        m.startChain(text, nums.split(whereSeparator: { !$0.isNumber }).map(String.init)); dismiss()
                    }
                }
                Section(header: Text(L.t("tool_secret"))) {
                    TextField(L.t("secret_phrase"), text: $phrase)
                    Text(L.t("secret_hint")).font(.footnote)
                    Button(L.t("chain_send")) { m.startSecret(phrase, to: "spectators"); dismiss() }
                }
            }.navigationTitle(L.t("tools18"))
        }
    }
}

// ====================================================================== script

struct ScriptTab: View {
    @EnvironmentObject var m: AppModel
    @State private var name = ""
    @State private var to = "all"
    @State private var kind = "text"
    @State private var text = ""
    @State private var delay = "0"
    @State private var exportText = ""
    @State private var importing = false
    var body: some View {
        NavigationView {
            List {
                Section {
                    HStack {
                        Button(L.t("btn_go")) { m.goNext() }.buttonStyle(.borderedProminent).tint(curtain)
                        Button(m.playing ? L.t("btn_stop") : L.t("btn_play")) { m.playing ? m.stopScript() : m.playFrom(m.cursor) }.buttonStyle(.bordered)
                        Button(L.t("btn_rewind")) { m.cursor = 0 }.buttonStyle(.bordered)
                    }
                    if m.script.isEmpty { Text(L.t("script_empty")).foregroundColor(.secondary) }
                    ForEach(Array(m.script.enumerated()), id: \.element.id) { i, s in
                        HStack {
                            Text(i == m.cursor ? "▶" : "\(i + 1)").frame(width: 28)
                            VStack(alignment: .leading) {
                                Text(s.name.isEmpty ? L.t("cue_" + s.kind) : s.name).bold()
                                Text("\(s.to) · \(s.kind) · \(s.text)").font(.caption).foregroundColor(.secondary).lineLimit(2)
                            }
                            Spacer()
                            Text("\(s.delay)s").font(.caption)
                        }
                        .contentShape(Rectangle()).onTapGesture { m.cursor = i }
                        .swipeActions { Button(L.t("btn_del"), role: .destructive) { m.removeStep(i) }; Button("↑") { m.moveStep(i, -1) }.tint(.gray); Button("↓") { m.moveStep(i, 1) }.tint(.blue) }
                    }
                }
                Section(header: Text(L.t("sec_newstep"))) {
                    TextField(L.t("step_name_hint"), text: $name)
                    TextField(L.t("grp_or_num_hint"), text: $to).autocapitalization(.none)
                    Picker(L.t("sec_cues"), selection: $kind) { Text(L.t("kind_msg")).tag("msg"); ForEach(CUE_KINDS, id: \.self) { Text(L.t("cue_" + $0)).tag($0) } }
                    TextField(kind == "msg" ? L.t("hint_msg") : L.t("hint_" + kind), text: $text).autocapitalization(.none)
                    TextField(L.t("step_delay_hint"), text: $delay).keyboardType(.numberPad)
                    Button(L.t("btn_add_step")) { m.addStep(Step(name: name, to: to, kind: kind, text: text, delay: Int(delay) ?? 0)); name = ""; text = "" }
                }
                Section {
                    ShareLink(item: m.scriptJson()) { Label(L.t("btn_export"), systemImage: "square.and.arrow.up") }
                    Button(L.t("btn_import")) { importing = true }
                }
            }
            .navigationTitle(L.t("tab_script"))
            .fileImporter(isPresented: $importing, allowedContentTypes: [.json, .plainText]) { r in
                if case .success(let u) = r {
                    let ok = u.startAccessingSecurityScopedResource()
                    defer { if ok { u.stopAccessingSecurityScopedResource() } }
                    if let s = try? String(contentsOf: u, encoding: .utf8) { m.showToast(L.t(m.importScript(s) ? "script_imported" : "script_bad")) }
                }
            }
        }.navigationViewStyle(.stack)
    }
}

// ====================================================================== settings

struct SettingsTab: View {
    @EnvironmentObject var m: AppModel
    @State private var confirmExit = false
    var body: some View {
        NavigationView {
            Form {
                Section {
                    Picker(L.t("set_lang"), selection: $m.lang) { ForEach(0..<L.codes.count, id: \.self) { Text(L.names[$0]).tag(L.codes[$0]) } }
                    Picker(L.t("era_pick"), selection: $m.era) {
                        ForEach([(1985, "era_btn_80"), (1995, "era_btn_90"), (2003, "era_btn_00"), (2025, "era_btn_25"), (2045, "era_btn_45"), (2080, "era_btn_mind")], id: \.0) { Text(L.t($0.1)).tag($0.0) }
                    }
                    Toggle(L.t("duck_on"), isOn: $m.duckOn)
                }
                if m.role == "regie" {
                    Section(header: Text(L.t("hub_info"))) {
                        Text("PIN: " + m.hubPin).font(.system(.body, design: .monospaced))
                        Text(Hub.localAddresses().map { $0 + ":" + String(PORT) }.joined(separator: "\n")).font(.caption)
                        Toggle(L.t("opt_listen"), isOn: $m.optListen).onChange(of: m.optListen) { _ in m.sendOpts() }
                        Toggle(L.t("opt_click"), isOn: $m.optClick).onChange(of: m.optClick) { _ in m.sendOpts() }
                        Toggle(L.t("opt_peermsg"), isOn: $m.optPeerMsg).onChange(of: m.optPeerMsg) { _ in m.sendOpts() }
                        Picker("P2P", selection: $m.optP2p) { Text("off").tag(0); Text("LAN").tag(1); Text("any").tag(2) }
                            .pickerStyle(.segmented).onChange(of: m.optP2p) { _ in m.sendOpts() }
                    }
                    Section(header: Text(L.t("set_rules"))) {
                        Text(L.t("rules_hint")).font(.caption)
                        TextEditor(text: $m.rulesText).font(.system(.footnote, design: .monospaced)).frame(minHeight: 120).autocapitalization(.none)
                        Button(L.t("btn_send")) { m.saveRules() }
                    }
                    Section(header: Text(L.t("set_osc"))) {
                        Text(L.t("osc_hint", m.hubPin)).font(.caption)
                        TextField(L.t("osc_out_host"), text: $m.oscOutHost).autocapitalization(.none)
                        Stepper(L.t("osc_out_port") + ": \(m.oscOutPort)", value: $m.oscOutPort, in: 1...65535)
                        Toggle(L.t("osc_in_on"), isOn: $m.oscInOn)
                        Stepper(L.t("osc_in_port") + ": \(m.oscInPort)", value: $m.oscInPort, in: 1024...65535)
                        Button(L.t("btn_send")) { m.saveOsc() }
                    }
                    Section(header: Text(L.t("btn_sip"))) {
                        Text(L.t("sip_help")).font(.caption)
                        Toggle(L.t(m.sipOn ? "sip_on" : "sip_off"), isOn: $m.sipOn)
                        TextField(L.t("sip_server"), text: $m.sipHost).autocapitalization(.none).disableAutocorrection(true)
                        Stepper("Port: \(m.sipPort)", value: $m.sipPort, in: 1...65535)
                        TextField(L.t("sip_user"), text: $m.sipUser).autocapitalization(.none).disableAutocorrection(true)
                        SecureField(L.t("sip_pass"), text: $m.sipPass)
                        TextField(L.t("sip_domain"), text: $m.sipDomain).autocapitalization(.none)
                        TextField(L.t("sip_inbound"), text: $m.sipInbound).keyboardType(.numberPad)
                        Button(L.t("btn_send")) { m.saveSip() }
                        if m.sipOn { Text(m.sipRegistered ? "✓ registered" : "…").font(.caption) }
                    }
                    Section(header: Text(L.t("set_dmx"))) {
                        Text(L.t("dmx_hint")).font(.caption)
                        TextField(L.t("dmx_host"), text: $m.dmxHost).autocapitalization(.none)
                        Toggle(L.t("dmx_on"), isOn: $m.dmxOn)
                        Button(L.t("btn_send")) { m.saveDmx() }
                    }
                }
                Section(header: Text(L.t("air_title"))) {
                    Text(L.t("air_hint")).font(.caption)
                    Toggle(L.t("air_rx_light"), isOn: $m.airRxLight).onChange(of: m.airRxLight) { _ in m.airApply() }
                    Toggle(L.t("air_rx_sound"), isOn: $m.airRxSound).onChange(of: m.airRxSound) { _ in m.airApply() }
                    Toggle(L.t("air_rx_vibe"), isOn: $m.airRxVibe).onChange(of: m.airRxVibe) { _ in m.airApply() }
                    Toggle(L.t("air_ultra"), isOn: $m.airUltra).onChange(of: m.airUltra) { _ in m.airApply() }
                    Stepper(L.t("beacon_btn", m.beaconZone == 0 ? L.t("air_off") : String(m.beaconZone)), value: Binding(get: { m.beaconZone }, set: { m.setBeacon($0) }), in: 0...9)
                    if m.role == "regie" {
                        ForEach(["light", "sound", "vibe"], id: \.self) { mode in
                            Button(L.or("air_" + mode, mode)) { m.showToast(m.airSendCue(mode, kind: "vibrate", text: "800") ? L.t("air_sending") : L.t("air_unavailable", mode)) }
                        }
                        ForEach(["light", "sound"], id: \.self) { mode in
                            Button(L.t("air_send_invite") + " · " + mode) { m.showToast(m.airSendInvite(mode) ? L.t("air_sending") : L.t("air_unavailable", mode)) }
                        }
                    }
                }
                Section(header: Text(L.t("set_about"))) {
                    Text(L.t("about_text")).font(.footnote)
                    Text("CUPLAJ iOS · protocol " + VERSION).font(.caption).foregroundColor(.secondary)
                }
                Section { Button(L.t("btn_exit"), role: .destructive) { confirmExit = true } }
            }
            .navigationTitle("CUPLAJ")
            .alert(L.t("confirm_exit"), isPresented: $confirmExit) {
                Button(L.t("yes"), role: .destructive) { m.stopSession() }
                Button(L.t("no"), role: .cancel) {}
            }
        }.navigationViewStyle(.stack)
    }
}
