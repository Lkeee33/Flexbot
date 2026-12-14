package aws.smithy.kotlin.runtime.auth.awssigning;

import aws.smithy.kotlin.runtime.content.BigInteger;
import aws.smithy.kotlin.runtime.text.encoding.HexKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* JADX INFO: compiled from: SigV4aSignatureCalculator.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SigV4aSignatureCalculatorKt {
    public static final byte MAX_KDF_COUNTER_ITERATIONS = -2;
    private static final BigInteger N_MINUS_TWO = toPositiveBigInteger(HexKt.decodeHexBytes("FFFFFFFF00000000FFFFFFFFFFFFFFFFBCE6FAADA7179E84F3B9CAC2FC63254F"));

    public static final BigInteger getN_MINUS_TWO() {
        return N_MINUS_TWO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BigInteger toPositiveBigInteger(byte[] bArr) {
        return new BigInteger(ArraysKt___ArraysJvmKt.plus(new byte[]{0}, bArr));
    }
}
