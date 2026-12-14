package com.amazon.accesspointdxcore.model.common;

import com.amazon.accesspointdxcore.model.common.enums.LengthUnit;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: loaded from: classes22.dex */
public class Length {
    private LengthUnit unit;
    private double value;

    public Length(double d2, LengthUnit lengthUnit) {
        this.value = d2;
        this.unit = lengthUnit;
    }

    public LengthUnit getUnit() {
        return this.unit;
    }

    public double getValue() {
        return this.value;
    }

    public String toString() {
        return "Length(value=" + getValue() + ", unit=" + getUnit() + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
