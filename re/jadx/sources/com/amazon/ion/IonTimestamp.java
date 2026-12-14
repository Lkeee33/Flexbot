package com.amazon.ion;

import java.math.BigDecimal;
import java.util.Date;

/* JADX INFO: loaded from: classes24.dex */
public interface IonTimestamp extends IonValue {
    @Override // com.amazon.ion.IonValue
    IonTimestamp clone() throws UnknownSymbolException;

    Date dateValue();

    BigDecimal getDecimalMillis();

    Integer getLocalOffset() throws NullValueException;

    long getMillis() throws NullValueException;

    void makeNull();

    void setCurrentTime();

    void setCurrentTimeUtc();

    void setDecimalMillis(BigDecimal bigDecimal);

    void setLocalOffset(int i2) throws NullValueException;

    void setLocalOffset(Integer num) throws NullValueException;

    void setMillis(long j2);

    void setMillisUtc(long j2);

    void setTime(Date date);

    void setValue(long j2, Integer num);

    void setValue(Timestamp timestamp);

    void setValue(BigDecimal bigDecimal, Integer num);

    Timestamp timestampValue();
}
