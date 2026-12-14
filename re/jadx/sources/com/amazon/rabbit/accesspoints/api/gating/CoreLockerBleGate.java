package com.amazon.rabbit.accesspoints.api.gating;

import kotlin.Metadata;

/* JADX INFO: compiled from: CoreLockerBleGate.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/accesspoints/api/gating/CoreLockerBleGate;", "", "isBleEnabledForLocker", "", "lockerId", "", "isBleEnabled", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CoreLockerBleGate {
    boolean isBleEnabled();

    boolean isBleEnabledForLocker(String lockerId);
}
