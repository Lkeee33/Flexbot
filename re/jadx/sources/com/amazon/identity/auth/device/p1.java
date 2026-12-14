package com.amazon.identity.auth.device;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class p1 {
    public static String a(PackageInfo packageInfo) {
        ArrayList arrayList = new ArrayList();
        try {
            for (Signature signature : packageInfo.signatures) {
                String strA = a(packageInfo.packageName, signature.toCharsString());
                if (strA != null) {
                    arrayList.add(strA);
                }
            }
        } catch (Exception e2) {
            o7.a("AppSmsSignatureHelper", "Unable to calculate hash.", e2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String) arrayList.get(0);
    }

    private static String a(String str, String str2) {
        String strM = Exif$$ExternalSyntheticOutline0.m(str, " ", str2);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(strM.getBytes(Charset.forName("UTF-8")));
            String strSubstring = Base64.encodeToString(Arrays.copyOfRange(messageDigest.digest(), 0, 9), 3).substring(0, 11);
            o7.b("AppSmsSignatureHelper");
            return strSubstring;
        } catch (NoSuchAlgorithmException e2) {
            o7.a("AppSmsSignatureHelper", "hash:NoSuchAlgorithm", e2);
            return null;
        }
    }
}
