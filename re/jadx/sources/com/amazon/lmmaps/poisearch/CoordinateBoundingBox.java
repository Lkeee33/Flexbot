package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeolocationDataTypes.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox;", "", "northEast", "Lcom/amazon/lmmaps/poisearch/Coordinate;", "southWest", "<init>", "(Lcom/amazon/lmmaps/poisearch/Coordinate;Lcom/amazon/lmmaps/poisearch/Coordinate;)V", "getNorthEast", "()Lcom/amazon/lmmaps/poisearch/Coordinate;", "getSouthWest", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CoordinateBoundingBox {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Coordinate northEast;
    private final Coordinate southWest;

    /* JADX INFO: compiled from: GeolocationDataTypes.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox$Companion;", "", "<init>", "()V", "containing", "Lcom/amazon/lmmaps/poisearch/CoordinateBoundingBox;", "corner1", "Lcom/amazon/lmmaps/poisearch/Coordinate;", "corner2", "bufferRatio", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CoordinateBoundingBox containing$default(Companion companion, Coordinate coordinate, Coordinate coordinate2, double d2, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                d2 = 1.0d;
            }
            return companion.containing(coordinate, coordinate2, d2);
        }

        public final CoordinateBoundingBox containing(Coordinate corner1, Coordinate corner2, double bufferRatio) {
            Intrinsics.checkNotNullParameter(corner1, "corner1");
            Intrinsics.checkNotNullParameter(corner2, "corner2");
            Double[] dArr = (Double[]) ArraysKt___ArraysKt.sortedArray(new Double[]{Double.valueOf(corner1.getLatitude()), Double.valueOf(corner2.getLatitude())});
            double dDoubleValue = dArr[1].doubleValue() - dArr[0].doubleValue();
            double d2 = (dDoubleValue * bufferRatio) - dDoubleValue;
            double d3 = 2;
            double d4 = d2 / d3;
            Double[] dArr2 = {Double.valueOf(Math.max(-90.0d, dArr[0].doubleValue() - d4)), Double.valueOf(Math.min(90.0d, dArr[1].doubleValue() + d4))};
            Double[] dArr3 = (Double[]) ArraysKt___ArraysKt.sortedArray(new Double[]{Double.valueOf(corner1.getLongitude()), Double.valueOf(corner2.getLongitude())});
            double dDoubleValue2 = dArr3[1].doubleValue() - dArr3[0].doubleValue();
            if (dDoubleValue2 > 180.0d) {
                dDoubleValue2 = ((double) 360) - dDoubleValue2;
                dArr3 = (Double[]) ArraysKt___ArraysKt.reversedArray(dArr3);
            }
            double d5 = ((bufferRatio * dDoubleValue2) - dDoubleValue2) / d3;
            Double[] dArr4 = {Double.valueOf(GeolocationDataTypesKt.getNormalizedLongitude(dArr3[0].doubleValue() - d5)), Double.valueOf(GeolocationDataTypesKt.getNormalizedLongitude(dArr3[1].doubleValue() + d5))};
            return new CoordinateBoundingBox(new Coordinate(dArr2[1].doubleValue(), dArr4[1].doubleValue()), new Coordinate(dArr2[0].doubleValue(), dArr4[0].doubleValue()));
        }
    }

    public CoordinateBoundingBox(Coordinate northEast, Coordinate southWest) {
        Intrinsics.checkNotNullParameter(northEast, "northEast");
        Intrinsics.checkNotNullParameter(southWest, "southWest");
        this.northEast = northEast;
        this.southWest = southWest;
    }

    public static /* synthetic */ CoordinateBoundingBox copy$default(CoordinateBoundingBox coordinateBoundingBox, Coordinate coordinate, Coordinate coordinate2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coordinate = coordinateBoundingBox.northEast;
        }
        if ((i2 & 2) != 0) {
            coordinate2 = coordinateBoundingBox.southWest;
        }
        return coordinateBoundingBox.copy(coordinate, coordinate2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinate getNorthEast() {
        return this.northEast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Coordinate getSouthWest() {
        return this.southWest;
    }

    public final CoordinateBoundingBox copy(Coordinate northEast, Coordinate southWest) {
        Intrinsics.checkNotNullParameter(northEast, "northEast");
        Intrinsics.checkNotNullParameter(southWest, "southWest");
        return new CoordinateBoundingBox(northEast, southWest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoordinateBoundingBox)) {
            return false;
        }
        CoordinateBoundingBox coordinateBoundingBox = (CoordinateBoundingBox) other;
        return Intrinsics.areEqual(this.northEast, coordinateBoundingBox.northEast) && Intrinsics.areEqual(this.southWest, coordinateBoundingBox.southWest);
    }

    public final Coordinate getNorthEast() {
        return this.northEast;
    }

    public final Coordinate getSouthWest() {
        return this.southWest;
    }

    public int hashCode() {
        return this.southWest.hashCode() + (this.northEast.hashCode() * 31);
    }

    public String toString() {
        return "CoordinateBoundingBox(northEast=" + this.northEast + ", southWest=" + this.southWest + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
