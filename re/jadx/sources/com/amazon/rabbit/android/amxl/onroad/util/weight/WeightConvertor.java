package com.amazon.rabbit.android.amxl.onroad.util.weight;

import androidx.annotation.VisibleForTesting;
import androidx.room.AmbiguousColumnResolver$$ExternalSyntheticOutline0;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WeightConvertor.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J%\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0002\u0010\fR\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/util/weight/WeightConvertor;", "", "<init>", "()V", "getUnitToBase", "", "unitString", "", "convert", "weight", "currentUnit", "newUnit", "(DLjava/lang/String;Ljava/lang/String;)Ljava/lang/Double;", "MGtoKG", "GtoKG", "KGtoKG", "LBtoKG", "HLBtoKG", "OZtoKG", "TONStoKG", "STONEtoKG", "unitToBase", "", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WeightConvertor {
    private static final double GtoKG = 0.001d;
    private static final double HLBtoKG = 0.0045359237d;
    public static final WeightConvertor INSTANCE = new WeightConvertor();
    private static final double KGtoKG = 1.0d;
    private static final double LBtoKG = 0.45359237d;
    private static final double MGtoKG = 1.0E-6d;
    private static final double OZtoKG = 0.02834952d;
    private static final double STONEtoKG = 6.35029318d;
    private static final double TONStoKG = 1000.0d;
    private static final Map<String, Double> unitToBase;

    static {
        Double dValueOf = Double.valueOf(1.0E-6d);
        Pair pair = TuplesKt.to(WeightUnit.MILLIGRAMS, dValueOf);
        Double dValueOf2 = Double.valueOf(0.001d);
        Pair pair2 = TuplesKt.to(WeightUnit.GRAMS, dValueOf2);
        Double dValueOf3 = Double.valueOf(1.0d);
        Pair pair3 = TuplesKt.to(WeightUnit.KILOGRAMS, dValueOf3);
        Double dValueOf4 = Double.valueOf(LBtoKG);
        Pair pair4 = TuplesKt.to(WeightUnit.POUNDS, dValueOf4);
        Double dValueOf5 = Double.valueOf(HLBtoKG);
        Pair pair5 = TuplesKt.to(WeightUnit.HUNDRETH_POUNDS, dValueOf5);
        Double dValueOf6 = Double.valueOf(OZtoKG);
        Pair pair6 = TuplesKt.to(WeightUnit.OUNCES, dValueOf6);
        Double dValueOf7 = Double.valueOf(1000.0d);
        Pair pair7 = TuplesKt.to(WeightUnit.TONS, dValueOf7);
        Double dValueOf8 = Double.valueOf(STONEtoKG);
        unitToBase = MapsKt__MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(WeightUnit.STONES, dValueOf8), TuplesKt.to("milligram", dValueOf), TuplesKt.to("milligrams", dValueOf), TuplesKt.to("gram", dValueOf2), TuplesKt.to("grams", dValueOf2), TuplesKt.to("kilogram", dValueOf3), TuplesKt.to("kilograms", dValueOf3), TuplesKt.to("pound", dValueOf4), TuplesKt.to("pounds", dValueOf4), TuplesKt.to("hundredths_pound", dValueOf5), TuplesKt.to("hundredths_pounds", dValueOf5), TuplesKt.to("hundredths of pounds", dValueOf5), TuplesKt.to("hundredths_of_pounds", dValueOf5), TuplesKt.to("ounce", dValueOf6), TuplesKt.to("ounces", dValueOf6), TuplesKt.to("stone", dValueOf8), TuplesKt.to("stones", dValueOf8), TuplesKt.to("ton", dValueOf7), TuplesKt.to("tons", dValueOf7));
    }

    private WeightConvertor() {
    }

    public final Double convert(double weight, String currentUnit, String newUnit) throws NoSuchElementException {
        Intrinsics.checkNotNullParameter(currentUnit, "currentUnit");
        Intrinsics.checkNotNullParameter(newUnit, "newUnit");
        return Double.valueOf((weight * getUnitToBase(currentUnit)) / getUnitToBase(newUnit));
    }

    @VisibleForTesting
    public final double getUnitToBase(String unitString) throws NoSuchElementException {
        Intrinsics.checkNotNullParameter(unitString, "unitString");
        Map<String, Double> map = unitToBase;
        Locale locale = Locale.ENGLISH;
        return ((Number) MapsKt__MapsKt.getValue(map, AmbiguousColumnResolver$$ExternalSyntheticOutline0.m(locale, "ENGLISH", unitString, locale, "toLowerCase(...)"))).doubleValue();
    }
}
