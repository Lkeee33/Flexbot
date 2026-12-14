package com.amazon.geo.routingv2.sensordata;

import android.location.Location;
import com.amazon.geo.client.navigation.GPSLocation;
import com.amazon.location.utils.ConversionUtilsKt;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GCSensorDataImplementations.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/geo/routingv2/sensordata/GCSensorDerivedEvent;", "Lcom/amazon/geo/routingv2/sensordata/SensorDerivedEvent;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "type", "", "subtype", "location", "Landroid/location/Location;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Landroid/location/Location;)V", "getTimestamp", "()J", "getType", "()Ljava/lang/String;", "getSubtype", "getLocation", "()Landroid/location/Location;", "ecEvent", "Lcom/amazon/geo/client/navigation/SensorDerivedEvent;", "getEcEvent", "()Lcom/amazon/geo/client/navigation/SensorDerivedEvent;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GCSensorDerivedEvent implements SensorDerivedEvent {
    private final com.amazon.geo.client.navigation.SensorDerivedEvent ecEvent;

    public GCSensorDerivedEvent(long j2, String type, String str, Location location) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.ecEvent = new com.amazon.geo.client.navigation.SensorDerivedEvent(j2, type, str, location != null ? ConversionUtilsKt.toGPSLocation(location) : null);
    }

    public final com.amazon.geo.client.navigation.SensorDerivedEvent getEcEvent() {
        return this.ecEvent;
    }

    @Override // com.amazon.geo.routingv2.sensordata.SensorDerivedEvent
    public Location getLocation() {
        GPSLocation location = this.ecEvent.getLocation();
        if (location != null) {
            return ConversionUtilsKt.toLocation(location);
        }
        return null;
    }

    @Override // com.amazon.geo.routingv2.sensordata.SensorDerivedEvent
    public String getSubtype() {
        return this.ecEvent.getSubtype();
    }

    @Override // com.amazon.geo.routingv2.sensordata.SensorDerivedEvent
    public long getTimestamp() {
        return this.ecEvent.getTimestamp();
    }

    @Override // com.amazon.geo.routingv2.sensordata.SensorDerivedEvent
    public String getType() {
        String type = this.ecEvent.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }
}
