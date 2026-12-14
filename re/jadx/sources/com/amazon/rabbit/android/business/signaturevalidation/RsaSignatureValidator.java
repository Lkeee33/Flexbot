package com.amazon.rabbit.android.business.signaturevalidation;

import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.avd.business.AVDEncryptor;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: RsaSignatureValidator.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/business/signaturevalidation/RsaSignatureValidator;", "Lcom/amazon/rabbit/android/business/signaturevalidation/SignatureValidator;", "<init>", "()V", "isSignatureValid", "", "data", "", "signature", "key", "createPublicKey", "Ljava/security/PublicKey;", "createKeyFactory", "Ljava/security/KeyFactory;", "createPublicKeySpec", "Ljava/security/spec/X509EncodedKeySpec;", "createSignatureObject", "Ljava/security/Signature;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RsaSignatureValidator implements SignatureValidator {
    public static final int $stable = 0;

    @Inject
    public RsaSignatureValidator() {
    }

    private final KeyFactory createKeyFactory() throws ValidationFailedException {
        try {
            KeyFactory keyFactory = KeyFactory.getInstance(AVDEncryptor.RSA_KEY_SPEC_NAME);
            Intrinsics.checkNotNull(keyFactory);
            return keyFactory;
        } catch (NoSuchAlgorithmException e2) {
            throw new ValidationFailedException(e2);
        }
    }

    private final PublicKey createPublicKey(String key) throws ValidationFailedException {
        try {
            PublicKey publicKeyGeneratePublic = createKeyFactory().generatePublic(createPublicKeySpec(key));
            Intrinsics.checkNotNull(publicKeyGeneratePublic);
            return publicKeyGeneratePublic;
        } catch (InvalidKeySpecException e2) {
            throw new ValidationFailedException(e2);
        }
    }

    private final X509EncodedKeySpec createPublicKeySpec(String key) throws ValidationFailedException {
        try {
            return new X509EncodedKeySpec(Base64.decode(key, 0));
        } catch (IllegalArgumentException e2) {
            throw new ValidationFailedException(e2);
        } catch (NullPointerException e3) {
            throw new ValidationFailedException(e3);
        }
    }

    private final Signature createSignatureObject() throws ValidationFailedException {
        try {
            Signature signature = Signature.getInstance("SHA256WithRSA");
            Intrinsics.checkNotNull(signature);
            return signature;
        } catch (NoSuchAlgorithmException e2) {
            throw new ValidationFailedException(e2);
        }
    }

    @Override // com.amazon.rabbit.android.business.signaturevalidation.SignatureValidator
    public boolean isSignatureValid(String data, String signature, String key) throws SignatureException, ValidationFailedException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(key, "key");
        PublicKey publicKeyCreatePublicKey = createPublicKey(key);
        Signature signatureCreateSignatureObject = createSignatureObject();
        try {
            byte[] bArrDecode = Base64.decode(signature, 0);
            signatureCreateSignatureObject.initVerify(publicKeyCreatePublicKey);
            byte[] bytes = data.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            signatureCreateSignatureObject.update(bytes);
            return signatureCreateSignatureObject.verify(bArrDecode);
        } catch (IllegalArgumentException | InvalidKeyException | SignatureException unused) {
            return false;
        }
    }
}
