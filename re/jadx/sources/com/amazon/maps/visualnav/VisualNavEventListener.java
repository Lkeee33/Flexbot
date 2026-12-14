package com.amazon.maps.visualnav;

import kotlin.Metadata;

/* JADX INFO: compiled from: VisualNavEventListener.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/VisualNavEventListener;", "", "onNavigationTrackingResume", "", "onNavigationTrackingSuspend", "onNavigationToastVisibilityChanged", "isVisible", "", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VisualNavEventListener {

    /* JADX INFO: compiled from: VisualNavEventListener.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onNavigationToastVisibilityChanged(VisualNavEventListener visualNavEventListener, boolean z2) {
            VisualNavEventListener.super.onNavigationToastVisibilityChanged(z2);
        }
    }

    default void onNavigationToastVisibilityChanged(boolean isVisible) {
    }

    void onNavigationTrackingResume();

    void onNavigationTrackingSuspend();
}
