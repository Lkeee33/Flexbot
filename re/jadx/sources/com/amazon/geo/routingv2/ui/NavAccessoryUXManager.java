package com.amazon.geo.routingv2.ui;

import com.amazon.geo.routingv2.ui.views.SpeedLimit.ShowSpeedLimitSetting;
import com.amazon.geo.routingv2.ui.views.SpeedLimit.SpeedLimitDisplayListener;
import com.amazon.geo.routingv2.ui.views.SpeedLimit.SpeedLimitIndicatorLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavAccessoryUXManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/geo/routingv2/ui/NavAccessoryUXManager;", "", "currentSpeedLimitIndicatorLevel", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;", "getCurrentSpeedLimitIndicatorLevel", "()Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;", "setCurrentSpeedLimitIndicatorLevel", "(Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;)V", "userSpeedLimitDisplaySetting", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;", "getUserSpeedLimitDisplaySetting", "()Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;", "setUserSpeedLimitDisplaySetting", "(Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;)V", "registerSpeedLimitDisplayListener", "", "displayListener", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitDisplayListener;", "unregisterSpeedLimitDisplayListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NavAccessoryUXManager {
    SpeedLimitIndicatorLevel getCurrentSpeedLimitIndicatorLevel();

    ShowSpeedLimitSetting getUserSpeedLimitDisplaySetting();

    void registerSpeedLimitDisplayListener(SpeedLimitDisplayListener displayListener);

    void setCurrentSpeedLimitIndicatorLevel(SpeedLimitIndicatorLevel speedLimitIndicatorLevel);

    void setUserSpeedLimitDisplaySetting(ShowSpeedLimitSetting showSpeedLimitSetting);

    void unregisterSpeedLimitDisplayListener(SpeedLimitDisplayListener displayListener);
}
