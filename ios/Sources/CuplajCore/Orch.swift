import Foundation

/// Orchestra de sonerii: o melodie împărțită între telefoane, fiecare cântă doar notele lui.
public enum Orch {
    public static let maxNotes = 32
    private static let base: [Character: Int] = ["C": 0, "D": 2, "E": 4, "F": 5, "G": 7, "A": 9, "B": 11]

    /// "C4 E4 G4 - C5" → frecvențe (Hz); 0 = pauză.
    public static func parse(_ text: String) -> [Int] {
        var out: [Int] = []
        let seps = CharacterSet(charactersIn: " \t\n\r,;")
        for tok in text.components(separatedBy: seps) {
            if tok.isEmpty || out.count >= maxNotes { continue }
            if tok == "-" || tok == "_" { out.append(0); continue }
            let ch = Array(tok)
            guard let b = base[Character(String(ch[0]).uppercased())] else { continue }
            var semi = b
            var i = 1
            if i < ch.count && ch[i] == "#" { semi += 1; i += 1 } else if i < ch.count && ch[i] == "b" { semi -= 1; i += 1 }
            var oct = 4
            if i < ch.count {
                guard let o = Int(String(ch[i...])) else { continue }
                oct = o
            }
            if oct < 2 || oct > 7 { continue }
            let midi = 12 * (oct + 1) + semi
            out.append(Int((440.0 * pow(2.0, Double(midi - 69) / 12.0)).rounded()))
        }
        return out
    }

    /// Partea telefonului idx din n: [întârziere ms, Hz, durată ms].
    public static func part(_ f: [Int], _ idx: Int, _ n: Int, _ stepMs: Int) -> [[Int]] {
        var out: [[Int]] = []
        if n <= 0 { return out }
        for i in 0..<f.count where i % n == idx && f[i] > 0 { out.append([i * stepMs, f[i], max(stepMs * 9 / 10, 80)]) }
        return out
    }
}
