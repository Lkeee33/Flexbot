package com.amazon.ion;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes24.dex */
public interface IonFloat extends IonNumber {
    @Override // com.amazon.ion.IonNumber
    BigDecimal bigDecimalValue() throws NullValueException;

    @Override // com.amazon.ion.IonValue
    IonFloat clone() throws UnknownSymbolException;

    double doubleValue() throws NullValueException;

    float floatValue() throws NullValueException;

    @Override // com.amazon.ion.IonNumber
    boolean isNumericValue();

    void setValue(double d2);

    void setValue(float f2);

    void setValue(BigDecimal bigDecimal);
}
