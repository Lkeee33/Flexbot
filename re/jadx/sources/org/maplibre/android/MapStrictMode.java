package org.maplibre.android;

/* JADX INFO: loaded from: classes21.dex */
public class MapStrictMode {
    private static volatile boolean strictModeEnabled;

    public static synchronized void setStrictModeEnabled(boolean z2) {
        strictModeEnabled = z2;
    }

    public static void strictModeViolation(String str) {
        if (strictModeEnabled) {
            throw new MapStrictModeException(str);
        }
    }

    public static void strictModeViolation(String str, Throwable th) {
        if (strictModeEnabled) {
            throw new MapStrictModeException(String.format("%s - %s", str, th));
        }
    }

    public static void strictModeViolation(Throwable th) {
        if (strictModeEnabled) {
            throw new MapStrictModeException(String.format("%s", th));
        }
    }
}
