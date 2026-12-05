# Configuration / コンフィグ設定

Configuration file location / 設定ファイルの場所:
`config/apotheosis_material_things-common.toml`

---

## English

### `[hostile_mob_drops]`

| Key | Type | Default | Range | Description |
| --- | --- | --- | --- | --- |
| `enableCommonMaterialDrop` | `boolean` | `true` | `true` / `false` | Enables or disables common rarity material drops from hostile mobs. |
| `dropChance` | `double` | `0.04` | `0.0` ~ `1.0` | Base probability for a hostile mob to drop a common rarity material (`0.04` = 4%). |
| `lootingBonusPerLevel` | `double` | `0.01` | `0.0` ~ `1.0` | Additional drop probability added per level of Looting (`0.01` = +1% per level). Final chance is clamped to `1.0` (100%). |
| `requirePlayerKill` | `boolean` | `false` | `true` / `false` | When `true`, common rarity materials only drop if the hostile mob was killed by a player. |

### `[high_hp_mob_drops]`

| Key | Type | Default | Range | Description |
| --- | --- | --- | --- | --- |
| `highHpDropsHostileOnly` | `boolean` | `true` | `true` / `false` | When `true`, high-HP bonus drops (random gems and tiered materials) only apply to hostile mobs. |
| `highHpDropsRequirePlayerKill` | `boolean` | `false` | `true` / `false` | When `true`, high-HP bonus drops only trigger if the mob was killed by a player. |
| `enableHighHpGemDrop` | `boolean` | `true` | `true` / `false` | Enables random gem drops from mobs with high max health. |
| `gemMinMaxHealth` | `double` | `50.0` | `1.0` ~ `1000000.0` | Minimum max health required for a mob to be eligible for random gem drops. |
| `gemBaseChance` | `double` | `0.01` | `0.0` ~ `1.0` | Base gem drop chance when max health reaches `gemMinMaxHealth` (`0.01` = 1%). |
| `gemHealthStep` | `double` | `100.0` | `1.0` ~ `1000000.0` | Max health increment above `gemMinMaxHealth` required to gain `gemChancePerStep`. |
| `gemChancePerStep` | `double` | `0.01` | `0.0` ~ `1.0` | Additional gem drop chance gained per `gemHealthStep` (`0.01` = +1%). |
| `gemMaxChance` | `double` | `1.0` | `0.0` ~ `1.0` | Maximum cap for random gem drop probability (`1.0` = 100%). |
| `enableHighHpMaterialDrop` | `boolean` | `true` | `true` / `false` | Enables separate health-scaled rarity material drops (`LivingDropsEvent`). |
| `highHpMaterialDropChance` | `double` | `0.01` | `0.0` ~ `1.0` | Flat drop chance for health-scaled rarity materials (`0.01` = 1%). |
| `highHpMaterialHealthStep` | `double` | `100.0` | `1.0` ~ `1000000.0` | Max health step per rarity tier (`<100` = Common, `100+` = Uncommon, `+1` tier per step up to Ancient / Esoteric). |

---

## 日本語

### `[hostile_mob_drops]`

| キー | データ型 | デフォルト値 | 範囲 | 説明 |
| --- | --- | --- | --- | --- |
| `enableCommonMaterialDrop` | `boolean` | `true` | `true` / `false` | 敵モブからのコモンレアリティマテリアルドロップを有効/無効にします。 |
| `dropChance` | `double` | `0.04` | `0.0` ～ `1.0` | 敵モブがコモンレアリティマテリアルをドロップする基本確率（`0.04` = 4%）。 |
| `lootingBonusPerLevel` | `double` | `0.01` | `0.0` ～ `1.0` | エンチャント「ドロップ増加」1レベルごとに加算される確率（`0.01` = +1%/Lv）。最終確率は最大 `1.0`（100%）に制限されます。 |
| `requirePlayerKill` | `boolean` | `false` | `true` / `false` | `true` にすると、プレイヤーによって倒された場合のみドロップするようになります。 |

### `[high_hp_mob_drops]`

| キー | データ型 | デフォルト値 | 範囲 | 説明 |
| --- | --- | --- | --- | --- |
| `highHpDropsHostileOnly` | `boolean` | `true` | `true` / `false` | `true` にすると、高HPモブ追加ドロップ（ジェム・階層別マテリアル）を敵モブのみに限定します。 |
| `highHpDropsRequirePlayerKill` | `boolean` | `false` | `true` / `false` | `true` にすると、プレイヤーによって倒された場合のみ高HPモブ追加ドロップが発生します。 |
| `enableHighHpGemDrop` | `boolean` | `true` | `true` / `false` | 高最大HPモブからのランダムジェムドロップを有効/無効にします。 |
| `gemMinMaxHealth` | `double` | `50.0` | `1.0` ～ `1000000.0` | ランダムジェムドロップの対象となる最低最大HP。 |
| `gemBaseChance` | `double` | `0.01` | `0.0` ～ `1.0` | 最大HPが `gemMinMaxHealth` 以上のときの基本ジェムドロップ確率（`0.01` = 1%）。 |
| `gemHealthStep` | `double` | `100.0` | `1.0` ～ `1000000.0` | 確率加算が発生するごとの最大HP増加量。 |
| `gemChancePerStep` | `double` | `0.01` | `0.0` ～ `1.0` | `gemHealthStep` ごとに加算されるジェムドロップ確率（`0.01` = +1%）。 |
| `gemMaxChance` | `double` | `1.0` | `0.0` ～ `1.0` | ジェムドロップ確率の上限（`1.0` = 100%）。 |
| `enableHighHpMaterialDrop` | `boolean` | `true` | `true` / `false` | ルートテーブル枠とは別枠の最大HP連動レアリティマテリアルドロップを有効/無効にします。 |
| `highHpMaterialDropChance` | `double` | `0.01` | `0.0` ～ `1.0` | 最大HP連動レアリティマテリアルのドロップ確率（`0.01` = 1% 一律）。 |
| `highHpMaterialHealthStep` | `double` | `100.0` | `1.0` ～ `1000000.0` | レアリティ上昇ごとの最大HPステップ（`100` 未満 = コモン、`100` 以上 = アンコモン、以降100ごとに上昇し Ancient / Esoteric まで対応）。 |
