package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public interface IonSymbol extends IonText {
    @Override // com.amazon.ion.IonText, com.amazon.ion.IonValue
    IonSymbol clone() throws UnknownSymbolException;

    @Deprecated
    int getSymbolId() throws NullValueException;

    @Override // com.amazon.ion.IonText
    void setValue(String str);

    @Override // com.amazon.ion.IonText
    String stringValue() throws UnknownSymbolException;

    SymbolToken symbolValue();
}
