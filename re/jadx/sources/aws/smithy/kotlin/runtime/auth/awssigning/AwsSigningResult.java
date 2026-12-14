package aws.smithy.kotlin.runtime.auth.awssigning;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AwsSigningResult.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class AwsSigningResult<T> {
    public final T output;
    public final byte[] signature;

    /* JADX WARN: Multi-variable type inference failed */
    public AwsSigningResult(byte[] signature, Object obj) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.output = obj;
        this.signature = signature;
    }

    public static AwsSigningResult copy$default(AwsSigningResult awsSigningResult, Object obj, byte[] signature, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = awsSigningResult.output;
        }
        if ((i2 & 2) != 0) {
            signature = awsSigningResult.signature;
        }
        awsSigningResult.getClass();
        Intrinsics.checkNotNullParameter(signature, "signature");
        return new AwsSigningResult(signature, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AwsSigningResult.class != obj.getClass()) {
            return false;
        }
        AwsSigningResult awsSigningResult = (AwsSigningResult) obj;
        return Intrinsics.areEqual(this.output, awsSigningResult.output) && Arrays.equals(this.signature, awsSigningResult.signature);
    }

    public final int hashCode() {
        T t2 = this.output;
        return Arrays.hashCode(this.signature) + ((t2 != null ? t2.hashCode() : 0) * 31);
    }

    public final String toString() {
        return "AwsSigningResult(output=" + this.output + ", signature=" + Arrays.toString(this.signature) + ')';
    }
}
