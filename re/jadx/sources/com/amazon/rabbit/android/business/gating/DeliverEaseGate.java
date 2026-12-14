package com.amazon.rabbit.android.business.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeliverEaseGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0012\u0010\u000b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/business/gating/DeliverEaseGate;", "", "isEnhancedLocationCardEnabled", "", "()Z", "isBuildingConsolidationEnabled", "isBuildingWithFloorConsolidationEnabled", "isBuildingConsolidationEnabledForScreen", "screen", "Lcom/amazon/rabbit/android/business/gating/DeliverEaseHostScreen;", "isBuildingWithFloorConsolidationEnabledForScreen", "isEnforceSubstopHeaderRedrawEnabled", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DeliverEaseGate {
    boolean isBuildingConsolidationEnabled();

    boolean isBuildingConsolidationEnabledForScreen(DeliverEaseHostScreen screen);

    boolean isBuildingWithFloorConsolidationEnabled();

    boolean isBuildingWithFloorConsolidationEnabledForScreen(DeliverEaseHostScreen screen);

    boolean isEnforceSubstopHeaderRedrawEnabled();

    boolean isEnhancedLocationCardEnabled();
}
