package com.amazon.geo.mapsv2.metrics;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ProduceFrameSignal$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MapViewMetricTracker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003JY\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020.HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u0011¨\u0006/"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/MapViewMetricTracker;", "", "clickEventCount", "", "doubleClickEventCount", "initializationTime", "", "moveEventCount", "scaleEventCount", "rotationEventCount", "lastRecoveredFpsThreshold", "lastDroppedBelowFpsThreshold", "<init>", "(IIJIIIII)V", "getClickEventCount", "()I", "setClickEventCount", "(I)V", "getDoubleClickEventCount", "setDoubleClickEventCount", "getInitializationTime", "()J", "getMoveEventCount", "setMoveEventCount", "getScaleEventCount", "setScaleEventCount", "getRotationEventCount", "setRotationEventCount", "getLastRecoveredFpsThreshold", "setLastRecoveredFpsThreshold", "getLastDroppedBelowFpsThreshold", "setLastDroppedBelowFpsThreshold", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapViewMetricTracker {
    private int clickEventCount;
    private int doubleClickEventCount;
    private final long initializationTime;
    private int lastDroppedBelowFpsThreshold;
    private int lastRecoveredFpsThreshold;
    private int moveEventCount;
    private int rotationEventCount;
    private int scaleEventCount;

    public MapViewMetricTracker() {
        this(0, 0, 0L, 0, 0, 0, 0, 0, 255, null);
    }

    public MapViewMetricTracker(int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8) {
        this.clickEventCount = i2;
        this.doubleClickEventCount = i3;
        this.initializationTime = j2;
        this.moveEventCount = i4;
        this.scaleEventCount = i5;
        this.rotationEventCount = i6;
        this.lastRecoveredFpsThreshold = i7;
        this.lastDroppedBelowFpsThreshold = i8;
    }

    public /* synthetic */ MapViewMetricTracker(int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i2, (i9 & 2) != 0 ? 0 : i3, (i9 & 4) != 0 ? System.currentTimeMillis() : j2, (i9 & 8) != 0 ? 0 : i4, (i9 & 16) != 0 ? 0 : i5, (i9 & 32) != 0 ? 0 : i6, (i9 & 64) != 0 ? 0 : i7, (i9 & 128) != 0 ? 0 : i8);
    }

    public static /* synthetic */ MapViewMetricTracker copy$default(MapViewMetricTracker mapViewMetricTracker, int i2, int i3, long j2, int i4, int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i2 = mapViewMetricTracker.clickEventCount;
        }
        if ((i9 & 2) != 0) {
            i3 = mapViewMetricTracker.doubleClickEventCount;
        }
        if ((i9 & 4) != 0) {
            j2 = mapViewMetricTracker.initializationTime;
        }
        if ((i9 & 8) != 0) {
            i4 = mapViewMetricTracker.moveEventCount;
        }
        if ((i9 & 16) != 0) {
            i5 = mapViewMetricTracker.scaleEventCount;
        }
        if ((i9 & 32) != 0) {
            i6 = mapViewMetricTracker.rotationEventCount;
        }
        if ((i9 & 64) != 0) {
            i7 = mapViewMetricTracker.lastRecoveredFpsThreshold;
        }
        if ((i9 & 128) != 0) {
            i8 = mapViewMetricTracker.lastDroppedBelowFpsThreshold;
        }
        int i10 = i8;
        int i11 = i6;
        int i12 = i4;
        long j3 = j2;
        return mapViewMetricTracker.copy(i2, i3, j3, i12, i5, i11, i7, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getClickEventCount() {
        return this.clickEventCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDoubleClickEventCount() {
        return this.doubleClickEventCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getInitializationTime() {
        return this.initializationTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMoveEventCount() {
        return this.moveEventCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getScaleEventCount() {
        return this.scaleEventCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRotationEventCount() {
        return this.rotationEventCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLastRecoveredFpsThreshold() {
        return this.lastRecoveredFpsThreshold;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLastDroppedBelowFpsThreshold() {
        return this.lastDroppedBelowFpsThreshold;
    }

    public final MapViewMetricTracker copy(int clickEventCount, int doubleClickEventCount, long initializationTime, int moveEventCount, int scaleEventCount, int rotationEventCount, int lastRecoveredFpsThreshold, int lastDroppedBelowFpsThreshold) {
        return new MapViewMetricTracker(clickEventCount, doubleClickEventCount, initializationTime, moveEventCount, scaleEventCount, rotationEventCount, lastRecoveredFpsThreshold, lastDroppedBelowFpsThreshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapViewMetricTracker)) {
            return false;
        }
        MapViewMetricTracker mapViewMetricTracker = (MapViewMetricTracker) other;
        return this.clickEventCount == mapViewMetricTracker.clickEventCount && this.doubleClickEventCount == mapViewMetricTracker.doubleClickEventCount && this.initializationTime == mapViewMetricTracker.initializationTime && this.moveEventCount == mapViewMetricTracker.moveEventCount && this.scaleEventCount == mapViewMetricTracker.scaleEventCount && this.rotationEventCount == mapViewMetricTracker.rotationEventCount && this.lastRecoveredFpsThreshold == mapViewMetricTracker.lastRecoveredFpsThreshold && this.lastDroppedBelowFpsThreshold == mapViewMetricTracker.lastDroppedBelowFpsThreshold;
    }

    public final int getClickEventCount() {
        return this.clickEventCount;
    }

    public final int getDoubleClickEventCount() {
        return this.doubleClickEventCount;
    }

    public final long getInitializationTime() {
        return this.initializationTime;
    }

    public final int getLastDroppedBelowFpsThreshold() {
        return this.lastDroppedBelowFpsThreshold;
    }

    public final int getLastRecoveredFpsThreshold() {
        return this.lastRecoveredFpsThreshold;
    }

    public final int getMoveEventCount() {
        return this.moveEventCount;
    }

    public final int getRotationEventCount() {
        return this.rotationEventCount;
    }

    public final int getScaleEventCount() {
        return this.scaleEventCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.lastDroppedBelowFpsThreshold) + F$$ExternalSyntheticOutline0.m(this.lastRecoveredFpsThreshold, F$$ExternalSyntheticOutline0.m(this.rotationEventCount, F$$ExternalSyntheticOutline0.m(this.scaleEventCount, F$$ExternalSyntheticOutline0.m(this.moveEventCount, F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline0.m(this.doubleClickEventCount, Integer.hashCode(this.clickEventCount) * 31, 31), 31, this.initializationTime), 31), 31), 31), 31);
    }

    public final void setClickEventCount(int i2) {
        this.clickEventCount = i2;
    }

    public final void setDoubleClickEventCount(int i2) {
        this.doubleClickEventCount = i2;
    }

    public final void setLastDroppedBelowFpsThreshold(int i2) {
        this.lastDroppedBelowFpsThreshold = i2;
    }

    public final void setLastRecoveredFpsThreshold(int i2) {
        this.lastRecoveredFpsThreshold = i2;
    }

    public final void setMoveEventCount(int i2) {
        this.moveEventCount = i2;
    }

    public final void setRotationEventCount(int i2) {
        this.rotationEventCount = i2;
    }

    public final void setScaleEventCount(int i2) {
        this.scaleEventCount = i2;
    }

    public String toString() {
        int i2 = this.clickEventCount;
        int i3 = this.doubleClickEventCount;
        long j2 = this.initializationTime;
        int i4 = this.moveEventCount;
        int i5 = this.scaleEventCount;
        int i6 = this.rotationEventCount;
        int i7 = this.lastRecoveredFpsThreshold;
        int i8 = this.lastDroppedBelowFpsThreshold;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("MapViewMetricTracker(clickEventCount=", i2, ", doubleClickEventCount=", i3, ", initializationTime=");
        sbM.append(j2);
        sbM.append(", moveEventCount=");
        sbM.append(i4);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i5, i6, ", scaleEventCount=", ", rotationEventCount=", sbM);
        ProduceFrameSignal$$ExternalSyntheticOutline0.m(i7, i8, ", lastRecoveredFpsThreshold=", ", lastDroppedBelowFpsThreshold=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
