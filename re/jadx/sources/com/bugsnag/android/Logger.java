package com.bugsnag.android;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface Logger {

    /* JADX INFO: compiled from: Logger.kt */
    public static final class DefaultImpls {
        public static void d(Logger logger, String str) {
        }

        public static void d(Logger logger, String str, Throwable th) {
        }

        public static void e(Logger logger, String str) {
        }

        public static void e(Logger logger, String str, Throwable th) {
        }

        public static void i(Logger logger, String str) {
        }

        public static void i(Logger logger, String str, Throwable th) {
        }

        public static void w(Logger logger, String str) {
        }

        public static void w(Logger logger, String str, Throwable th) {
        }
    }

    void d(String str);

    void d(String str, Exception exc);

    void e(String str);

    void e(String str, Throwable th);

    void i(String str);

    void w(String str);

    void w(String str, Throwable th);
}
