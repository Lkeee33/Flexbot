package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public class OversizedValueException extends IonException {
    public OversizedValueException() {
        super("Attempted to parse a scalar value that exceeded the reader's maximum buffer size.");
    }
}
