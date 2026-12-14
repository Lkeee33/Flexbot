package com.amazon.rabbit.localrushretail.business.gating;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalRushRetailGateImpl.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/gating/LocalRushRetailGateImpl;", "Lcom/amazon/rabbit/localrushretail/business/gating/LocalRushRetailGate;", "rabbitConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isRTSImprovementsEnabled", "", "isReturnLaterImprovementsEnabled", "localRushRetailReturnReminderStalePeriodHours", "", "getLocalRushRetailReturnReminderStalePeriodHours", "()Ljava/lang/Double;", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalRushRetailGateImpl implements LocalRushRetailGate {
    private final RemoteConfigFacade rabbitConfigFacade;

    public LocalRushRetailGateImpl(RemoteConfigFacade rabbitConfigFacade) {
        Intrinsics.checkNotNullParameter(rabbitConfigFacade, "rabbitConfigFacade");
        this.rabbitConfigFacade = rabbitConfigFacade;
    }

    @Override // com.amazon.rabbit.localrushretail.business.gating.LocalRushRetailGate
    public Double getLocalRushRetailReturnReminderStalePeriodHours() {
        return this.rabbitConfigFacade.getDoubleValue(RemoteFeature.LOCAL_RUSH_RETAIL_RETURN_REMINDER_STALE_PERIOD_HOURS);
    }

    @Override // com.amazon.rabbit.localrushretail.business.gating.LocalRushRetailGate
    public boolean isRTSImprovementsEnabled() {
        return true;
    }

    @Override // com.amazon.rabbit.localrushretail.business.gating.LocalRushRetailGate
    public boolean isReturnLaterImprovementsEnabled() {
        return true;
    }
}
