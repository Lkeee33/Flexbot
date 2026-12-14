package com.airbnb.lottie.utils;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: loaded from: classes22.dex */
public class Logger {
    private static LottieLogger INSTANCE = new LogcatLogger();

    public static void debug(String str) {
        INSTANCE.getClass();
    }

    public static void debug(String str, Throwable th) {
        ((LogcatLogger) INSTANCE).getClass();
    }

    public static void error(String str, Throwable th) {
        ((LogcatLogger) INSTANCE).getClass();
    }

    public static void setInstance(LottieLogger lottieLogger) {
        INSTANCE = lottieLogger;
    }

    public static void warning(String str) {
        ((LogcatLogger) INSTANCE).warning(str, null);
    }

    public static void warning(String str, Throwable th) {
        ((LogcatLogger) INSTANCE).warning(str, th);
    }
}
