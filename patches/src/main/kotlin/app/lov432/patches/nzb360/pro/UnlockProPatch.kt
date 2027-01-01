package app.lov432.patches.nzb360.pro

import app.lov432.patches.shared.Constants.COMPATIBILITY_NZB360
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch

@Suppress("unused")
val unlockProPatch = patch(
    name = "Unlock Pro",
    description = "Unlocks Pro features.",
) {
    compatibleWith(COMPATIBILITY_NZB360)

    execute {
        val returnTrue = """
            const/4 v0, 0x1
            return v0
        """

        IsUnlockedFingerprint.method.addInstructions(0, returnTrue)
        IsAASubscriptionActiveFingerprint.method.addInstructions(0, returnTrue)
    }
}
