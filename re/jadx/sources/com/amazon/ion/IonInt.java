package com.amazon.ion;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes24.dex */
public interface IonInt extends IonNumber {
    @Override // com.amazon.ion.IonNumber
    BigDecimal bigDecimalValue();

    BigInteger bigIntegerValue();

    @Override // com.amazon.ion.IonValue
    IonInt clone() throws UnknownSymbolException;

    IntegerSize getIntegerSize();

    int intValue() throws NullValueException;

    long longValue() throws NullValueException;

    void setValue(int i2);

    void setValue(long j2);

    void setValue(Number number);
}
