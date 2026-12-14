package com.amazon.driversafety.enforcement;

import java.math.BigDecimal;
import kotlin.Metadata;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0004"}, d2 = {"roundToTwoPlaces", "", "flootToTwoPlaces", "convertMPHtoMPS", "RabbitEnforcementAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExtensionsKt {
    public static final double convertMPHtoMPS(double d2) {
        return d2 * 0.44704d;
    }

    public static final double flootToTwoPlaces(double d2) {
        return new BigDecimal(d2).setScale(2, 1).doubleValue();
    }

    public static final double roundToTwoPlaces(double d2) {
        return new BigDecimal(d2).setScale(2, 4).doubleValue();
    }
}
