package com.amazon.geo.routingv2.sensordata;

import android.location.Location;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GCSensorDataImplementations.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/amazon/geo/routingv2/sensordata/GCSensorDataConverter;", "Lcom/amazon/geo/routingv2/sensordata/SensorDataConverter;", "<init>", "()V", "makeSensorDerivedEvent", "Lcom/amazon/geo/routingv2/sensordata/SensorDerivedEvent;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "type", "", "subtype", "location", "Landroid/location/Location;", "makeSensorDataPackage", "Lcom/amazon/geo/routingv2/sensordata/SensorDataPackage;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GCSensorDataConverter implements SensorDataConverter {
    @Override // com.amazon.geo.routingv2.sensordata.SensorDataConverter
    public SensorDataPackage makeSensorDataPackage() {
        return new GCSensorDataPackage();
    }

    @Override // com.amazon.geo.routingv2.sensordata.SensorDataConverter
    public SensorDerivedEvent makeSensorDerivedEvent(long timestamp, String type, String subtype, Location location) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new GCSensorDerivedEvent(timestamp, type, subtype, location);
    }
}
