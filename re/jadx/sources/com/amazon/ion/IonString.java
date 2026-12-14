package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public interface IonString extends IonText {
    @Override // com.amazon.ion.IonText, com.amazon.ion.IonValue
    IonString clone() throws UnknownSymbolException;

    @Override // com.amazon.ion.IonText
    void setValue(String str);

    @Override // com.amazon.ion.IonText
    String stringValue();
}
