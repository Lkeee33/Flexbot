package org.java_websocket.exceptions;

/* JADX INFO: loaded from: classes21.dex */
public class IncompleteHandshakeException extends RuntimeException {
    private static final long serialVersionUID = 7906596804233893092L;
    public final int preferredSize;

    public IncompleteHandshakeException() {
        this.preferredSize = 0;
    }

    public IncompleteHandshakeException(int i2) {
        this.preferredSize = i2;
    }
}
