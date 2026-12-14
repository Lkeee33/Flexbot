package com.amazon.geo.routingv2.eventinterface;

import android.location.Location;
import com.amazon.geo.routingv2.sensordata.SensorDataPackage;
import com.amazon.geo.routingv2.sensordata.SensorDerivedEvent;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationEventReceiver.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/eventinterface/NavigationEventReceiver;", "", "userParkedVehicle", "", "atLocation", "Landroid/location/Location;", "receivedSensorData", "data", "Lcom/amazon/geo/routingv2/sensordata/SensorDataPackage;", "receivedSensorDerivedEvent", "event", "Lcom/amazon/geo/routingv2/sensordata/SensorDerivedEvent;", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavigationEventReceiver {
    void receivedSensorData(SensorDataPackage data);

    void receivedSensorDerivedEvent(SensorDerivedEvent event);

    @Deprecated
    void userParkedVehicle(Location atLocation);
}
