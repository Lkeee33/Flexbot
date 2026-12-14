package com.amazon.rabbit.android.raus.internal.utils;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PlatformEncryptionProviderLegacy.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"encrypt", "", "Lcom/amazon/rabbit/android/raus/internal/utils/PlatformEncryptionProviderLegacy;", "plainText", "decrypt", "cipherText", "RabbitAssetsUpdateService-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PlatformEncryptionProviderLegacyKt {
    public static final String decrypt(PlatformEncryptionProviderLegacy platformEncryptionProviderLegacy, String cipherText) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(platformEncryptionProviderLegacy, "<this>");
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        InputStream inputStream = platformEncryptionProviderLegacy.inputStream(new ByteArrayInputStream(Base64.decode(cipherText, 0)));
        try {
            String str = new String(ByteStreamsKt.readBytes(inputStream), Charsets.UTF_8);
            CloseableKt.closeFinally(inputStream, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    public static final String encrypt(PlatformEncryptionProviderLegacy platformEncryptionProviderLegacy, String plainText) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(platformEncryptionProviderLegacy, "<this>");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream outputStream = platformEncryptionProviderLegacy.outputStream(byteArrayOutputStream);
        try {
            byte[] bytes = plainText.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStream, null);
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStream, th);
                throw th2;
            }
        }
    }
}
