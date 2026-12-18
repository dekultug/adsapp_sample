// node tools/build_remote_config.js
// Nguồn duy nhất: ads_config.json (+ tools/remote_config_extra.json cho key Firebase ngoài JSON)
// Sinh ra:
//   app/src/main/res/xml/remote_config_defaults.xml   — mặc định khi chưa fetch được Firebase
//   tools/firebase_remote_config_template.json         — import lên Firebase Console (Remote Config → ⋮ → Publish from a file)
//   ads_config_editor.html                             — trình sửa JSON trực quan
const fs = require("fs");
const path = require("path");

const root = path.resolve(__dirname, "..");
const adsConfig = JSON.parse(fs.readFileSync(path.join(root, "ads_config.json"), "utf8"));
const extraPath = path.join(__dirname, "remote_config_extra.json");
const extra = fs.existsSync(extraPath) ? JSON.parse(fs.readFileSync(extraPath, "utf8")) : {};
const configKey = extra.__configKey || "ads_config";
delete extra.__configKey;

const json = JSON.stringify(adsConfig, null, 2);

const entries = Object.entries(extra).map(([k, v]) =>
  `    <entry><key>${k}</key><value>${String(v)}</value></entry>`
);
entries.push(`    <entry>\n        <key>${configKey}</key>\n        <value><![CDATA[${json}]]></value>\n    </entry>`);
const xml = `<?xml version="1.0" encoding="utf-8"?>\n<defaultsMap>\n${entries.join("\n")}\n</defaultsMap>\n`;
const xmlPath = path.join(root, "app/src/main/res/xml/remote_config_defaults.xml");
fs.writeFileSync(xmlPath, xml);

const parameters = {};
for (const [k, v] of Object.entries(extra)) {
  parameters[k] = {
    defaultValue: { value: String(v) },
    valueType: typeof v === "boolean" ? "BOOLEAN" : typeof v === "number" ? "NUMBER" : "STRING",
  };
}
parameters[configKey] = { defaultValue: { value: JSON.stringify(adsConfig) }, valueType: "JSON" };
fs.writeFileSync(
  path.join(__dirname, "firebase_remote_config_template.json"),
  JSON.stringify({ parameters }, null, 2) + "\n"
);

const template = fs.readFileSync(path.join(__dirname, "ads_config_editor.template.html"), "utf8");
const html = template.replace("__DEFAULT_CONFIG__", () => json.replace(/<\//g, "<\\/"));
fs.writeFileSync(path.join(root, "ads_config_editor.html"), html);

console.log(`Đã tạo:\n  ${path.relative(root, xmlPath)}\n  tools/firebase_remote_config_template.json\n  ads_config_editor.html`);
