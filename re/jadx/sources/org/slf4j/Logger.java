package org.slf4j;

import org.slf4j.event.DefaultLoggingEvent;
import org.slf4j.event.Level;
import org.slf4j.spi.DefaultLoggingEventBuilder;
import org.slf4j.spi.LoggingEventBuilder;
import org.slf4j.spi.NOPLoggingEventBuilder;

/* JADX INFO: loaded from: classes21.dex */
public interface Logger {
    public static final String ROOT_LOGGER_NAME = "ROOT";

    default LoggingEventBuilder atLevel(Level level) {
        return isEnabledForLevel(level) ? makeLoggingEventBuilder(level) : NOPLoggingEventBuilder.singleton();
    }

    void debug(Object obj);

    void debug(String str);

    void debug(String str, Throwable th);

    void debug(String str, Object... objArr);

    void error(Object obj);

    void error(Object obj, Object obj2);

    void error(String str);

    void error(String str, Throwable th);

    void error(String str, Object... objArr);

    String getName();

    void info(String str);

    void info(String str, Throwable th);

    void info(String str, Object... objArr);

    boolean isDebugEnabled();

    default boolean isEnabledForLevel(Level level) {
        int i2 = level.toInt();
        if (i2 == 0) {
            return isTraceEnabled();
        }
        if (i2 == 10) {
            return isDebugEnabled();
        }
        if (i2 == 20) {
            return isInfoEnabled();
        }
        if (i2 == 30) {
            return isWarnEnabled();
        }
        if (i2 == 40) {
            return isErrorEnabled();
        }
        throw new IllegalArgumentException("Level [" + level + "] not recognized.");
    }

    boolean isErrorEnabled();

    boolean isInfoEnabled();

    boolean isTraceEnabled();

    boolean isWarnEnabled();

    default LoggingEventBuilder makeLoggingEventBuilder(Level level) {
        DefaultLoggingEventBuilder defaultLoggingEventBuilder = new DefaultLoggingEventBuilder();
        defaultLoggingEventBuilder.logger = this;
        DefaultLoggingEvent defaultLoggingEvent = new DefaultLoggingEvent();
        defaultLoggingEvent.logger = this;
        defaultLoggingEvent.level = level;
        defaultLoggingEventBuilder.loggingEvent = defaultLoggingEvent;
        return defaultLoggingEventBuilder;
    }

    void trace(Object obj, Object obj2, String str);

    void trace(Object obj, String str);

    void trace(String str);

    void trace(String str, Throwable th);

    void trace(String str, Object... objArr);

    void warn(String str);

    void warn(String str, Throwable th);

    void warn(String str, Object... objArr);
}
