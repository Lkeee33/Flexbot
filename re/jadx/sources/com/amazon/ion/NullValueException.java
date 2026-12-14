package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public class NullValueException extends IonException {
    private static final long serialVersionUID = 1;

    public NullValueException() {
    }

    public NullValueException(String str) {
        super(str);
    }

    public NullValueException(String str, Throwable th) {
        super(str, th);
    }

    public NullValueException(Throwable th) {
        super(th);
    }
}
