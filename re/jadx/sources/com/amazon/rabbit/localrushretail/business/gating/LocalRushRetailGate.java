package com.amazon.rabbit.localrushretail.business.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: LocalRushRetailGate.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/localrushretail/business/gating/LocalRushRetailGate;", "", "isRTSImprovementsEnabled", "", "isReturnLaterImprovementsEnabled", "localRushRetailReturnReminderStalePeriodHours", "", "getLocalRushRetailReturnReminderStalePeriodHours", "()Ljava/lang/Double;", "RabbitLocalRushRetail-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocalRushRetailGate {
    Double getLocalRushRetailReturnReminderStalePeriodHours();

    boolean isRTSImprovementsEnabled();

    boolean isReturnLaterImprovementsEnabled();
}
