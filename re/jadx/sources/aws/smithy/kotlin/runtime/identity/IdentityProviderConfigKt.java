package aws.smithy.kotlin.runtime.identity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityProviderConfig.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class IdentityProviderConfigKt {
    public static final IdentityProviderConfig asIdentityProviderConfig(final IdentityProvider identityProvider) {
        Intrinsics.checkNotNullParameter(identityProvider, "<this>");
        return new IdentityProviderConfig() { // from class: aws.smithy.kotlin.runtime.identity.IdentityProviderConfigKt.asIdentityProviderConfig.1
            @Override // aws.smithy.kotlin.runtime.identity.IdentityProviderConfig
            /* JADX INFO: renamed from: identityProviderForScheme-kHcdgsI */
            public final IdentityProvider mo10406identityProviderForSchemekHcdgsI(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return identityProvider;
            }
        };
    }
}
