package org.maplibre.android.utils;

/* JADX INFO: loaded from: classes21.dex */
public class PlatformUtils {
    public static boolean isAndroid() {
        try {
            Class.forName("android.os.Build");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean isJUnit() {
        return true;
    }

    public static boolean isRobolectric() {
        try {
            Class.forName("org.robolectric.Robolectric");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public static boolean isTest() {
        return isJUnit() || isRobolectric() || !isAndroid();
    }
}
