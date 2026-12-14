package aws.sdk.kotlin.runtime.auth.credentials;

import aws.smithy.kotlin.runtime.auth.awscredentials.CredentialsProviderException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImdsCredentialsProviderKt {
    private static final String CODE_ASSUME_ROLE_UNAUTHORIZED_ACCESS = "AssumeRoleUnauthorizedAccess";
    private static final String PROVIDER_NAME = "IMDSv2";

    /* JADX INFO: Access modifiers changed from: private */
    public static final CredentialsProviderException wrapAsCredentialsProviderException(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        Intrinsics.checkNotNullParameter(message, "message");
        return new CredentialsProviderException(message, th);
    }
}
