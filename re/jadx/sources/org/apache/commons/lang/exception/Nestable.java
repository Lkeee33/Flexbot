package org.apache.commons.lang.exception;

import java.io.PrintWriter;

/* JADX INFO: loaded from: classes20.dex */
public interface Nestable {
    Throwable getCause();

    void printPartialStackTrace(PrintWriter printWriter);
}
