package org.maplibre.android.log;

import android.util.Log;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public final class Logger {
    public static final int DEBUG = 3;
    private static final LoggerDefinition DEFAULT;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int NONE = 99;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static int logLevel;
    private static volatile LoggerDefinition logger;

    static {
        LoggerDefinition loggerDefinition = new LoggerDefinition() { // from class: org.maplibre.android.log.Logger.1
        };
        DEFAULT = loggerDefinition;
        logger = loggerDefinition;
    }

    public static void d(String str, String str2) {
        if (logLevel <= 3) {
            logger.getClass();
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (logLevel <= 3) {
            logger.getClass();
        }
    }

    public static void e(String str, String str2) {
        if (logLevel <= 6) {
            ((AnonymousClass1) logger).getClass();
            Log.e(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (logLevel <= 6) {
            ((AnonymousClass1) logger).getClass();
            Log.e(str, str2, th);
        }
    }

    public static void i(String str, String str2) {
        if (logLevel <= 4) {
            ((AnonymousClass1) logger).getClass();
            Log.i(str, str2);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        if (logLevel <= 4) {
            ((AnonymousClass1) logger).getClass();
            Log.i(str, str2, th);
        }
    }

    public static void log(int i2, String str, String str2) {
        if (i2 == 2) {
            v(str, str2);
            return;
        }
        if (i2 == 3) {
            d(str, str2);
            return;
        }
        if (i2 == 4) {
            i(str, str2);
        } else if (i2 == 5) {
            w(str, str2);
        } else {
            if (i2 != 6) {
                throw new UnsupportedOperationException();
            }
            e(str, str2);
        }
    }

    public static void setLoggerDefinition(LoggerDefinition loggerDefinition) {
        logger = loggerDefinition;
    }

    public static void setVerbosity(int i2) {
        logLevel = i2;
    }

    public static void v(String str, String str2) {
        if (logLevel <= 2) {
            logger.getClass();
        }
    }

    public static void v(String str, String str2, Throwable th) {
        if (logLevel <= 2) {
            logger.getClass();
        }
    }

    public static void w(String str, String str2) {
        if (logLevel <= 5) {
            ((AnonymousClass1) logger).getClass();
            Log.w(str, str2);
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (logLevel <= 5) {
            ((AnonymousClass1) logger).getClass();
            Log.w(str, str2, th);
        }
    }
}
