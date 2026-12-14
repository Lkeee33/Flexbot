package com.amazon.safeguard.rabbit.speeding.impl.gating;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeedFeatureGate.kt */
/* JADX INFO: loaded from: classes18.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\tH\u0002J\b\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/safeguard/rabbit/speeding/impl/gating/SpeedFeatureGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isSpeedLimitDisplayEnabled", "", "()Z", "isSpeedingIndicatorEnabled", "isWeblabT1", "isWeblabT2", "isWeblabT3", "isWeblabT4", "isWeblabT5", "isWeblabT6", "isWeblabT7", "isSReConEnabled", "isSpeedingIndicatorRemoteConfigEnabled", "Companion", "speeding_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SpeedFeatureGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;
    public static final int $stable = 8;
    private static final Weblab WEBLAB_SAFEGUARD_SPEED_ALERT = Weblab.SAFEGUARD_SPEED_ALERT;
    private static final RemoteFeature SRECON_SPEED_ALERT_ENABLED = RemoteFeature.SPEED_ALERT_ENABLED;

    public SpeedFeatureGate(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    private final boolean isSReConEnabled() {
        return this.remoteConfigFacade.isFeatureEnabled(SRECON_SPEED_ALERT_ENABLED);
    }

    private final boolean isSpeedingIndicatorRemoteConfigEnabled() {
        return isSReConEnabled();
    }

    private final boolean isWeblabT1() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), "T1");
    }

    private final boolean isWeblabT2() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), "T2");
    }

    private final boolean isWeblabT3() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), "T3");
    }

    private final boolean isWeblabT4() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), "T4");
    }

    private final boolean isWeblabT5() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), "T5");
    }

    private final boolean isWeblabT6() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), WeblabId.TREATMENT_SIXTH_VARIATION);
    }

    private final boolean isWeblabT7() {
        return Intrinsics.areEqual(this.weblabManager.getTreatment(WEBLAB_SAFEGUARD_SPEED_ALERT), WeblabId.TREATMENT_SEVENTH_VARIATION);
    }

    public final boolean isSpeedLimitDisplayEnabled() {
        return ((isWeblabT1() || isWeblabT2()) && isSReConEnabled()) || isWeblabT3() || isWeblabT4() || isWeblabT5();
    }

    public final boolean isSpeedingIndicatorEnabled() {
        return ((isWeblabT2() || isWeblabT4() || isWeblabT6()) && isSpeedingIndicatorRemoteConfigEnabled()) || isWeblabT5() || isWeblabT7();
    }
}
