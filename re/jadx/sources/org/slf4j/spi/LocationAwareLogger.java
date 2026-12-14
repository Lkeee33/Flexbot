package org.slf4j.spi;

import org.slf4j.Logger;

/* JADX INFO: loaded from: classes21.dex */
public interface LocationAwareLogger extends Logger {
    public static final int DEBUG_INT = 10;
    public static final int ERROR_INT = 40;
    public static final int INFO_INT = 20;
    public static final int TRACE_INT = 0;
    public static final int WARN_INT = 30;

    void log$1();
}
