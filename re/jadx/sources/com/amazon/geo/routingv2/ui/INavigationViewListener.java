package com.amazon.geo.routingv2.ui;

import com.amazon.geo.routingv2.listeners.BaseListener;
import com.amazon.nav.announcement.AnnouncementLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: INavigationViewListener.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/ui/INavigationViewListener;", "Lcom/amazon/geo/routingv2/listeners/BaseListener;", "onNavigationCanceled", "", "onMuteClick", "onAudioSelectionUpdated", "level", "Lcom/amazon/nav/announcement/AnnouncementLevel;", "onCameraFollowingChange", "isCameraFollowing", "", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface INavigationViewListener extends BaseListener {
    void onAudioSelectionUpdated(AnnouncementLevel level);

    void onCameraFollowingChange(boolean isCameraFollowing);

    void onMuteClick();

    void onNavigationCanceled();
}
