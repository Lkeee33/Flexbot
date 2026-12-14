package com.citibox.common.domain.extensions;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, d2 = {"hash", "", "algorithm", "kotlin-common-domain"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class StringExtensionsKt {
    public static final String hash(String str, String algorithm) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        String strM = "";
        for (byte b2 : bArrDigest) {
            strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, DatePickerDefaults$$ExternalSyntheticOutline0.m("%02x", "format(...)", 1, new Object[]{Byte.valueOf(b2)}));
        }
        return strM;
    }

    public static /* synthetic */ String hash$default(String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str2 = "SHA-256";
        }
        return hash(str, str2);
    }
}
