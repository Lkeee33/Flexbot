package aws.smithy.kotlin.runtime.hashing;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Hmac.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class HmacKt {
    public static final byte[] hmac(byte[] key, byte[] message, HashFunction hashFunction) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hashFunction, "hashFunction");
        byte[] bArrResizeToBlock = resizeToBlock(key, hashFunction);
        byte[] bArrXor = xor(bArrResizeToBlock, (byte) 54);
        byte[] bArrXor2 = xor(bArrResizeToBlock, (byte) 92);
        HashFunction.update$default(hashFunction, bArrXor, 0, 0, 6, null);
        HashFunction.update$default(hashFunction, message, 0, 0, 6, null);
        byte[] bArrDigest = hashFunction.digest();
        HashFunction.update$default(hashFunction, bArrXor2, 0, 0, 6, null);
        HashFunction.update$default(hashFunction, bArrDigest, 0, 0, 6, null);
        return hashFunction.digest();
    }

    public static final byte[] hmac(byte[] key, byte[] message, Function0<? extends HashFunction> hashSupplier) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(hashSupplier, "hashSupplier");
        return hmac(key, message, hashSupplier.invoke());
    }

    private static final byte[] resizeToBlock(byte[] bArr, HashFunction hashFunction) {
        int blockSizeBytes = hashFunction.getBlockSizeBytes();
        if (bArr.length > blockSizeBytes) {
            bArr = HashFunctionKt.hash(bArr, hashFunction);
        }
        if (bArr.length >= blockSizeBytes) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, blockSizeBytes);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    private static final byte[] xor(byte[] bArr, byte b2) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = (byte) (bArr[i2] ^ b2);
        }
        return bArr2;
    }
}
