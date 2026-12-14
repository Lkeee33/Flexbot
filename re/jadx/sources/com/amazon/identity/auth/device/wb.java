package com.amazon.identity.auth.device;

import android.content.pm.Signature;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class wb {
    public static String a(Signature signature) throws GeneralSecurityException {
        if (signature == null) {
            return null;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
        if (bArrDigest == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArrDigest) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                stringBuffer.append(WebrtcBuildVersion.maint_version);
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}
