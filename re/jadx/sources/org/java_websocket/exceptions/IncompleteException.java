package org.java_websocket.exceptions;

/* JADX INFO: loaded from: classes21.dex */
public final class IncompleteException extends Exception {
    private static final long serialVersionUID = 7330519489840500997L;
    public final int preferredSize;

    public IncompleteException(int i2) {
        this.preferredSize = i2;
    }
}
