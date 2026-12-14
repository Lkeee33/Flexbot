package aws.smithy.kotlin.runtime.http.auth;

import aws.smithy.kotlin.runtime.identity.IdentityProvider;
import aws.smithy.kotlin.runtime.identity.IdentityProviderConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthScheme.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface AuthScheme {
    /* JADX INFO: renamed from: getSchemeId-DepwgT4 */
    String mo10465getSchemeIdDepwgT4();

    HttpSigner getSigner();

    default IdentityProvider identityProvider(IdentityProviderConfig identityProviderConfig) {
        Intrinsics.checkNotNullParameter(identityProviderConfig, "identityProviderConfig");
        return identityProviderConfig.mo10406identityProviderForSchemekHcdgsI(mo10465getSchemeIdDepwgT4());
    }
}
