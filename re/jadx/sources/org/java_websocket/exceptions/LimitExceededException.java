package org.java_websocket.exceptions;

/* JADX INFO: loaded from: classes21.dex */
public class LimitExceededException extends InvalidDataException {
    private static final long serialVersionUID = 6908339749836826785L;
    public final int limit;

    public LimitExceededException() {
        this(Integer.MAX_VALUE);
    }

    public LimitExceededException(int i2) {
        super(1009);
        this.limit = i2;
    }

    public LimitExceededException(String str) {
        this(str, Integer.MAX_VALUE);
    }

    public LimitExceededException(String str, int i2) {
        super(1009, str);
        this.limit = i2;
    }
}
