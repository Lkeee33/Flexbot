package com.amazon.switchyard.mads.sdk.downloader;

import com.amazon.switchyard.logging.javax.inject.Inject;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes18.dex */
class HashHelper {
    static final String HASH_ALGORITHM = "SHA-256";
    private static final String HEX_64_CHAR_STRING_FORMAT = "%064x";

    @Inject
    public HashHelper() {
    }

    private String extractSHA256(byte[] bArr) {
        return String.format(HEX_64_CHAR_STRING_FORMAT, new BigInteger(1, bArr));
    }

    public String getSha256Hash(File file) throws NoSuchAlgorithmException, IOException {
        DigestInputStream digestInputStream = new DigestInputStream(new FileInputStream(file), MessageDigest.getInstance("SHA-256"));
        try {
            while (digestInputStream.read(new byte[1024], 0, 1024) != -1) {
            }
            String strExtractSHA256 = extractSHA256(digestInputStream.getMessageDigest().digest());
            digestInputStream.close();
            return strExtractSHA256;
        } catch (Throwable th) {
            try {
                digestInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
