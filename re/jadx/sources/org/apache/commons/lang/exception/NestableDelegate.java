package org.apache.commons.lang.exception;

import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes20.dex */
public final class NestableDelegate implements Serializable {
    private static final transient String MUST_BE_THROWABLE = "The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable";
    static /* synthetic */ Class class$org$apache$commons$lang$exception$Nestable = null;
    public static boolean matchSubclasses = true;
    private static final long serialVersionUID = 1;
    public static boolean topDown = true;
    public static boolean trimStackFrames = true;
    public final NestableRuntimeException nestable;

    public NestableDelegate(NestableRuntimeException nestableRuntimeException) {
        this.nestable = nestableRuntimeException;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError(e2.getMessage());
        }
    }

    public final void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            PrintWriter printWriter = new PrintWriter((OutputStream) printStream, false);
            printStackTrace(printWriter);
            printWriter.flush();
        }
    }

    public final void printStackTrace(PrintWriter printWriter) {
        NestableRuntimeException nestableRuntimeException = this.nestable;
        if (ExceptionUtils.isThrowableNested()) {
            if (nestableRuntimeException != null) {
                nestableRuntimeException.printPartialStackTrace(printWriter);
                return;
            } else {
                nestableRuntimeException.printStackTrace(printWriter);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Throwable cause = nestableRuntimeException; cause != null; cause = ExceptionUtils.getCause(cause)) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter, true);
            if (cause instanceof Nestable) {
                ((Nestable) cause).printPartialStackTrace(printWriter2);
            } else {
                cause.printStackTrace(printWriter2);
            }
            arrayList.add(ExceptionUtils.getStackFrames(stringWriter.getBuffer().toString()));
        }
        String str = "Caused by: ";
        if (!topDown) {
            str = "Rethrown as: ";
            Collections.reverse(arrayList);
        }
        if (trimStackFrames) {
            for (int size = arrayList.size() - 1; size > 0; size--) {
                String[] strArr = (String[]) arrayList.get(size);
                String[] strArr2 = (String[]) arrayList.get(size - 1);
                ArrayList arrayList2 = new ArrayList(Arrays.asList(strArr));
                ExceptionUtils.removeCommonFrames(arrayList2, new ArrayList(Arrays.asList(strArr2)));
                int length = strArr.length - arrayList2.size();
                if (length > 0) {
                    StringBuffer stringBuffer = new StringBuffer("\t... ");
                    stringBuffer.append(length);
                    stringBuffer.append(" more");
                    arrayList2.add(stringBuffer.toString());
                    arrayList.set(size, arrayList2.toArray(new String[arrayList2.size()]));
                }
            }
        }
        synchronized (printWriter) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    for (String str2 : (String[]) it.next()) {
                        printWriter.println(str2);
                    }
                    if (it.hasNext()) {
                        printWriter.print(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
