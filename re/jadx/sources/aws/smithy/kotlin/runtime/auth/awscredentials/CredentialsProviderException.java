package aws.smithy.kotlin.runtime.auth.awscredentials;

import aws.smithy.kotlin.runtime.ClientException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CredentialsProviderException.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CredentialsProviderException extends ClientException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialsProviderException(String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
