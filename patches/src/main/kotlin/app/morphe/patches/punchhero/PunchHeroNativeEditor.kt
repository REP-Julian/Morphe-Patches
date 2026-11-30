package app.morphe.patches.punchhero

import java.security.MessageDigest

internal object PunchHeroNativeEditor {
    const val ARM64 = "lib/arm64-v8a/libil2cpp.so"
    private const val SIZE_V1 = 27_542_768
    private const val SIZE_V2 = 27_542_784

    private val RET_VOID = byteArrayOf(
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val RET_ZERO = byteArrayOf(
        0x00, 0x00, 0x80.toByte(), 0x52, // MOV W0, #0
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val RET_ONE = byteArrayOf(
        0x20, 0x00, 0x80.toByte(), 0x52, // MOV W0, #1
        0xC0.toByte(), 0x03, 0x5F, 0xD6.toByte(), // RET
    )

    private val MOV_W19_120 = byteArrayOf(0x13, 0x0F, 0x80.toByte(), 0x52) // MOV W19, #120

    private val ZERO_COST_V1: List<Pair<Int, ByteArray>> = listOf(
        0x00C41C1C to RET_ZERO, // ShopItemInfo.get_coin() -> 0
    )

    private val ZERO_COST_V2: List<Pair<Int, ByteArray>> = listOf(
        0x00C3FDB8 to RET_ZERO, // ShopItemInfo.get_coin() -> 0
    )

    private val UNLOCK_COSTUMES_V1: List<Pair<Int, ByteArray>> = listOf(
        0x00C41C0C to RET_ZERO, // ShopItemInfo.get_hide() -> false
        0x00C422C4 to RET_ONE,  // ShopItemInfo.get_purchased() -> true
        0x00C3C710 to RET_ONE,  // SetItemInfo.get_purchased() -> true
        0x00C33BA8 to RET_ONE,  // SaveData.IsItemPurchased(int) -> true
    )

    private val UNLOCK_COSTUMES_V2: List<Pair<Int, ByteArray>> = listOf(
        0x00C3FDA8 to RET_ZERO, // ShopItemInfo.get_hide() -> false
        0x00C40460 to RET_ONE,  // ShopItemInfo.get_purchased() -> true
        0x00C3A8AC to RET_ONE,  // SetItemInfo.get_purchased() -> true
        0x00C31B90 to RET_ONE,  // SaveData.IsItemPurchased(int) -> true
    )

    private val UNLOCK_BOXERS_V1: List<Pair<Int, ByteArray>> = listOf(
        0x00B550F4 to RET_ONE, // BoxerData.get_unlocked() -> true
    )

    private val UNLOCK_BOXERS_V2: List<Pair<Int, ByteArray>> = listOf(
        0x00B550A4 to RET_ONE, // BoxerData.get_unlocked() -> true
    )

    private fun build120FpsEdits(gmStart: Int, flurry: Int, setTargetFps: Int): List<Pair<Int, ByteArray>> {
        val cave = flurry + 4
        val trampoline = byteArrayOf(
            0x00, 0x0F, 0x80.toByte(), 0x52,       // MOV W0, #120
            0xFE.toByte(), 0x0F, 0x1F, 0xF8.toByte(), // STR X30, [SP, #-16]!
        ) + encodeBranchLink(cave + 8, setTargetFps) + byteArrayOf(
            0xFE.toByte(), 0x07, 0x41, 0xF8.toByte(), // LDR X30, [SP], #16
            0xFF.toByte(), 0x83.toByte(), 0x01, 0xD1.toByte(), // SUB SP, SP, #0x60
        ) + encodeBranch(cave + 20, gmStart + 4)

        return listOf(
            flurry to RET_VOID,
            cave to trampoline,
            gmStart to encodeBranch(gmStart, cave),
            setTargetFps + 12 to MOV_W19_120,
        )
    }

    fun zeroCostShop(bytes: ByteArray): ByteArray = when (bytes.size) {
        SIZE_V1 -> applyPatches(bytes, ZERO_COST_V1)
        SIZE_V2 -> applyPatches(bytes, ZERO_COST_V2)
        else -> error("Unexpected libil2cpp.so size: ${bytes.size} (expected $SIZE_V1 or $SIZE_V2)")
    }

    fun unlockAllCostumes(bytes: ByteArray): ByteArray = when (bytes.size) {
        SIZE_V1 -> applyPatches(bytes, UNLOCK_COSTUMES_V1)
        SIZE_V2 -> applyPatches(bytes, UNLOCK_COSTUMES_V2)
        else -> error("Unexpected libil2cpp.so size: ${bytes.size} (expected $SIZE_V1 or $SIZE_V2)")
    }

    fun unlockAllBoxers(bytes: ByteArray): ByteArray = when (bytes.size) {
        SIZE_V1 -> applyPatches(bytes, UNLOCK_BOXERS_V1)
        SIZE_V2 -> applyPatches(bytes, UNLOCK_BOXERS_V2)
        else -> error("Unexpected libil2cpp.so size: ${bytes.size} (expected $SIZE_V1 or $SIZE_V2)")
    }

    fun unlock120Fps(bytes: ByteArray): ByteArray = when (bytes.size) {
        SIZE_V1 -> applyPatches(bytes, build120FpsEdits(0x00BDE684, 0x00BC24D4, 0x0178DD5C))
        SIZE_V2 -> applyPatches(bytes, build120FpsEdits(0x00BDC7B8, 0x00BC0608, 0x0178DD88))
        else -> error("Unexpected libil2cpp.so size: ${bytes.size} (expected $SIZE_V1 or $SIZE_V2)")
    }

    private fun int32LE(v: Int): ByteArray = byteArrayOf(
        (v and 0xFF).toByte(),
        ((v ushr 8) and 0xFF).toByte(),
        ((v ushr 16) and 0xFF).toByte(),
        ((v ushr 24) and 0xFF).toByte(),
    )

    private fun encodeBranch(from: Int, to: Int): ByteArray =
        int32LE(0x14000000 or (((to - from) ushr 2) and 0x03FFFFFF))

    private fun encodeBranchLink(from: Int, to: Int): ByteArray =
        int32LE(0x94000000.toInt() or (((to - from) ushr 2) and 0x03FFFFFF))

    private fun applyPatches(bytes: ByteArray, edits: List<Pair<Int, ByteArray>>): ByteArray {
        val out = bytes.copyOf()
        for ((offset, patch) in edits) {
            require(offset >= 0 && offset + patch.size <= out.size) {
                "Out of bounds patch offset: 0x${offset.toString(16)}"
            }
            System.arraycopy(patch, 0, out, offset, patch.size)
        }
        return out
    }

    @Suppress("unused")
    fun sha256(bytes: ByteArray): String =
        MessageDigest.getInstance("SHA-256").digest(bytes).joinToString("") { "%02x".format(it) }
}
