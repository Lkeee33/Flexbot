package com.amazon.flex.scheduling.map;

import com.amazon.flex.scheduling.map.mvi.SchedulingMapActions;
import com.amazon.flex.scheduling.map.mvi.SchedulingMapViewEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMapViewModel.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/map/SchedulingMapViewModel;", "", "addMapComponent", "", "schedulingMapActions", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapActions;", "handleEvent", "viewEvent", "Lcom/amazon/flex/scheduling/map/mvi/SchedulingMapViewEvent;", "toggleUserLocation", "isEnabled", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMapViewModel {
    void addMapComponent(SchedulingMapActions schedulingMapActions);

    void handleEvent(SchedulingMapViewEvent viewEvent);

    void toggleUserLocation(boolean isEnabled);
}
