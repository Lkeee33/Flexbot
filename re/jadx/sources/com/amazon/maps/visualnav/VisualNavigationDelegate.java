package com.amazon.maps.visualnav;

import android.app.PendingIntent;
import kotlin.Metadata;

/* JADX INFO: compiled from: VisualNavigationDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020!H&J\b\u0010\"\u001a\u00020\u001bH&J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001bH&J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020!H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u00020\u0015X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visualnav/VisualNavigationDelegate;", "", "navigationBannerClickedIntent", "Landroid/app/PendingIntent;", "getNavigationBannerClickedIntent", "()Landroid/app/PendingIntent;", "setNavigationBannerClickedIntent", "(Landroid/app/PendingIntent;)V", "trackingMode", "Lcom/amazon/maps/visualnav/ViewportTrackingMode;", "getTrackingMode", "()Lcom/amazon/maps/visualnav/ViewportTrackingMode;", "setTrackingMode", "(Lcom/amazon/maps/visualnav/ViewportTrackingMode;)V", "visualNavOptions", "Lcom/amazon/maps/visualnav/VisualNavOptions;", "getVisualNavOptions", "()Lcom/amazon/maps/visualnav/VisualNavOptions;", "setVisualNavOptions", "(Lcom/amazon/maps/visualnav/VisualNavOptions;)V", "voiceConsumer", "Lcom/amazon/maps/visualnav/INavigationVoiceConsumer;", "getVoiceConsumer", "()Lcom/amazon/maps/visualnav/INavigationVoiceConsumer;", "setVoiceConsumer", "(Lcom/amazon/maps/visualnav/INavigationVoiceConsumer;)V", "onBackPressed", "", "addTrackingModeListener", "", "listener", "Lcom/amazon/maps/visualnav/OnViewportTrackingChangedListener;", "addWayfindingEventListener", "Lcom/amazon/maps/visualnav/VisualNavEventListener;", "isVoiceInstructionsEnabled", "muteVoiceInstructions", "isMuted", "removeTrackingModeListener", "removeWayfindingEventListener", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VisualNavigationDelegate {
    void addTrackingModeListener(OnViewportTrackingChangedListener listener);

    void addWayfindingEventListener(VisualNavEventListener listener);

    PendingIntent getNavigationBannerClickedIntent();

    ViewportTrackingMode getTrackingMode();

    VisualNavOptions getVisualNavOptions();

    INavigationVoiceConsumer getVoiceConsumer();

    boolean isVoiceInstructionsEnabled();

    void muteVoiceInstructions(boolean isMuted);

    boolean onBackPressed();

    void removeTrackingModeListener(OnViewportTrackingChangedListener listener);

    void removeWayfindingEventListener(VisualNavEventListener listener);

    void setNavigationBannerClickedIntent(PendingIntent pendingIntent);

    void setTrackingMode(ViewportTrackingMode viewportTrackingMode);

    void setVisualNavOptions(VisualNavOptions visualNavOptions);

    void setVoiceConsumer(INavigationVoiceConsumer iNavigationVoiceConsumer);
}
