package com.amazonaws.mobileconnectors.amazonmobileanalytics.internal.core.util;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Set;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public final class StringUtil {
    public static final String UTF_8 = "UTF-8";

    private StringUtil() {
    }

    public static String clipString(String str, int i2, boolean z2) {
        String strSubstring = str.substring(0, Math.min(i2, str.length()));
        return (!z2 || strSubstring.length() >= str.length()) ? strSubstring : strSubstring.concat("...");
    }

    public static String convertArrayToString(String[] strArr) {
        if (strArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (i2 > 0) {
                sb.append(",");
            }
            sb.append("'" + strArr[i2] + "'");
        }
        return sb.toString();
    }

    public static String convertSetToString(Set<String> set) {
        if (set == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : set) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            FtsTableInfo$$ExternalSyntheticOutline1.m(sb, "'", str, "'");
        }
        return sb.toString();
    }

    public static String convertStreamToString(InputStream inputStream, Charset charset) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, charset));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line.concat("\n"));
        }
    }

    public static String convertStreamToUTF8String(InputStream inputStream) throws IOException {
        return convertStreamToString(inputStream, Charset.forName("UTF-8"));
    }

    public static boolean isBlank(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static String trimOrPadString(String str, int i2, char c2) {
        if (i2 < 0) {
            i2 = 0;
        }
        if (str == null) {
            str = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() > i2 - 1) {
            stringBuffer.append(str.substring(str.length() - i2));
        } else {
            for (int i3 = 0; i3 < i2 - str.length(); i3++) {
                stringBuffer.append(c2);
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }
}
