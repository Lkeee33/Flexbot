package com.amazon.nav.onroadevents;

import com.amazon.nav.onroadevents.listeners.OnRoadSafetyCuesListener;
import com.amazon.nav.onroadevents.listeners.OnRoadSpeedLimitListener;
import com.amazon.nav.transporter.TransporterVehicle;
import kotlin.Metadata;

/* JADX INFO: compiled from: OnRoadEventsManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0018H&J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0018H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadEventsManager;", "", "currentVehicle", "Lcom/amazon/nav/transporter/TransporterVehicle;", "getCurrentVehicle", "()Lcom/amazon/nav/transporter/TransporterVehicle;", "setCurrentVehicle", "(Lcom/amazon/nav/transporter/TransporterVehicle;)V", "safetyStatus", "Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "getSafetyStatus", "()Lcom/amazon/nav/onroadevents/OnRoadSafetyStatus;", "speedLimitStatus", "Lcom/amazon/nav/onroadevents/OnRoadSpeedLimitStatus;", "getSpeedLimitStatus", "()Lcom/amazon/nav/onroadevents/OnRoadSpeedLimitStatus;", "isActive", "", "()Z", "addSafetyCuesListener", "listener", "Lcom/amazon/nav/onroadevents/listeners/OnRoadSafetyCuesListener;", "removeSafetyCuesListener", "addSpeedLimitListener", "Lcom/amazon/nav/onroadevents/listeners/OnRoadSpeedLimitListener;", "removeSpeedLimitListener", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OnRoadEventsManager {
    boolean addSafetyCuesListener(OnRoadSafetyCuesListener listener);

    boolean addSpeedLimitListener(OnRoadSpeedLimitListener listener);

    TransporterVehicle getCurrentVehicle();

    OnRoadSafetyStatus getSafetyStatus();

    OnRoadSpeedLimitStatus getSpeedLimitStatus();

    boolean isActive();

    boolean removeSafetyCuesListener(OnRoadSafetyCuesListener listener);

    boolean removeSpeedLimitListener(OnRoadSpeedLimitListener listener);

    void setCurrentVehicle(TransporterVehicle transporterVehicle);
}
