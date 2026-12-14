package com.amazonaws.util;

import androidx.fragment.app.BackStackRecord$$ExternalSyntheticOutline0;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;

/* JADX INFO: loaded from: classes18.dex */
public class VersionInfoUtils {
    private static final int DEFAULT_STRING_LENGTH = 128;
    private static final Log log = LogFactory.getLog((Class<?>) VersionInfoUtils.class);
    private static volatile String platform = "android";
    private static volatile String userAgent = null;
    private static volatile String version = "2.81.1";

    public static String getPlatform() {
        return platform;
    }

    public static String getUserAgent() {
        if (userAgent == null) {
            synchronized (VersionInfoUtils.class) {
                try {
                    if (userAgent == null) {
                        initializeUserAgent();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return userAgent;
    }

    public static String getVersion() {
        return version;
    }

    private static void initializeUserAgent() {
        userAgent = userAgent();
    }

    private static String replaceSpaces(String str) {
        return str != null ? str.replace(' ', '_') : str;
    }

    public static String userAgent() {
        StringBuilder sbM = BackStackRecord$$ExternalSyntheticOutline0.m(128, "aws-sdk-");
        sbM.append(StringUtils.lowerCase(getPlatform()));
        sbM.append("/");
        sbM.append(getVersion());
        sbM.append(" ");
        sbM.append(replaceSpaces(System.getProperty("os.name")));
        sbM.append("/");
        sbM.append(replaceSpaces(System.getProperty("os.version")));
        sbM.append(" ");
        sbM.append(replaceSpaces(System.getProperty("java.vm.name")));
        sbM.append("/");
        sbM.append(replaceSpaces(System.getProperty("java.vm.version")));
        sbM.append("/");
        sbM.append(replaceSpaces(System.getProperty("java.version")));
        String property = System.getProperty("user.language");
        String property2 = System.getProperty("user.region");
        if (property != null && property2 != null) {
            sbM.append(" ");
            sbM.append(replaceSpaces(property));
            sbM.append("_");
            sbM.append(replaceSpaces(property2));
        }
        return sbM.toString();
    }
}
