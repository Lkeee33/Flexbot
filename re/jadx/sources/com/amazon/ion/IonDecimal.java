package com.amazon.ion;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes24.dex */
public interface IonDecimal extends IonNumber {
    @Override // com.amazon.ion.IonNumber
    BigDecimal bigDecimalValue();

    @Override // com.amazon.ion.IonValue
    IonDecimal clone() throws UnknownSymbolException;

    Decimal decimalValue();

    double doubleValue() throws NullValueException;

    float floatValue() throws NullValueException;

    void setValue(double d2);

    void setValue(float f2);

    void setValue(long j2);

    void setValue(BigDecimal bigDecimal);
}
