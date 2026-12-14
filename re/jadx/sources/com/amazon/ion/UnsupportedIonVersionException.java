package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public class UnsupportedIonVersionException extends IonException {
    private static final long serialVersionUID = -1166749371823975664L;
    private final String _unsupportedIonVersionId;

    public UnsupportedIonVersionException(String str) {
        this._unsupportedIonVersionId = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Unsupported Ion version " + this._unsupportedIonVersionId;
    }

    public String getUnsuportedIonVersionId() {
        return this._unsupportedIonVersionId;
    }
}
