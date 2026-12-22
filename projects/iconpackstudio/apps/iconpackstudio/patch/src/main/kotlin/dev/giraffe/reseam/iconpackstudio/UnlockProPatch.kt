// SPDX-License-Identifier: GPL-3.0-or-later
// Verified DEX target: 2.5 build 007 (250070).
@file:Suppress("unused")
package dev.giraffe.reseam.iconpackstudio

import app.reseam.patch.*

// Build 007 uses Ln42; for LicenseStatus. Resolve by its unique semantic anchor.
private val licenseStatusClass = klass("Icon Pack Studio LicenseStatus") {
    strings("LicenseStatus(hasProAccess=")
}

// Parameter zero initializes hasProAccess; parameter one remains subscription state.
private val licenseStatusConstructor = licenseStatusClass.method("<init>") {
    params(Type.Boolean, Type.Boolean)
    returns(Type.Void)
}

// Build 007 renamed the no-argument aggregate from b() to a().
// b(Context) now delegates to a(); do not patch the unrelated overload by name.
private val purchaseFlagsClass = klass("ginlemon.flower.ipsLicense.billing.a")
private val purchaseActive = purchaseFlagsClass.method("a") {
    params()
    returns(Type.Boolean)
}

val enableIconPackStudioPro = patch(IconPackStudioPatchStrings.enable_pro) {
    description(IconPackStudioPatchStrings.enable_pro_description)
    compatibleWith("ginlemon.iconpackstudio"("2.5 build 007", 250070))
    execute {
        licenseStatusConstructor.before {
            param(0).assign(bool(true))
        }
        purchaseActive.alwaysReturn(true)
    }
}
