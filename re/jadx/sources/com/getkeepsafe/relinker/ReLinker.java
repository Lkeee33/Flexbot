package com.getkeepsafe.relinker;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class ReLinker {

    public interface LoadListener {
    }

    public interface Logger {
    }

    private ReLinker() {
    }

    public static ReLinkerInstance force() {
        ReLinkerInstance reLinkerInstance = new ReLinkerInstance();
        reLinkerInstance.force = true;
        return reLinkerInstance;
    }

    public static void loadLibrary(Context context, String str) {
        loadLibrary(context, str, null, null);
    }

    public static void loadLibrary(Context context, String str, LoadListener loadListener) {
        loadLibrary(context, str, null, loadListener);
    }

    public static void loadLibrary(Context context, String str, String str2) {
        loadLibrary(context, str, str2, null);
    }

    public static void loadLibrary(Context context, String str, String str2, LoadListener loadListener) {
        new ReLinkerInstance().loadLibrary(context, str, str2);
    }

    public static ReLinkerInstance log(Logger logger) {
        return new ReLinkerInstance();
    }

    public static ReLinkerInstance recursively() {
        ReLinkerInstance reLinkerInstance = new ReLinkerInstance();
        reLinkerInstance.recursive = true;
        return reLinkerInstance;
    }
}
