package app.lov432.patches.nzb360.pro

import app.morphe.patcher.Fingerprint
import com.android.tools.smali.dexlib2.AccessFlags

/**
 * The central license gate: NZB360LicenseHelper.isUnlocked(Service, boolean).
 *
 * Every other unlock check delegates here (isLocked, isUnlocked$default, and the
 * per-module gates), so forcing this to return true unlocks everything. The no-arg
 * isUnlocked() methods on other classes are only thin wrappers, which is why the
 * defining class and the (Service, boolean) parameters are pinned here.
 */
object IsUnlockedFingerprint : Fingerprint(
    definingClass = "Lcom/kevinforeman/nzb360/helpers/NZB360LicenseHelper;",
    name = "isUnlocked",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = listOf(
        "Lcom/kevinforeman/nzb360/helpers/NZB360LicenseHelper\$Service;",
        "Z",
    ),
)

/**
 * NZB360LicenseHelper.isAASubscriptionActive(): the all-access subscription flag.
 * isUnlocked() checks this first, and other code reads it directly, so force it true too.
 */
object IsAASubscriptionActiveFingerprint : Fingerprint(
    definingClass = "Lcom/kevinforeman/nzb360/helpers/NZB360LicenseHelper;",
    name = "isAASubscriptionActive",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    returnType = "Z",
    parameters = emptyList(),
)
