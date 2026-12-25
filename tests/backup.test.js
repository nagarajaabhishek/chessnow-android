"use strict";

// The Settings page tells people that their games are in the phone's backup.
const test = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");

const main = file => fs.readFileSync(path.join(__dirname, "../android/app/src/main", file), "utf8");
const includes = xml => [...xml.matchAll(/<(include|exclude) domain="(\w+)" path="([^"]+)"/g)].map(m => m.slice(1).join(" "));

test("Google's backup holds the saved games and nothing else", () => {
  assert.match(main("AndroidManifest.xml"), /android:allowBackup="true"/);
  for (const file of ["backup_rules", "data_extraction_rules"]) {
    assert.deepEqual(includes(main(`res/xml/${file}.xml`)), ["include file games/"], file);
  }
});
