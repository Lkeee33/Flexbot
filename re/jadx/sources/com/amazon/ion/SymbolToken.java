package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public interface SymbolToken {
    public static final SymbolToken[] EMPTY_ARRAY = new SymbolToken[0];

    String assumeText();

    int getSid();

    String getText();
}
