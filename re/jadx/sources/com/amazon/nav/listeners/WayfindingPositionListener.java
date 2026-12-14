package com.amazon.nav.listeners;

import com.amazon.nav.navigation.PositionUpdate;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: WayfindingPositionListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/nav/listeners/WayfindingPositionListener;", "", "onWayfindingPositionUpdated", "", ViewProps.POSITION, "Lcom/amazon/nav/navigation/PositionUpdate;", "onWayfindingSegmentIndexUpdated", "segmentIndex", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WayfindingPositionListener {
    void onWayfindingPositionUpdated(PositionUpdate position);

    void onWayfindingSegmentIndexUpdated(long segmentIndex);
}
