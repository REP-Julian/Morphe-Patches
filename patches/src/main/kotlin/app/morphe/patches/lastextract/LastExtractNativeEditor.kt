package app.morphe.patches.lastextract

import java.security.MessageDigest

/**
 * Last Extract 0.0.47 ARM64 IL2CPP native edits.
 */
internal object LastExtractNativeEditor {
    const val ARM64 = "lib/arm64-v8a/libil2cpp.so"

    private val RET_FALSE = byteArrayOf(
        0x00, 0x00, 0x80.toByte(), 0x52, // MOV W0, #0
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val RET_TRUE = byteArrayOf(
        0x20, 0x00, 0x80.toByte(), 0x52, // MOV W0, #1
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val RET_VOID = byteArrayOf(
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val ADD_W1_W0_W20_LSL3 = byteArrayOf(0x01, 0x0C, 0x14, 0x0B) // ADD W1, W0, W20, LSL #3 (8x EXP)

    private val MOV_W0_1 = byteArrayOf(0x20, 0x00, 0x80.toByte(), 0x52) // MOV W0, #1
    private val MOV_W0_16M = byteArrayOf(0x00, 0x20, 0xA0.toByte(), 0x52) // MOV W0, #0x1000000
    private val MOV_W19_120 = byteArrayOf(0x13, 0x0F, 0x80.toByte(), 0x52) // MOV W19, #120

    private val SHOP_AND_UPGRADE_PATCHES: List<Pair<Int, ByteArray>> = listOf(
        // Shop / Chests / Gold (call-site GetMoneyNum -> 16M)
        0x5BDE1A8 to MOV_W0_16M, // UIStoreStoneBox.OnClickMainOne
        0x5BDE224 to MOV_W0_16M, // UIStoreStoneBox.OnClickMainOne #2
        0x5BDE3F4 to MOV_W0_16M, // UIStoreStoneBox.OnClickMainTen
        0x5BDE424 to MOV_W0_16M, // UIStoreStoneBox.OnClickMainTen #2
        0x5BD8AC4 to MOV_W0_16M, // UIStoreEquipBox.OnBuyOneClick
        0x5BD8CB0 to MOV_W0_16M, // UIStoreEquipBox.OnBuyTenClick
        0x5BDB944 to MOV_W0_16M, // UIStoreGoldItem.OnClickBuy
        0x5B29D0C to MOV_W0_16M, // ShopManager.BuyGoldItem
        0x5B294F8 to MOV_W0_16M, // ShopManager.BuyMaterialItem
        // Chip Slot Unlock, Recast, Equip/Part Packs, Skins, Blueprints
        0x5C2DA54 to MOV_W0_16M, // UIStoneDetailSlot.OnUnlock
        0x5C31D40 to MOV_W0_16M, // UIStoneWash.OnStoneWashBtnClick
        0x5C13F1C to MOV_W0_16M, // UIPartPackItem.OnBuyBtnClick
        0x5BCEA00 to MOV_W0_16M, // UISkinSelect.OnUnlockBtnClick
        0x5CD8C1C to MOV_W0_16M, // DataExtensions.CheckLevelUpByTier
        0x5CD8C54 to MOV_W0_16M, // DataExtensions.CheckLevelUpByTier #2
        // CheckMoney call sites -> 1 (Equip, Weapon Blueprint, Character & Weapon Skins)
        0x5BFEE94 to MOV_W0_1,   // UIEquipPartLevelUp.OnBtnLvUpClick
        0x5CFAAE0 to MOV_W0_1,   // EquipManager.PartLvUp
        0x5C3E3B4 to MOV_W0_1,   // UIWeaponInfo.OnClickLevelUp #1
        0x5C3E3D4 to MOV_W0_1,   // UIWeaponInfo.OnClickLevelUp #2
        0x5C42278 to MOV_W0_1,   // UIWeaponSkinInfo.OnUnlockBtnClick
        0x5BCF10C to MOV_W0_1,   // UISkinSelect.OnStarBtnClick
        // Zero currency deduction (meta-game MoneyManager only; BattleMoney untouched)
        0x5D08A94 to RET_VOID,   // MoneyManager.CostMoney(List<MoneyData>, ...)
        0x5D08BE4 to RET_VOID,   // MoneyManager.CostMoney(MoneyType, int, ...)
        0x5D08BF0 to RET_VOID,   // MoneyManager.CostMoney(int, int, ...)
        // Direct cost/upgrade checks
        0x5CD8CC8 to RET_TRUE,   // DataExtensions.CheckLevelUpByCost
        0x5CF7FE0 to RET_TRUE,   // EquipManager.CheckPartLvUpCostEnough
        0x5D0F518 to RET_FALSE,  // PowerManager.GetBuyNeedGem -> 0
    )

    private val CRASH_FIX_PATCHES: List<Pair<Int, ByteArray>> = listOf(
        0x5CF0F2C to RET_VOID,   // ActivityManager.OnBattleGiveUp -> RET
    )

    private val FPS_120_PATCHES: List<Pair<Int, ByteArray>> = listOf(
        0xAF3455C to MOV_W19_120, // Application.set_targetFrameRate -> 120
    )

    private val NO_ADS_EXP_PATCHES: List<Pair<Int, ByteArray>> = listOf(
        0xB7E68AC to RET_TRUE,          // IsNoAdsPremium #1 -> true
        0xB43FDC0 to RET_TRUE,          // IsNoAdsPremium #2 -> true
        0x5D08268 to ADD_W1_W0_W20_LSL3, // MoneyManager.AddMoney PlayerExp -> 8x gain
    )

    private fun validate(original: ByteArray) {
        require(original.size >= 0xB7E68B4) {
            "Unexpected libil2cpp.so size: ${original.size}"
        }
        // Verify key target instruction bytes instead of brittle full-file SHA-256
        val fpsInsn = original.copyOfRange(0xAF3455C, 0xAF34560)
        val expFps = byteArrayOf(0xF3.toByte(), 0x03, 0x00, 0x2A) // MOV W19, W0
        val alreadyFps = MOV_W19_120
        require(fpsInsn.contentEquals(expFps) || fpsInsn.contentEquals(alreadyFps)) {
            "Unsupported libil2cpp.so layout at 0xAF3455C"
        }
    }

    private fun apply(original: ByteArray, edits: List<Pair<Int, ByteArray>>): ByteArray {
        val out = original.copyOf()
        for ((offset, replacement) in edits) {
            replacement.copyInto(out, offset)
        }
        return out
    }

    fun zeroCostShopAndUpgrades(original: ByteArray): ByteArray {
        validate(original)
        return apply(original, SHOP_AND_UPGRADE_PATCHES)
    }

    fun fixReturnToBaseCrash(original: ByteArray): ByteArray =
        apply(original, CRASH_FIX_PATCHES)

    fun unlock120Fps(original: ByteArray): ByteArray =
        apply(original, FPS_120_PATCHES)

    fun noAdsAndExpBoost(original: ByteArray): ByteArray =
        apply(original, NO_ADS_EXP_PATCHES)
}
