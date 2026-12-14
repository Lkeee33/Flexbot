package com.amazon.lastmile.mobile.security;

import com.amazon.accesspoint.security.commons.CryptoConstants;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PublicKeyJvm.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/mobile/security/ECPublicKeyCompression;", "", "<init>", "()V", "secp256r1", "Ljava/security/spec/ECParameterSpec;", "compress", "", "publicKey", "Ljava/security/interfaces/ECPublicKey;", "decompress", "compressedKey", "createKey", "x", "Ljava/math/BigInteger;", "y", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ECPublicKeyCompression {
    public static final ECPublicKeyCompression INSTANCE = new ECPublicKeyCompression();
    private static final ECParameterSpec secp256r1;

    static {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(CryptoConstants.EC_ALGORITHM);
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        java.security.PublicKey publicKey = keyPairGenerator.generateKeyPair().getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
        Intrinsics.checkNotNullExpressionValue(params, "run(...)");
        secp256r1 = params;
    }

    private ECPublicKeyCompression() {
    }

    public final byte[] compress(ECPublicKey publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        ECPoint w2 = publicKey.getW();
        byte[] byteArray = w2.getAffineX().toByteArray();
        System.out.println((Object) (byteArray.length + " " + w2.getAffineY().testBit(0) + " " + w2.getAffineX() + ", " + w2.getAffineY()));
        Intrinsics.checkNotNull(byteArray);
        byte[] bArrCopyInto$default = ArraysKt___ArraysJvmKt.copyInto$default(byteArray, new byte[33], 33 - byteArray.length, 0, 0, 12, (Object) null);
        bArrCopyInto$default[0] = (byte) (w2.getAffineY().testBit(0) ? 3 : 2);
        return bArrCopyInto$default;
    }

    public final ECPublicKey createKey(String x2, String y2) {
        Intrinsics.checkNotNullParameter(x2, "x");
        Intrinsics.checkNotNullParameter(y2, "y");
        return createKey(new BigInteger(x2), new BigInteger(y2));
    }

    public final ECPublicKey createKey(BigInteger x2, BigInteger y2) throws InvalidKeySpecException {
        Intrinsics.checkNotNullParameter(x2, "x");
        Intrinsics.checkNotNullParameter(y2, "y");
        java.security.PublicKey publicKeyGeneratePublic = java.security.KeyFactory.getInstance(CryptoConstants.EC_ALGORITHM).generatePublic(new ECPublicKeySpec(new ECPoint(x2, y2), secp256r1));
        Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        return (ECPublicKey) publicKeyGeneratePublic;
    }

    public final ECPublicKey decompress(byte[] compressedKey) {
        byte b2;
        Intrinsics.checkNotNullParameter(compressedKey, "compressedKey");
        if (compressedKey.length != 33 || ((b2 = compressedKey[0]) != 2 && b2 != 3)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        BigInteger bigInteger = new BigInteger(1, ArraysKt___ArraysJvmKt.copyOfRange(compressedKey, 1, 33));
        ECParameterSpec eCParameterSpec = secp256r1;
        BigInteger a2 = eCParameterSpec.getCurve().getA();
        BigInteger b3 = eCParameterSpec.getCurve().getB();
        ECField field = eCParameterSpec.getCurve().getField();
        Intrinsics.checkNotNull(field, "null cannot be cast to non-null type java.security.spec.ECFieldFp");
        BigInteger p2 = ((ECFieldFp) field).getP();
        BigInteger bigIntegerModPow = bigInteger.modPow(BigInteger.valueOf(3L), p2).add(a2.multiply(bigInteger)).add(b3).mod(p2).modPow(p2.add(BigInteger.valueOf(1L)).divide(BigInteger.valueOf(4L)), p2);
        if (bigIntegerModPow.testBit(0) ^ (compressedKey[0] == 3)) {
            bigIntegerModPow = p2.subtract(bigIntegerModPow);
        }
        Intrinsics.checkNotNull(bigIntegerModPow);
        return createKey(bigInteger, bigIntegerModPow);
    }
}
