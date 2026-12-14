package com.amazon.rabbitkirchhoff.adapters;

import android.location.Location;
import com.amazon.kirchhoff.core.LocationCoordinate;
import com.amazon.kirchhoff.core.SensorDataLocation;
import com.amazon.kirchhoff.core.SensorDataType;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataAdapters.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"fromAndroidLocation", "Lcom/amazon/kirchhoff/core/SensorDataLocation;", "Lcom/amazon/kirchhoff/core/SensorDataLocation$Companion;", "location", "Landroid/location/Location;", "fromLocation", "Lcom/amazon/kirchhoff/core/LocationCoordinate;", "Lcom/amazon/kirchhoff/core/LocationCoordinate$Companion;", "coord", "LastMileOnboardSensorML-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DataAdaptersKt {
    public static final SensorDataLocation fromAndroidLocation(SensorDataLocation.Companion companion, Location location) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(location, "location");
        SensorDataType sensorDataType = SensorDataType.Position;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return new SensorDataLocation(sensorDataType, timeUnit.toMicros(location.getTime()), timeUnit.toMicros(new Date().getTime()), fromLocation(LocationCoordinate.INSTANCE, location), (float) location.getAltitude(), location.getAccuracy(), location.getVerticalAccuracyMeters(), location.getBearing(), location.getSpeed());
    }

    public static final LocationCoordinate fromLocation(LocationCoordinate.Companion companion, Location coord) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(coord, "coord");
        return new LocationCoordinate(coord.getLatitude(), coord.getLongitude());
    }
}
