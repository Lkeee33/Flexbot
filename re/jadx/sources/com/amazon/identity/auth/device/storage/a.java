package com.amazon.identity.auth.device.storage;

import android.util.Base64;
import com.amazon.identity.auth.device.framework.crypto.AESCipher;
import com.amazon.identity.auth.device.o7;
import java.io.UnsupportedEncodingException;
import javax.crypto.BadPaddingException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class a {
    private AESCipher a() {
        byte[] bArrB = b();
        if (bArrB != null) {
            return new AESCipher(bArrB);
        }
        o7.a("AbstractTokenEncryptor", "Aborting encrypt/decrypt because a valid cipher could not be created.");
        return null;
    }

    @Deprecated
    public final String a(String str) throws BadPaddingException {
        byte[] bArrB;
        AESCipher aESCipherA = a();
        if (aESCipherA != null && str != null && (bArrB = aESCipherA.b(Base64.decode(str, 0))) != null) {
            try {
                return new String(bArrB, "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                o7.a("AbstractTokenEncryptor", "Cannot encode the given bytes as aUTF-8 string on this platform.");
            }
        }
        return null;
    }

    @Deprecated
    public final String b(String str) {
        byte[] bytes;
        byte[] bArrE;
        if (str == null) {
            bytes = null;
        } else {
            try {
                bytes = str.getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
                o7.a("AbstractTokenEncryptor", "Cannot encode a string as UTF-8 on this platform.");
                bytes = null;
            }
        }
        AESCipher aESCipherA = a();
        if (bytes == null || aESCipherA == null || (bArrE = aESCipherA.e(bytes)) == null) {
            return null;
        }
        return Base64.encodeToString(bArrE, 0);
    }

    public abstract byte[] b();
}
