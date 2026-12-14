package aws.sdk.kotlin.runtime.auth.credentials;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImdsProfileException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImdsProfileException(Exception cause) {
        super("Failed to load instance profile name", cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
