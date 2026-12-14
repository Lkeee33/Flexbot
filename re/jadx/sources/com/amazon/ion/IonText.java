package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public interface IonText extends IonValue {
    @Override // com.amazon.ion.IonValue
    IonText clone() throws UnknownSymbolException;

    void setValue(String str);

    String stringValue();
}
