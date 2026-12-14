package org.bouncycastle.cms;

/* JADX INFO: loaded from: classes20.dex */
public class CMSRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Exception f9088e;

    public CMSRuntimeException(String str) {
        super(str);
    }

    public CMSRuntimeException(String str, Exception exc) {
        super(str);
        this.f9088e = exc;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f9088e;
    }

    public Exception getUnderlyingException() {
        return this.f9088e;
    }
}
