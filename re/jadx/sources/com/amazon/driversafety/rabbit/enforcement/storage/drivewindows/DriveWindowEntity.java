package com.amazon.driversafety.rabbit.enforcement.storage.drivewindows;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: DriveWindowEntity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/storage/drivewindows/DriveWindowEntity;", "", "start", "", "end", "<init>", "(JJ)V", "getStart", "()J", "getEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriveWindowEntity {
    private final long end;
    private final long start;

    public DriveWindowEntity() {
        this(0L, 0L, 3, null);
    }

    public DriveWindowEntity(long j2, long j3) {
        this.start = j2;
        this.end = j3;
    }

    public /* synthetic */ DriveWindowEntity(long j2, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? -999L : j3);
    }

    public static /* synthetic */ DriveWindowEntity copy$default(DriveWindowEntity driveWindowEntity, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = driveWindowEntity.start;
        }
        if ((i2 & 2) != 0) {
            j3 = driveWindowEntity.end;
        }
        return driveWindowEntity.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEnd() {
        return this.end;
    }

    public final DriveWindowEntity copy(long start, long end) {
        return new DriveWindowEntity(start, end);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveWindowEntity)) {
            return false;
        }
        DriveWindowEntity driveWindowEntity = (DriveWindowEntity) other;
        return this.start == driveWindowEntity.start && this.end == driveWindowEntity.end;
    }

    public final long getEnd() {
        return this.end;
    }

    public final long getStart() {
        return this.start;
    }

    public int hashCode() {
        return Long.hashCode(this.end) + (Long.hashCode(this.start) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.end, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.start, "DriveWindowEntity(start=", ", end="));
    }
}
