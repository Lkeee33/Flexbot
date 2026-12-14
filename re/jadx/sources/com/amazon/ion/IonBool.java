package com.amazon.ion;

/* JADX INFO: loaded from: classes24.dex */
public interface IonBool extends IonValue {
    boolean booleanValue() throws NullValueException;

    @Override // com.amazon.ion.IonValue
    IonBool clone() throws UnknownSymbolException;

    void setValue(Boolean bool);

    void setValue(boolean z2);
}
