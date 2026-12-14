package com.amazon.geospatial.offline.cellbased.cellmanager;

import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: compiled from: RejectedCellChargeTracker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/geospatial/offline/cellbased/cellmanager/RejectedCellChargeTracker;", "", "<init>", "()V", "chargedCells", "Ljava/util/concurrent/atomic/AtomicInteger;", "newlyRejectedCells", "", "totalRejectedCells", AttestationMetricValue.FLOW_RESET, "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RejectedCellChargeTracker {
    private final AtomicInteger chargedCells = new AtomicInteger(0);

    public final int newlyRejectedCells(int totalRejectedCells) {
        int i2;
        do {
            i2 = this.chargedCells.get();
            if (totalRejectedCells <= i2) {
                return 0;
            }
        } while (!this.chargedCells.compareAndSet(i2, totalRejectedCells));
        return totalRejectedCells - i2;
    }

    public final void reset() {
        this.chargedCells.set(0);
    }
}
