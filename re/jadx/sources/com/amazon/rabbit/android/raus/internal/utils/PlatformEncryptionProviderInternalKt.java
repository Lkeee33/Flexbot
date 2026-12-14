package com.amazon.rabbit.android.raus.internal.utils;

import android.content.SharedPreferences;
import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: PlatformEncryptionProviderInternal.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n\u001a\"\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¨\u0006\r"}, d2 = {"getByteArray", "", "Landroid/content/SharedPreferences;", "key", "", "putByteArray", "Landroid/content/SharedPreferences$Editor;", "value", "getEncryptedString", "secret", "Ljavax/crypto/SecretKey;", "putEncryptedString", "plainText", "RabbitAssetsUpdateService-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PlatformEncryptionProviderInternalKt {
    public static final byte[] getByteArray(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = sharedPreferences.getString(key, null);
        if (string != null) {
            return Base64.decode(string, 0);
        }
        return null;
    }

    public static final String getEncryptedString(SharedPreferences sharedPreferences, String key, SecretKey secret) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(secret, "secret");
        byte[] byteArray = getByteArray(sharedPreferences, "c-" + key);
        byte[] byteArray2 = getByteArray(sharedPreferences, "i-" + key);
        if (byteArray2 == null || byteArray == null) {
            return null;
        }
        return new String(PlatformEncryptionProviderInternal.INSTANCE.decrypt(byteArray, byteArray2, secret), Charsets.UTF_8);
    }

    public static final SharedPreferences.Editor putByteArray(SharedPreferences.Editor editor, String key, byte[] bArr) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        editor.putString(key, bArr != null ? Base64.encodeToString(bArr, 0) : null);
        return editor;
    }

    public static final SharedPreferences.Editor putEncryptedString(SharedPreferences.Editor editor, String key, SecretKey secret, String plainText) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        PlatformEncryptionProviderInternal.Companion companion = PlatformEncryptionProviderInternal.INSTANCE;
        byte[] bytes = plainText.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Pair<byte[], byte[]> pairEncrypt = companion.encrypt(bytes, secret);
        byte[] bArr = pairEncrypt.first;
        byte[] bArr2 = pairEncrypt.second;
        putByteArray(editor, "c-" + key, bArr);
        putByteArray(editor, "i-" + key, bArr2);
        return editor;
    }
}
