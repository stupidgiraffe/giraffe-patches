# Icon Pack Studio 2.5 build 007 — Reseam 1.6.1

Target: `ginlemon.iconpackstudio`, version name `2.5 build 007`, version code `250070`. Engine and workspace plugin: `1.6.1`; current Manager: `1.13.0` (verified 2026-12-22).

The unique `LicenseStatus(hasProAccess=` anchor resolves to `Ln42;` in classes2.dex. Its `(ZZ)V` constructor assigns parameter zero to the Pro field and parameter one to the subscription field. The Pro hook preserves subscription state. The billing aggregate is now static `ginlemon.flower.ipsLicense.billing.a.a()Z`; `b(Context)Z` delegates to it. The earlier `b()Z` matcher no longer exists.

The public patch ID and permanent signer are preserved. Labels use the current SDK string-table API. This bundle advertises only build 007; older known bundles remain available in repository history.

Original base APK SHA-256: `46a07eaf6b7aee1bdea5e865f8a2f4d08de1467b9dd449cd569a003bad9f1d60`. No app binaries or signing secrets are stored in the repository.

Use the existing manual-only Icon Pack Studio workflow on this branch. It pins both SDK and CLI, uses the permanent signer secret, validates the signed catalog and uploads the resulting `.reseam`. No recurring builds or automated retries are configured.

Validation status: DEX targets inspected; compilation, signed bundle validation and exact-input patch-stage test pending. Device behavior remains unverified until a user-visible runtime check.
