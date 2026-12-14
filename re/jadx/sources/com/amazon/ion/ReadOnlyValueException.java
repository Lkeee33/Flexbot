package com.amazon.ion;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda3;

/* JADX INFO: loaded from: classes24.dex */
public class ReadOnlyValueException extends IonException {
    private static final long serialVersionUID = 1;

    public ReadOnlyValueException() {
        super("Read-only IonValue cannot be modified");
    }

    public ReadOnlyValueException(Class cls) {
        super(DefaultGainProvider$$ExternalSyntheticLambda3.m(cls, "Cannot modify read-only instance of "));
    }
}
