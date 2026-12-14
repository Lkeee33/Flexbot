package org.apache.commons.collections;

import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes20.dex */
public class FunctorException extends RuntimeException {
    private static final boolean JDK_SUPPORTS_NESTED;
    static /* synthetic */ Class class$java$lang$Throwable;
    public final Exception rootCause;

    static {
        boolean z2;
        try {
            Class clsClass$ = class$java$lang$Throwable;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.Throwable");
                class$java$lang$Throwable = clsClass$;
            }
            clsClass$.getDeclaredMethod("getCause", null);
            z2 = true;
        } catch (NoSuchMethodException unused) {
            z2 = false;
        }
        JDK_SUPPORTS_NESTED = z2;
    }

    public FunctorException() {
        this.rootCause = null;
    }

    public FunctorException(String str) {
        super(str);
        this.rootCause = null;
    }

    public FunctorException(String str, Exception exc) {
        super(str);
        this.rootCause = exc;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.rootCause;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            PrintWriter printWriter = new PrintWriter((OutputStream) printStream, false);
            printStackTrace(printWriter);
            printWriter.flush();
        }
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            try {
                super.printStackTrace(printWriter);
                if (this.rootCause != null && !JDK_SUPPORTS_NESTED) {
                    printWriter.print("Caused by: ");
                    this.rootCause.printStackTrace(printWriter);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
