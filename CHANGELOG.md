# Changelog / 変更履歴

## [1.1.0-beta] - 2026-12-05

### English
- Added `HighHealthMobDropHandler` (`LivingDropsEvent`) for mobs with high max health:
  - **Random Gem Drops:** Hostile mobs with max health >= 50 drop a random gem (rarity selected randomly across all registered tiers including Apotheotic Additions) at 1% base chance, +1% per additional 100 max health.
  - **Health-Scaled Rarity Material Drops:** Separate from the loot-table common material drop, hostile mobs have a flat 1% chance to drop a rarity material scaled by max health (`<100` = Common, `100+` = Uncommon, +1 tier per 100 max health up to Ancient / Esoteric).
- Added corresponding configuration options under `[high_hp_mob_drops]` in `apotheosis_material_things-common.toml`, plus bilingual localization and documentation (`CONFIG.md`, `README.md`).

### 日本語
- 高最大HPモブ向けの追加ドロップ処理 `HighHealthMobDropHandler`（`LivingDropsEvent`）を追加:
  - **ランダムジェムドロップ:** 最大HP 50以上の敵モブから、基本 1%（最大HPが100増えるごとに +1%）の確率でランダムな種類のジェムをドロップ（レアリティは Apotheotic Additions を含む全登録レアリティからランダム）。
  - **最大HP連動レアリティマテリアルドロップ:** ルートテーブルのコモンドロップとは別枠で、一律 1% の確率で最大HPに応じたレアリティマテリアルをドロップ（100未満=コモン、100以上=アンコモン、以降100ごとに上昇し Ancient / Esoteric まで対応）。
- `apotheosis_material_things-common.toml` の `[high_hp_mob_drops]` セクションに各種設定項目を追加し、日英言語ファイルおよびドキュメント（`CONFIG.md`、`README.md`）を更新。

## [1.0.2-beta] - 2026-11-19

### English
- Added `IExtensionPoint.DisplayTest` (`IGNORESERVERONLY`) and `displayTest="IGNORE_ALL_VERSION"` in `mods.toml` so the mod works when installed on the server side only in multiplayer without requiring clients to install it.

### 日本語
- マルチプレイでサーバー側のみに導入した場合でもクライアント未導入のまま接続・動作できるよう、`IExtensionPoint.DisplayTest` (`IGNORESERVERONLY`) および `mods.toml` の `displayTest="IGNORE_ALL_VERSION"` を設定しました。

## [1.0.1-beta] - 2026-11-18

### English
- Promoted release stage from Alpha to Beta after verifying loot table viewer compatibility with Advanced Loot Info.
- Updated documentation (`README.md`) with compatibility testing notes.

### 日本語
- Advanced Loot Info を用いたルートテーブル表示対応テストの結果を受け、リリース段階を Alpha から Beta へ引き上げ。
- 動作確認テストについての記載を `README.md` に追記。

## [1.0.1-alpha] - 2026-11-18

### English
- Switched hostile mob common material drops from Global Loot Modifiers to direct `LootPool` injection via `LootTableLoadEvent`, enabling loot table viewer mods (such as JER and EMI Loot) to display the drop and its Looting chance.

### 日本語
- 敵モブのコモンレアリティマテリアルドロップを Global Loot Modifier から `LootTableLoadEvent` によるルートテーブルへの直接 `LootPool` 追加方式に変更し、JER や EMI Loot などのルートテーブル表示系MODでドロップ情報・ドロップ増加確率が表示されるように修正。

## [1.0.0-alpha] - 2026-11-18

### English
- Initial alpha release for Minecraft 1.20.1 (Forge).
- Added Global Loot Modifier (`apotheosis_material_things:add_common_material`) to drop `apotheosis:common_material` from all hostile mobs with a 4% base chance affected by Looting (+1% per level by default).
- Added 4-to-1 shapeless compression recipes from Common up to Ancient (`apotheosis:ancient_material`).
- Added optional conditional compression recipes for Apotheotic Additions (`artifact_material`, `heirloom_material`, `esoteric_material`).
- Added optional conditional shaped recipe for `esotericreforging:esoteric_reforging_table` using Ancient Reforging Table, Echo Shards, and Esoteric Materials.
- Added common configuration (`apotheosis_material_things-common.toml`) and bilingual documentation (`en_us` / `ja_jp`).

### 日本語
- Minecraft 1.20.1 (Forge) 向けの初期 Alpha リリース。
- すべての敵モブのルートテーブルに、基本 4%（ドロップ増加エンチャントでレベルごとに +1%）の確率で `apotheosis:common_material` をドロップする Global Loot Modifier (`apotheosis_material_things:add_common_material`) を追加。
- コモンからエンシェント (`apotheosis:ancient_material`) までの 4:1 無定形圧縮レシピを追加。
- Apotheotic Additions 導入時向けのオプション連携圧縮レシピ（`artifact_material`、`heirloom_material`、`esoteric_material`）を追加。
- Apotheotic Additions・Ancient Reforging・Esoteric Reforging 導入時向けのオプション連携レシピとして `esotericreforging:esoteric_reforging_table` のクラフトレシピを追加。
- 共通コンフィグ (`apotheosis_material_things-common.toml`) および日英バイリンガル対応ドキュメント・言語ファイルを追加。
