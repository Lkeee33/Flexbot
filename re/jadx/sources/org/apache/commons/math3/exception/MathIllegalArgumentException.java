package org.apache.commons.math3.exception;

import java.util.Locale;
import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.Localizable;

/* JADX INFO: loaded from: classes20.dex */
public class MathIllegalArgumentException extends IllegalArgumentException {
    private static final long serialVersionUID = -6024911025449780478L;
    public final ExceptionContext context;

    public MathIllegalArgumentException(Localizable localizable, Object... objArr) {
        ExceptionContext exceptionContext = new ExceptionContext();
        this.context = exceptionContext;
        exceptionContext.addMessage(localizable, objArr);
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        ExceptionContext exceptionContext = this.context;
        exceptionContext.getClass();
        return exceptionContext.getMessage(Locale.getDefault());
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ExceptionContext exceptionContext = this.context;
        exceptionContext.getClass();
        return exceptionContext.getMessage(Locale.US);
    }
}
