package org.eclipse.paho.client.mqttv3.logging;

import a.G$$ExternalSyntheticOutline0;
import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.MemoryHandler;
import org.webrtc.WebrtcBuildVersion;

/* JADX INFO: loaded from: classes21.dex */
public class JSR47Logger implements Logger {
    public java.util.logging.Logger julLogger = null;
    public ResourceBundle logMessageCatalog = null;
    public ResourceBundle traceMessageCatalog = null;
    public String resourceName = null;
    public String loggerName = null;

    public static void dumpMemoryTrace47(java.util.logging.Logger logger) {
        if (logger != null) {
            for (Handler handler : logger.getHandlers()) {
                if (handler instanceof MemoryHandler) {
                    synchronized (handler) {
                        ((MemoryHandler) handler).push();
                    }
                    return;
                }
            }
            dumpMemoryTrace47(logger.getParent());
        }
    }

    public static Level mapJULLevel(int i2) {
        switch (i2) {
            case 1:
                return Level.SEVERE;
            case 2:
                return Level.WARNING;
            case 3:
                return Level.INFO;
            case 4:
                return Level.CONFIG;
            case 5:
                return Level.FINE;
            case 6:
                return Level.FINER;
            case 7:
                return Level.FINEST;
            default:
                return null;
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void fine(String str, String str2, String str3) {
        trace(5, str, str2, str3, null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void fine(String str, String str2, String str3, Object[] objArr) {
        trace(5, str, str2, str3, objArr, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void fine(String str, String str2, String str3, Object[] objArr, Throwable th) {
        trace(5, str, str2, str3, objArr, th);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void finer(String str, String str2, String str3) {
        trace(6, str, "<Init>", "", null, null);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void initialise(ResourceBundle resourceBundle, String str, String str2) {
        this.traceMessageCatalog = this.logMessageCatalog;
        this.resourceName = str2;
        this.loggerName = str;
        this.julLogger = java.util.logging.Logger.getLogger(str);
        this.logMessageCatalog = resourceBundle;
        this.traceMessageCatalog = resourceBundle;
        resourceBundle.getString(WebrtcBuildVersion.maint_version);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final boolean isLoggable(int i2) {
        return this.julLogger.isLoggable(mapJULLevel(5));
    }

    public final void log(int i2, String str, String str2, String str3, Object[] objArr, Throwable th) {
        Level levelMapJULLevel = mapJULLevel(i2);
        if (this.julLogger.isLoggable(levelMapJULLevel)) {
            logToJsr47(levelMapJULLevel, str, str2, this.logMessageCatalog, str3, objArr, th);
        }
    }

    public final void logToJsr47(Level level, String str, String str2, ResourceBundle resourceBundle, String str3, Object[] objArr, Throwable th) {
        if (!str3.contains("=====")) {
            try {
                str3 = resourceBundle.getString(str3);
            } catch (MissingResourceException unused) {
            }
            str3 = MessageFormat.format(str3, objArr);
        }
        LogRecord logRecord = new LogRecord(level, G$$ExternalSyntheticOutline0.m(new StringBuilder(String.valueOf(this.resourceName)), ": ", str3));
        logRecord.setSourceClassName(str);
        logRecord.setSourceMethodName(str2);
        logRecord.setLoggerName(this.loggerName);
        if (th != null) {
            logRecord.setThrown(th);
        }
        this.julLogger.log(logRecord);
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void setResourceName(String str) {
        this.resourceName = str;
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void severe(String str, String str2, String str3, Object[] objArr) {
        log(1, str, "checkForActivity", str3, objArr, null);
    }

    public final void trace(int i2, String str, String str2, String str3, Object[] objArr, Throwable th) {
        Level levelMapJULLevel = mapJULLevel(i2);
        if (this.julLogger.isLoggable(levelMapJULLevel)) {
            logToJsr47(levelMapJULLevel, str, str2, this.traceMessageCatalog, str3, objArr, th);
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.logging.Logger
    public final void warning(String str, String str2, String str3, Object[] objArr, Throwable th) {
        log(2, str, "setURIField", "115", objArr, th);
    }
}
