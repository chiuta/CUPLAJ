// Offline sanity check of app/src/main/assets/i18n.tsv and of the keys used in Kotlin (no dependencies).
import test from 'node:test';
import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const ROOT = path.join(path.dirname(fileURLToPath(import.meta.url)), '..');
const rows = fs.readFileSync(path.join(ROOT, 'app/src/main/assets/i18n.tsv'), 'utf8').split('\n')
  .filter((l) => l.trim() && !l.startsWith('#')).map((l) => l.split('\t'));
const LANGS = ['en', 'ro', 'fr', 'it', 'es', 'pt', 'de', 'hu'];
const ph = (s) => (s.match(/%\d*\$?[sdf]|\{\w+\}/g) || []).sort().join(',');

test('every row has a key plus 8 non-empty translations', () => {
  for (const r of rows) {
    assert.equal(r.length, 1 + LANGS.length, 'columns: ' + r[0]);
    r.forEach((c, i) => assert.ok(c.trim().length, 'empty ' + (LANGS[i - 1] || 'key') + ':' + r[0]));
  }
});

test('keys are unique', () => {
  const keys = rows.map((r) => r[0]);
  assert.equal(new Set(keys).size, keys.length);
});

test('format placeholders match across languages', () => {
  for (const r of rows) for (let i = 2; i < r.length; i++)
    assert.equal(ph(r[i]), ph(r[1]), LANGS[i - 1] + ':' + r[0]);
});

test('literal L.t("key") calls in Kotlin exist in the table', () => {
  const have = new Set(rows.map((r) => r[0]));
  const dir = path.join(ROOT, 'app/src/main/kotlin/ro/trom/cuplaj');
  const missing = [];
  for (const f of fs.readdirSync(dir)) {
    const src = fs.readFileSync(path.join(dir, f), 'utf8');
    for (const m of src.matchAll(/\bL\.t\("([A-Za-z0-9_.]+)"/g)) if (!m[1].endsWith("_") && !have.has(m[1])) missing.push(f + ':' + m[1]);
  }
  assert.deepEqual(missing, []);
});

test('manifest keeps its declared permission set free of tracking SDK hooks', () => {
  const mf = fs.readFileSync(path.join(ROOT, 'app/src/main/AndroidManifest.xml'), 'utf8');
  assert.ok(!/firebase|crashlytics|admob|analytics/i.test(mf));
});
