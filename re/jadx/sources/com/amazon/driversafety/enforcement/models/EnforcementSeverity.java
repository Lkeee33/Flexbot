package com.amazon.driversafety.enforcement.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnforcementSeverity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0003J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", "Landroid/os/Parcelable;", "pointValue", "", "severityLevel", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "<init>", "(ILcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;)V", "getPointValue", "()I", "getSeverityLevel", "()Lcom/amazon/driversafety/enforcement/models/EnforcementSeverityLevel;", "component1", "component2", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EnforcementSeverity implements Parcelable {
    public static final Parcelable.Creator<EnforcementSeverity> CREATOR = new Creator();
    private final int pointValue;
    private final EnforcementSeverityLevel severityLevel;

    /* JADX INFO: compiled from: EnforcementSeverity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EnforcementSeverity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EnforcementSeverity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EnforcementSeverity(parcel.readInt(), parcel.readInt() == 0 ? null : EnforcementSeverityLevel.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EnforcementSeverity[] newArray(int i2) {
            return new EnforcementSeverity[i2];
        }
    }

    public EnforcementSeverity(int i2, EnforcementSeverityLevel enforcementSeverityLevel) {
        this.pointValue = i2;
        this.severityLevel = enforcementSeverityLevel;
    }

    public static /* synthetic */ EnforcementSeverity copy$default(EnforcementSeverity enforcementSeverity, int i2, EnforcementSeverityLevel enforcementSeverityLevel, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = enforcementSeverity.pointValue;
        }
        if ((i3 & 2) != 0) {
            enforcementSeverityLevel = enforcementSeverity.severityLevel;
        }
        return enforcementSeverity.copy(i2, enforcementSeverityLevel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPointValue() {
        return this.pointValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnforcementSeverityLevel getSeverityLevel() {
        return this.severityLevel;
    }

    public final EnforcementSeverity copy(int pointValue, EnforcementSeverityLevel severityLevel) {
        return new EnforcementSeverity(pointValue, severityLevel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnforcementSeverity)) {
            return false;
        }
        EnforcementSeverity enforcementSeverity = (EnforcementSeverity) other;
        return this.pointValue == enforcementSeverity.pointValue && this.severityLevel == enforcementSeverity.severityLevel;
    }

    public final int getPointValue() {
        return this.pointValue;
    }

    public final EnforcementSeverityLevel getSeverityLevel() {
        return this.severityLevel;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.pointValue) * 31;
        EnforcementSeverityLevel enforcementSeverityLevel = this.severityLevel;
        return iHashCode + (enforcementSeverityLevel == null ? 0 : enforcementSeverityLevel.hashCode());
    }

    public String toString() {
        return "EnforcementSeverity(pointValue=" + this.pointValue + ", severityLevel=" + this.severityLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.pointValue);
        EnforcementSeverityLevel enforcementSeverityLevel = this.severityLevel;
        if (enforcementSeverityLevel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(enforcementSeverityLevel.name());
        }
    }
}
