package aws.smithy.kotlin.runtime.awsprotocol;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtocolErrors.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class ErrorDetails implements AwsErrorDetails {
    public final String code;
    public final String message;
    public final String requestId;

    public ErrorDetails(String str, String str2, String str3) {
        this.code = str;
        this.message = str2;
        this.requestId = str3;
    }

    public static ErrorDetails copy$default(ErrorDetails errorDetails, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = errorDetails.code;
        }
        if ((i2 & 2) != 0) {
            str2 = errorDetails.message;
        }
        if ((i2 & 4) != 0) {
            str3 = errorDetails.requestId;
        }
        errorDetails.getClass();
        return new ErrorDetails(str, str2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorDetails)) {
            return false;
        }
        ErrorDetails errorDetails = (ErrorDetails) obj;
        return Intrinsics.areEqual(this.code, errorDetails.code) && Intrinsics.areEqual(this.message, errorDetails.message) && Intrinsics.areEqual(this.requestId, errorDetails.requestId);
    }

    @Override // aws.smithy.kotlin.runtime.awsprotocol.AwsErrorDetails
    public final String getCode() {
        return this.code;
    }

    @Override // aws.smithy.kotlin.runtime.awsprotocol.AwsErrorDetails
    public final String getMessage() {
        return this.message;
    }

    public final int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.requestId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ErrorDetails(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", requestId=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.requestId, sb);
    }
}
