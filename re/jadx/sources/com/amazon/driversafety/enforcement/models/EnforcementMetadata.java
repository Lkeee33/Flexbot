package com.amazon.driversafety.enforcement.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementMetadata.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0007J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementMetadata;", "Landroid/os/Parcelable;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "severity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", ExtendedNewsfeedRow.PRIORITY, "", "<init>", "(JLcom/amazon/driversafety/enforcement/models/EnforcementSeverity;Ljava/lang/Integer;)V", "getTimestamp", "()J", "getSeverity", "()Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", "getPriority", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(JLcom/amazon/driversafety/enforcement/models/EnforcementSeverity;Ljava/lang/Integer;)Lcom/amazon/driversafety/enforcement/models/EnforcementMetadata;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnforcementMetadata implements Parcelable {
    public static final Parcelable.Creator<EnforcementMetadata> CREATOR = new Creator();
    private final Integer priority;
    private final EnforcementSeverity severity;
    private final long timestamp;

    /* JADX INFO: compiled from: EnforcementMetadata.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EnforcementMetadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EnforcementMetadata createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EnforcementMetadata(parcel.readLong(), parcel.readInt() == 0 ? null : EnforcementSeverity.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EnforcementMetadata[] newArray(int i2) {
            return new EnforcementMetadata[i2];
        }
    }

    public EnforcementMetadata(long j2, EnforcementSeverity enforcementSeverity, Integer num) {
        this.timestamp = j2;
        this.severity = enforcementSeverity;
        this.priority = num;
    }

    public /* synthetic */ EnforcementMetadata(long j2, EnforcementSeverity enforcementSeverity, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, enforcementSeverity, (i2 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ EnforcementMetadata copy$default(EnforcementMetadata enforcementMetadata, long j2, EnforcementSeverity enforcementSeverity, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = enforcementMetadata.timestamp;
        }
        if ((i2 & 2) != 0) {
            enforcementSeverity = enforcementMetadata.severity;
        }
        if ((i2 & 4) != 0) {
            num = enforcementMetadata.priority;
        }
        return enforcementMetadata.copy(j2, enforcementSeverity, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnforcementSeverity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    public final EnforcementMetadata copy(long timestamp, EnforcementSeverity severity, Integer priority) {
        return new EnforcementMetadata(timestamp, severity, priority);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnforcementMetadata)) {
            return false;
        }
        EnforcementMetadata enforcementMetadata = (EnforcementMetadata) other;
        return this.timestamp == enforcementMetadata.timestamp && Intrinsics.areEqual(this.severity, enforcementMetadata.severity) && Intrinsics.areEqual(this.priority, enforcementMetadata.priority);
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final EnforcementSeverity getSeverity() {
        return this.severity;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.timestamp) * 31;
        EnforcementSeverity enforcementSeverity = this.severity;
        int iHashCode2 = (iHashCode + (enforcementSeverity == null ? 0 : enforcementSeverity.hashCode())) * 31;
        Integer num = this.priority;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "EnforcementMetadata(timestamp=" + this.timestamp + ", severity=" + this.severity + ", priority=" + this.priority + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timestamp);
        EnforcementSeverity enforcementSeverity = this.severity;
        if (enforcementSeverity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            enforcementSeverity.writeToParcel(dest, flags);
        }
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
    }
}
