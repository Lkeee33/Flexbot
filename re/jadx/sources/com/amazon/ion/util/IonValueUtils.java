package com.amazon.ion.util;

import com.amazon.ion.IonValue;

/* JADX INFO: loaded from: classes24.dex */
public class IonValueUtils {
    public static final boolean anyNull(IonValue ionValue) {
        return ionValue == null || ionValue.isNullValue();
    }
}
