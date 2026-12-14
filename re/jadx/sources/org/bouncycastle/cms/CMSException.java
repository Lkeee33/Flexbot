package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes20.dex */
public class CMSException extends Exception {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f9087e;

    public CMSException(String str) {
        super(str);
    }

    public CMSException(String str, Exception exc) {
        super(str);
        this.f9087e = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f9087e;
    }

    public Exception getUnderlyingException() {
        return this.f9087e;
    }
}
