package com.amazon.rabbit.android.data.location;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Distance.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/data/location/Distance;", "", "unit", "Lcom/amazon/rabbit/android/data/location/DistanceUnit;", "value", "", "<init>", "(Lcom/amazon/rabbit/android/data/location/DistanceUnit;D)V", "toMeters", "convert", "newUnit", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Distance {
    public static final int $stable = 0;
    public final DistanceUnit unit;
    public final double value;

    public Distance(DistanceUnit unit, double d2) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.unit = unit;
        this.value = d2;
    }

    public final Distance convert(DistanceUnit newUnit) {
        Intrinsics.checkNotNullParameter(newUnit, "newUnit");
        return new Distance(newUnit, toMeters() / newUnit.meters);
    }

    public final double toMeters() {
        return this.unit.meters * this.value;
    }
}
