package org.apache.commons.lang;

import java.io.IOException;
import org.apache.commons.lang.exception.NestableDelegate;
import org.apache.commons.lang.exception.NestableRuntimeException;

/* JADX INFO: loaded from: classes20.dex */
public final class UnhandledException extends NestableRuntimeException {
    private static final long serialVersionUID = 1832101364842773720L;

    public UnhandledException(IOException iOException) {
        this.delegate = new NestableDelegate(this);
        this.cause = iOException;
    }
}
