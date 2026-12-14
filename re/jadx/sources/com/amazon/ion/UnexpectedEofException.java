package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public class UnexpectedEofException extends IonException {
    private static final long serialVersionUID = 1;

    public UnexpectedEofException() {
    }

    public UnexpectedEofException(String str) {
        super(str);
    }

    public UnexpectedEofException(String str, Throwable th) {
        super(str, th);
    }

    public UnexpectedEofException(Throwable th) {
        super(th);
    }
}
