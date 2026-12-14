package aws.sdk.kotlin.runtime.auth.credentials;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImdsCredentialsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ImdsCredentialsException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImdsCredentialsException(String profileName, Exception cause) {
        super(TwilightCalculator$$ExternalSyntheticOutline0.m('\"', profileName, new StringBuilder("Failed to load credentials for EC2 instance profile \"")), cause);
        Intrinsics.checkNotNullParameter(profileName, "profileName");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }
}
