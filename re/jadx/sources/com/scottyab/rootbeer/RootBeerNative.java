package com.scottyab.rootbeer;

import com.scottyab.rootbeer.util.QLog;

/* JADX INFO: loaded from: classes19.dex */
public class RootBeerNative {
    private static boolean libraryLoaded = false;

    static {
        try {
            System.loadLibrary("toolChecker");
            libraryLoaded = true;
        } catch (UnsatisfiedLinkError e2) {
            QLog.e(e2);
        }
    }

    public static boolean wasNativeLibraryLoaded() {
        return libraryLoaded;
    }

    public native int checkForRoot(Object[] objArr);

    public native int setLogDebugMessages(boolean z2);
}
