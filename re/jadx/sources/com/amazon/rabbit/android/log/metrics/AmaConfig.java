package com.amazon.rabbit.android.log.metrics;

import a.F$$ExternalSyntheticOutline1;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: AmaConfig.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/log/metrics/AmaConfig;", "", "maxBatchesPerUpload", "", "maxBufferSizeBytes", "", "minAllowedUploadIntervalSeconds", "periodicUploadIntervalSeconds", "<init>", "(IJJJ)V", "getMaxBatchesPerUpload", "()I", "getMaxBufferSizeBytes", "()J", "getMinAllowedUploadIntervalSeconds", "getPeriodicUploadIntervalSeconds", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AmaConfig {
    public static final int $stable = 0;
    private final int maxBatchesPerUpload;
    private final long maxBufferSizeBytes;
    private final long minAllowedUploadIntervalSeconds;
    private final long periodicUploadIntervalSeconds;

    public AmaConfig(int i2, long j2, long j3, long j4) {
        this.maxBatchesPerUpload = i2;
        this.maxBufferSizeBytes = j2;
        this.minAllowedUploadIntervalSeconds = j3;
        this.periodicUploadIntervalSeconds = j4;
    }

    public static /* synthetic */ AmaConfig copy$default(AmaConfig amaConfig, int i2, long j2, long j3, long j4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = amaConfig.maxBatchesPerUpload;
        }
        if ((i3 & 2) != 0) {
            j2 = amaConfig.maxBufferSizeBytes;
        }
        if ((i3 & 4) != 0) {
            j3 = amaConfig.minAllowedUploadIntervalSeconds;
        }
        if ((i3 & 8) != 0) {
            j4 = amaConfig.periodicUploadIntervalSeconds;
        }
        long j5 = j4;
        return amaConfig.copy(i2, j2, j3, j5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxBatchesPerUpload() {
        return this.maxBatchesPerUpload;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getMaxBufferSizeBytes() {
        return this.maxBufferSizeBytes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMinAllowedUploadIntervalSeconds() {
        return this.minAllowedUploadIntervalSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPeriodicUploadIntervalSeconds() {
        return this.periodicUploadIntervalSeconds;
    }

    public final AmaConfig copy(int maxBatchesPerUpload, long maxBufferSizeBytes, long minAllowedUploadIntervalSeconds, long periodicUploadIntervalSeconds) {
        return new AmaConfig(maxBatchesPerUpload, maxBufferSizeBytes, minAllowedUploadIntervalSeconds, periodicUploadIntervalSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmaConfig)) {
            return false;
        }
        AmaConfig amaConfig = (AmaConfig) other;
        return this.maxBatchesPerUpload == amaConfig.maxBatchesPerUpload && this.maxBufferSizeBytes == amaConfig.maxBufferSizeBytes && this.minAllowedUploadIntervalSeconds == amaConfig.minAllowedUploadIntervalSeconds && this.periodicUploadIntervalSeconds == amaConfig.periodicUploadIntervalSeconds;
    }

    public final int getMaxBatchesPerUpload() {
        return this.maxBatchesPerUpload;
    }

    public final long getMaxBufferSizeBytes() {
        return this.maxBufferSizeBytes;
    }

    public final long getMinAllowedUploadIntervalSeconds() {
        return this.minAllowedUploadIntervalSeconds;
    }

    public final long getPeriodicUploadIntervalSeconds() {
        return this.periodicUploadIntervalSeconds;
    }

    public int hashCode() {
        return Long.hashCode(this.periodicUploadIntervalSeconds) + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(Integer.hashCode(this.maxBatchesPerUpload) * 31, 31, this.maxBufferSizeBytes), 31, this.minAllowedUploadIntervalSeconds);
    }

    public String toString() {
        int i2 = this.maxBatchesPerUpload;
        long j2 = this.maxBufferSizeBytes;
        long j3 = this.minAllowedUploadIntervalSeconds;
        long j4 = this.periodicUploadIntervalSeconds;
        StringBuilder sb = new StringBuilder("AmaConfig(maxBatchesPerUpload=");
        sb.append(i2);
        sb.append(", maxBufferSizeBytes=");
        sb.append(j2);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", minAllowedUploadIntervalSeconds=", ", periodicUploadIntervalSeconds=", sb);
        return PendingValue$$ExternalSyntheticOutline0.m(j4, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
