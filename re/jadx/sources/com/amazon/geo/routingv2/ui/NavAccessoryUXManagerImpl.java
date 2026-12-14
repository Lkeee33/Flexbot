package com.amazon.geo.routingv2.ui;

import com.amazon.geo.routingv2.ui.views.SpeedLimit.ShowSpeedLimitSetting;
import com.amazon.geo.routingv2.ui.views.SpeedLimit.SpeedLimitDisplayListener;
import com.amazon.geo.routingv2.ui.views.SpeedLimit.SpeedLimitIndicatorLevel;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavAccessoryUXManagerImpl.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016RN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/amazon/geo/routingv2/ui/NavAccessoryUXManagerImpl;", "Lcom/amazon/geo/routingv2/ui/NavAccessoryUXManager;", "<init>", "()V", "speedLimitDisplays", "", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitDisplayListener;", "kotlin.jvm.PlatformType", "", "", "level", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;", "currentSpeedLimitIndicatorLevel", "getCurrentSpeedLimitIndicatorLevel", "()Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;", "setCurrentSpeedLimitIndicatorLevel", "(Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/SpeedLimitIndicatorLevel;)V", "setting", "Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;", "userSpeedLimitDisplaySetting", "getUserSpeedLimitDisplaySetting", "()Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;", "setUserSpeedLimitDisplaySetting", "(Lcom/amazon/geo/routingv2/ui/views/SpeedLimit/ShowSpeedLimitSetting;)V", "registerSpeedLimitDisplayListener", "", "displayListener", "unregisterSpeedLimitDisplayListener", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavAccessoryUXManagerImpl implements NavAccessoryUXManager {
    private final Map<SpeedLimitDisplayListener, String> speedLimitDisplays = Collections.synchronizedMap(new WeakHashMap());
    private SpeedLimitIndicatorLevel currentSpeedLimitIndicatorLevel = SpeedLimitIndicatorLevel.HIDDEN;
    private ShowSpeedLimitSetting userSpeedLimitDisplaySetting = ShowSpeedLimitSetting.NONE;

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public SpeedLimitIndicatorLevel getCurrentSpeedLimitIndicatorLevel() {
        return this.currentSpeedLimitIndicatorLevel;
    }

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public ShowSpeedLimitSetting getUserSpeedLimitDisplaySetting() {
        return this.userSpeedLimitDisplaySetting;
    }

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public void registerSpeedLimitDisplayListener(SpeedLimitDisplayListener displayListener) {
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        Map<SpeedLimitDisplayListener, String> speedLimitDisplays = this.speedLimitDisplays;
        Intrinsics.checkNotNullExpressionValue(speedLimitDisplays, "speedLimitDisplays");
        speedLimitDisplays.put(displayListener, String.valueOf(displayListener.hashCode()));
    }

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public void setCurrentSpeedLimitIndicatorLevel(SpeedLimitIndicatorLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.currentSpeedLimitIndicatorLevel = level;
        Map<SpeedLimitDisplayListener, String> speedLimitDisplays = this.speedLimitDisplays;
        Intrinsics.checkNotNullExpressionValue(speedLimitDisplays, "speedLimitDisplays");
        Iterator<Map.Entry<SpeedLimitDisplayListener, String>> it = speedLimitDisplays.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().speedLimitIndicatorLevelDidChangeTo(level);
        }
    }

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public void setUserSpeedLimitDisplaySetting(ShowSpeedLimitSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.userSpeedLimitDisplaySetting = setting;
        Map<SpeedLimitDisplayListener, String> speedLimitDisplays = this.speedLimitDisplays;
        Intrinsics.checkNotNullExpressionValue(speedLimitDisplays, "speedLimitDisplays");
        Iterator<Map.Entry<SpeedLimitDisplayListener, String>> it = speedLimitDisplays.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().speedLimitDisplaySettingDidChangeTo(setting);
        }
    }

    @Override // com.amazon.geo.routingv2.ui.NavAccessoryUXManager
    public void unregisterSpeedLimitDisplayListener(SpeedLimitDisplayListener displayListener) {
        Intrinsics.checkNotNullParameter(displayListener, "displayListener");
        this.speedLimitDisplays.remove(displayListener);
    }
}
