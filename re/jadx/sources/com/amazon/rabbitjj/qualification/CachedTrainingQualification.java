package com.amazon.rabbitjj.qualification;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartGlassesTrainingState.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbitjj/qualification/CachedTrainingQualification;", "", "transporterId", "", "status", "Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;", "fetchedAtEpochMs", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;J)V", "getTransporterId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/rabbitjj/qualification/TrainingQualificationStatus;", "getFetchedAtEpochMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CachedTrainingQualification {
    private final long fetchedAtEpochMs;
    private final TrainingQualificationStatus status;
    private final String transporterId;

    public CachedTrainingQualification(String transporterId, TrainingQualificationStatus status, long j2) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.transporterId = transporterId;
        this.status = status;
        this.fetchedAtEpochMs = j2;
    }

    public static /* synthetic */ CachedTrainingQualification copy$default(CachedTrainingQualification cachedTrainingQualification, String str, TrainingQualificationStatus trainingQualificationStatus, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cachedTrainingQualification.transporterId;
        }
        if ((i2 & 2) != 0) {
            trainingQualificationStatus = cachedTrainingQualification.status;
        }
        if ((i2 & 4) != 0) {
            j2 = cachedTrainingQualification.fetchedAtEpochMs;
        }
        return cachedTrainingQualification.copy(str, trainingQualificationStatus, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TrainingQualificationStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getFetchedAtEpochMs() {
        return this.fetchedAtEpochMs;
    }

    public final CachedTrainingQualification copy(String transporterId, TrainingQualificationStatus status, long fetchedAtEpochMs) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CachedTrainingQualification(transporterId, status, fetchedAtEpochMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CachedTrainingQualification)) {
            return false;
        }
        CachedTrainingQualification cachedTrainingQualification = (CachedTrainingQualification) other;
        return Intrinsics.areEqual(this.transporterId, cachedTrainingQualification.transporterId) && this.status == cachedTrainingQualification.status && this.fetchedAtEpochMs == cachedTrainingQualification.fetchedAtEpochMs;
    }

    public final long getFetchedAtEpochMs() {
        return this.fetchedAtEpochMs;
    }

    public final TrainingQualificationStatus getStatus() {
        return this.status;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        return Long.hashCode(this.fetchedAtEpochMs) + ((this.status.hashCode() + (this.transporterId.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.transporterId;
        TrainingQualificationStatus trainingQualificationStatus = this.status;
        long j2 = this.fetchedAtEpochMs;
        StringBuilder sb = new StringBuilder("CachedTrainingQualification(transporterId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(trainingQualificationStatus);
        sb.append(", fetchedAtEpochMs=");
        return PendingValue$$ExternalSyntheticOutline0.m(j2, CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
