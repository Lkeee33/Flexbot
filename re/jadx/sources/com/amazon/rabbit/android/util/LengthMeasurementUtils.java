package com.amazon.rabbit.android.util;

import com.amazon.Codigo.length;

/* JADX INFO: loaded from: classes12.dex */
public final class LengthMeasurementUtils {

    public static class ConversionRate {
        public static final double LENGTH_CM_TO_M = 0.01d;
        public static final double LENGTH_FT_TO_M = 0.3048d;
        public static final double LENGTH_IN_TO_M = 0.0254d;
        public static final double LENGTH_KM_TO_M = 1000.0d;
        public static final double LENGTH_MI_TO_M = 1609.34d;
    }

    private LengthMeasurementUtils() {
    }

    public static double getLengthInMeters(length lengthVar) {
        double value;
        double d2;
        if (lengthVar == null) {
            return 0.0d;
        }
        String unit = lengthVar.getUnit();
        unit.getClass();
        switch (unit) {
            case "CM":
                value = lengthVar.getValue();
                d2 = 0.01d;
                break;
            case "FT":
                value = lengthVar.getValue();
                d2 = 0.3048d;
                break;
            case "IN":
                value = lengthVar.getValue();
                d2 = 0.0254d;
                break;
            case "KM":
                value = lengthVar.getValue();
                d2 = 1000.0d;
                break;
            case "MI":
                value = lengthVar.getValue();
                d2 = 1609.34d;
                break;
            default:
                return lengthVar.getValue();
        }
        return value * d2;
    }
}
