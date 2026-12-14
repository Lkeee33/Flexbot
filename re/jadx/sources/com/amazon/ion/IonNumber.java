package com.amazon.ion;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes24.dex */
public interface IonNumber extends IonValue {
    BigDecimal bigDecimalValue();

    boolean isNumericValue();
}
