package aws.sdk.kotlin.runtime.auth.credentials;

import aws.sdk.kotlin.runtime.ClientException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonCredentialsDeserializer.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class InvalidJsonCredentialsException extends ClientException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidJsonCredentialsException(String message) {
        super(message, null);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
