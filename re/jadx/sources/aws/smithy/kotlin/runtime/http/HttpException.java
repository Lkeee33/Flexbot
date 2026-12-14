package aws.smithy.kotlin.runtime.http;

import aws.smithy.kotlin.runtime.ErrorMetadata;
import aws.smithy.kotlin.runtime.SdkBaseException;
import aws.smithy.kotlin.runtime.collections.MutableAttributes;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpException.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HttpException extends SdkBaseException {
    public final HttpErrorCode errorCode;

    /* JADX INFO: compiled from: HttpException.kt */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpErrorCode.values().length];
            try {
                iArr[HttpErrorCode.CONNECT_TIMEOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpErrorCode.TLS_NEGOTIATION_TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HttpErrorCode.SDK_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpException(IOException iOException, HttpErrorCode errorCode) {
        super(iOException);
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.errorCode = errorCode;
        MutableAttributes mutableAttributes = getSdkErrorMetadata().attributes;
        ErrorMetadata.INSTANCE.getClass();
        mutableAttributes.set(ErrorMetadata.Retryable, true);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String string = super.toString();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        HttpErrorCode httpErrorCode = this.errorCode;
        if (iArr[httpErrorCode.ordinal()] == 3) {
            return string;
        }
        return string + "; HttpErrorCode(" + httpErrorCode + ')';
    }
}
