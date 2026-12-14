package aws.smithy.kotlin.runtime.hashing;

import aws.smithy.kotlin.runtime.content.BigInteger;
import com.amazon.accesspoint.security.commons.CryptoConstants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.InvalidKeySpecException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EcdsaJVM.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class EcdsaJVMKt {
    public static final byte[] ecdsaSecp256r1(byte[] key, byte[] message) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        BigInteger bigInteger = new BigInteger(key);
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(CryptoConstants.EC_ALGORITHM);
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
        Intrinsics.checkNotNull(privateKey, "null cannot be cast to non-null type java.security.interfaces.ECPrivateKey");
        PrivateKey privateKeyGeneratePrivate = KeyFactory.getInstance(CryptoConstants.EC_ALGORITHM).generatePrivate(new ECPrivateKeySpec(toJvm(bigInteger), ((ECPrivateKey) privateKey).getParams()));
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKeyGeneratePrivate);
        signature.update(message);
        byte[] bArrSign = signature.sign();
        Intrinsics.checkNotNullExpressionValue(bArrSign, "sign(...)");
        return bArrSign;
    }

    private static final java.math.BigInteger toJvm(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.delegate.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return new java.math.BigInteger(1, byteArray);
    }
}
