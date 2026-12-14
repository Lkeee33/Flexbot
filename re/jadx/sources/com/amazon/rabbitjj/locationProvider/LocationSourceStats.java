package com.amazon.rabbitjj.locationProvider;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationSourceStats.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/LocationSourceStats;", "", "<init>", "()V", LocationFusionMetricConstants.KEY_EMIT_COUNT, "Ljava/util/concurrent/atomic/AtomicInteger;", LocationFusionMetricConstants.KEY_DROP_COUNT, "accuracySumMicro", "Ljava/util/concurrent/atomic/AtomicLong;", "accuracyCount", "lastDropReason", "Ljava/util/concurrent/atomic/AtomicReference;", "", "recordEmission", "", "accuracyMeters", "", "recordDrop", "", "reason", "snapshot", "Lcom/amazon/rabbitjj/locationProvider/LocationSourceStats$Snapshot;", AttestationMetricValue.FLOW_RESET, "Snapshot", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationSourceStats {
    private final AtomicInteger emitCount = new AtomicInteger(0);
    private final AtomicInteger dropCount = new AtomicInteger(0);
    private final AtomicLong accuracySumMicro = new AtomicLong(0);
    private final AtomicInteger accuracyCount = new AtomicInteger(0);
    private final AtomicReference<String> lastDropReason = new AtomicReference<>(null);

    /* JADX INFO: compiled from: LocationSourceStats.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbitjj/locationProvider/LocationSourceStats$Snapshot;", "", LocationFusionMetricConstants.KEY_EMIT_COUNT, "", LocationFusionMetricConstants.KEY_DROP_COUNT, LocationFusionMetricConstants.KEY_ACCURACY_MEAN, "", "<init>", "(IILjava/lang/Double;)V", "getEmitCount", "()I", "getDropCount", "getAccuracyMean", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "copy", "(IILjava/lang/Double;)Lcom/amazon/rabbitjj/locationProvider/LocationSourceStats$Snapshot;", "equals", "", "other", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final Double accuracyMean;
        private final int dropCount;
        private final int emitCount;

        public Snapshot(int i2, int i3, Double d2) {
            this.emitCount = i2;
            this.dropCount = i3;
            this.accuracyMean = d2;
        }

        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, int i2, int i3, Double d2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = snapshot.emitCount;
            }
            if ((i4 & 2) != 0) {
                i3 = snapshot.dropCount;
            }
            if ((i4 & 4) != 0) {
                d2 = snapshot.accuracyMean;
            }
            return snapshot.copy(i2, i3, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getEmitCount() {
            return this.emitCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDropCount() {
            return this.dropCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getAccuracyMean() {
            return this.accuracyMean;
        }

        public final Snapshot copy(int emitCount, int dropCount, Double accuracyMean) {
            return new Snapshot(emitCount, dropCount, accuracyMean);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return this.emitCount == snapshot.emitCount && this.dropCount == snapshot.dropCount && Intrinsics.areEqual((Object) this.accuracyMean, (Object) snapshot.accuracyMean);
        }

        public final Double getAccuracyMean() {
            return this.accuracyMean;
        }

        public final int getDropCount() {
            return this.dropCount;
        }

        public final int getEmitCount() {
            return this.emitCount;
        }

        public int hashCode() {
            int iM = F$$ExternalSyntheticOutline0.m(this.dropCount, Integer.hashCode(this.emitCount) * 31, 31);
            Double d2 = this.accuracyMean;
            return iM + (d2 == null ? 0 : d2.hashCode());
        }

        public String toString() {
            int i2 = this.emitCount;
            int i3 = this.dropCount;
            Double d2 = this.accuracyMean;
            StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Snapshot(emitCount=", i2, ", dropCount=", i3, ", accuracyMean=");
            sbM.append(d2);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    public final boolean recordDrop(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.dropCount.incrementAndGet();
        return !Intrinsics.areEqual(this.lastDropReason.getAndSet(reason), reason);
    }

    public final void recordEmission(double accuracyMeters) {
        this.emitCount.incrementAndGet();
        this.lastDropReason.set(null);
        if (Double.isNaN(accuracyMeters) || Math.abs(accuracyMeters) > Double.MAX_VALUE) {
            return;
        }
        this.accuracySumMicro.addAndGet((long) (accuracyMeters * ((double) 1000000)));
        this.accuracyCount.incrementAndGet();
    }

    public final void reset() {
        this.emitCount.set(0);
        this.dropCount.set(0);
        this.accuracySumMicro.set(0L);
        this.accuracyCount.set(0);
        this.lastDropReason.set(null);
    }

    public final Snapshot snapshot() {
        int i2 = this.accuracyCount.get();
        return new Snapshot(this.emitCount.get(), this.dropCount.get(), i2 > 0 ? Double.valueOf((this.accuracySumMicro.get() / ((double) i2)) / 1000000.0d) : null);
    }
}
