package com.amazon.driversafety.telematics.math;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: AngleDistanceConverter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J2\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/amazon/driversafety/telematics/math/AngleDistanceConverter;", "", "<init>", "()V", "earthRadiusAtEquator", "", "f", "earthRadiusAtPoles", "convertAngleToDistance", "Lkotlin/Pair;", "latitude", "longitude", "referenceLatitude", "referenceLongitude", "convertDistanceToAngle", "initialLatitude", "initialLongitude", "distanceX", "distanceY", "DriverSafetyTelemetryAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AngleDistanceConverter {
    public static final AngleDistanceConverter INSTANCE = new AngleDistanceConverter();
    private static final double earthRadiusAtEquator = 6378137.0d;
    private static final double f = 0.0033528106647474805d;
    private static final double earthRadiusAtPoles = 6356752.314245179d;

    private AngleDistanceConverter() {
    }

    public final Pair<Double, Double> convertAngleToDistance(double latitude, double longitude, double referenceLatitude, double referenceLongitude) {
        double radians = Math.toRadians(90.0d + referenceLatitude);
        double d2 = earthRadiusAtEquator;
        double d3 = earthRadiusAtPoles;
        double dSqrt = (d2 * d3) / Math.sqrt(TwilightCalculator$$ExternalSyntheticOutline0.m(radians, Math.sin(radians) * (d2 * d2), (Math.cos(radians) * (d3 * d3)) * Math.cos(radians)));
        return new Pair<>(Double.valueOf(Math.toRadians(longitude - referenceLongitude) * Math.sin(radians) * dSqrt), Double.valueOf(Math.toRadians(latitude - referenceLatitude) * dSqrt));
    }

    public final Pair<Double, Double> convertDistanceToAngle(double initialLatitude, double initialLongitude, double distanceX, double distanceY) {
        double radians = Math.toRadians(initialLatitude + 90.0d);
        double d2 = earthRadiusAtEquator;
        double d3 = earthRadiusAtPoles;
        double dSqrt = (d2 * d3) / Math.sqrt(TwilightCalculator$$ExternalSyntheticOutline0.m(radians, Math.sin(radians) * (d2 * d2), (Math.cos(radians) * (d3 * d3)) * Math.cos(radians)));
        double dSin = Math.sin(radians) * dSqrt;
        double d4 = (distanceY / dSqrt) + radians;
        double radians2 = Math.toRadians(initialLongitude);
        if (!VectorOperationsKt.approximatelyEquals(dSin, 0.0d)) {
            radians2 += distanceX / dSin;
        }
        return new Pair<>(Double.valueOf(Math.toDegrees(d4) - 90.0d), Double.valueOf(Math.toDegrees(radians2)));
    }
}
