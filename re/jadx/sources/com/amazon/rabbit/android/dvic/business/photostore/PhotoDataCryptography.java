package com.amazon.rabbit.android.dvic.business.photostore;

import android.annotation.SuppressLint;
import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.eva.core.internal.config.ConfigurationConstants;
import com.amazon.rabbit.offlinesupportservice.EncryptionKeyAPI;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoDataCryptography.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoDataCryptography;", "Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoCryptography;", "encryptionKeyAPI", "Lcom/amazon/rabbit/offlinesupportservice/EncryptionKeyAPI;", "<init>", "(Lcom/amazon/rabbit/offlinesupportservice/EncryptionKeyAPI;)V", "encrypt", "", "data", "decrypt", "getCipher", "Ljavax/crypto/Cipher;", ConfigurationConstants.AttrKeys.mode, "", "Companion", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoDataCryptography implements PhotoCryptography {

    @Deprecated
    public static final String ENCRYPTION_TYPE = "AES";
    private final EncryptionKeyAPI encryptionKeyAPI;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhotoDataCryptography.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/dvic/business/photostore/PhotoDataCryptography$Companion;", "", "<init>", "()V", "ENCRYPTION_TYPE", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PhotoDataCryptography(EncryptionKeyAPI encryptionKeyAPI) {
        Intrinsics.checkNotNullParameter(encryptionKeyAPI, "encryptionKeyAPI");
        this.encryptionKeyAPI = encryptionKeyAPI;
    }

    @SuppressLint({"GetInstance"})
    private final Cipher getCipher(int mode) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(Base64.decode(this.encryptionKeyAPI.getKey(), 0), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(mode, secretKeySpec);
        Intrinsics.checkNotNull(cipher);
        return cipher;
    }

    @Override // com.amazon.rabbit.android.dvic.business.photostore.PhotoCryptography
    public byte[] decrypt(byte[] data) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrDoFinal = getCipher(2).doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    @Override // com.amazon.rabbit.android.dvic.business.photostore.PhotoCryptography
    public byte[] encrypt(byte[] data) throws BadPaddingException, IllegalBlockSizeException {
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] bArrDoFinal = getCipher(1).doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }
}
