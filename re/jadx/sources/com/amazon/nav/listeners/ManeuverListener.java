package com.amazon.nav.listeners;

import com.amazon.location.model.Distance;
import com.amazon.nav.maneuver.Maneuver;
import com.amazon.nav.maneuver.ManeuverUpdate;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManeuverListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/listeners/ManeuverListener;", "", "onManeuverUpdate", "", "maneuver", "Lcom/amazon/nav/maneuver/ManeuverUpdate;", "onCurrentManeuverDistanceRemainingChanged", "currentManeuver", "Lcom/amazon/nav/maneuver/Maneuver;", "distance", "Lcom/amazon/location/model/Distance;", "onCurrentManeuverTimeRemainingChanged", "timeInSeconds", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ManeuverListener {
    void onCurrentManeuverDistanceRemainingChanged(Maneuver currentManeuver, Distance distance);

    void onCurrentManeuverTimeRemainingChanged(Maneuver currentManeuver, double timeInSeconds);

    void onManeuverUpdate(ManeuverUpdate maneuver);
}
