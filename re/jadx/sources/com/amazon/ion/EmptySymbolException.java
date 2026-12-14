package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
@Deprecated
public class EmptySymbolException extends IonException {
    private static final long serialVersionUID = -7801632953459636349L;

    public EmptySymbolException() {
        super("Symbols must contain at least one character.");
    }
}
