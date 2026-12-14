package com.amazon.location.interfaces.simulator;

import android.location.Location;
import com.amazon.location.interfaces.mock.MockStatusListener;
import com.amazon.location.interfaces.provider.LocationProvider;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationSimulator.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u0003H&J\u0016\u0010\u0013\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001eH'J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001eH'R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0004\"\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/amazon/location/interfaces/simulator/LocationSimulator;", "Lcom/amazon/location/interfaces/provider/LocationProvider;", "isSimulating", "", "()Z", "lastLocation", "Landroid/location/Location;", "getLastLocation", "()Landroid/location/Location;", "speed", "", "getSpeed", "()F", "setSpeed", "(F)V", "addBearingNoise", "getAddBearingNoise", "setAddBearingNoise", "(Z)V", "startSimulating", "", "location", "repeat", "locations", "", "stopSimulating", "attachOnSimulatingStateChangeListener", "listener", "Lcom/amazon/location/interfaces/simulator/SimulatedStatusListener;", "removeOnSimulatingStateChangeListener", "Lcom/amazon/location/interfaces/mock/MockStatusListener;", "LocationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationSimulator extends LocationProvider {
    static /* synthetic */ void startSimulating$default(LocationSimulator locationSimulator, Location location, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startSimulating");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        locationSimulator.startSimulating(location, z2);
    }

    @Deprecated
    boolean attachOnSimulatingStateChangeListener(MockStatusListener listener);

    boolean attachOnSimulatingStateChangeListener(SimulatedStatusListener listener);

    boolean getAddBearingNoise();

    Location getLastLocation();

    float getSpeed();

    boolean isSimulating();

    @Deprecated
    boolean removeOnSimulatingStateChangeListener(MockStatusListener listener);

    boolean removeOnSimulatingStateChangeListener(SimulatedStatusListener listener);

    void setAddBearingNoise(boolean z2);

    void setSpeed(float f2);

    void startSimulating(Location location, boolean repeat);

    boolean startSimulating(List<? extends Location> locations);

    boolean stopSimulating();
}
