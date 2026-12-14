package com.amazon.driversafety.enforcement.models;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Enforcement.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\r\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0006\u0010\u0018\u001a\u00020\u0016J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u0013J\u0014\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0007HÖ\u0081\u0004J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006("}, d2 = {"Lcom/amazon/driversafety/enforcement/models/Enforcement;", "Landroid/os/Parcelable;", "metadata", "Lcom/amazon/driversafety/enforcement/models/EnforcementMetadata;", "type", "Lcom/amazon/driversafety/enforcement/models/EnforcementType;", "subtype", "", "<init>", "(Lcom/amazon/driversafety/enforcement/models/EnforcementMetadata;Lcom/amazon/driversafety/enforcement/models/EnforcementType;Ljava/lang/String;)V", "getMetadata", "()Lcom/amazon/driversafety/enforcement/models/EnforcementMetadata;", "getType", "()Lcom/amazon/driversafety/enforcement/models/EnforcementType;", "getSubtype", "()Ljava/lang/String;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "pointValue", "", "()Ljava/lang/Integer;", "isLow", "", "isModerate", "isSevere", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Enforcement implements Parcelable {
    public static final Parcelable.Creator<Enforcement> CREATOR = new Creator();
    private final EnforcementMetadata metadata;
    private final String subtype;
    private final EnforcementType type;

    /* JADX INFO: compiled from: Enforcement.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Enforcement> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Enforcement createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Enforcement(EnforcementMetadata.CREATOR.createFromParcel(parcel), EnforcementType.valueOf(parcel.readString()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Enforcement[] newArray(int i2) {
            return new Enforcement[i2];
        }
    }

    public Enforcement(EnforcementMetadata metadata, EnforcementType type, String str) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(type, "type");
        this.metadata = metadata;
        this.type = type;
        this.subtype = str;
    }

    public /* synthetic */ Enforcement(EnforcementMetadata enforcementMetadata, EnforcementType enforcementType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(enforcementMetadata, enforcementType, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ Enforcement copy$default(Enforcement enforcement, EnforcementMetadata enforcementMetadata, EnforcementType enforcementType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            enforcementMetadata = enforcement.metadata;
        }
        if ((i2 & 2) != 0) {
            enforcementType = enforcement.type;
        }
        if ((i2 & 4) != 0) {
            str = enforcement.subtype;
        }
        return enforcement.copy(enforcementMetadata, enforcementType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EnforcementMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EnforcementType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    public final Enforcement copy(EnforcementMetadata metadata, EnforcementType type, String subtype) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Enforcement(metadata, type, subtype);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Enforcement)) {
            return false;
        }
        Enforcement enforcement = (Enforcement) other;
        return Intrinsics.areEqual(this.metadata, enforcement.metadata) && this.type == enforcement.type && Intrinsics.areEqual(this.subtype, enforcement.subtype);
    }

    public final EnforcementMetadata getMetadata() {
        return this.metadata;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final EnforcementType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + (this.metadata.hashCode() * 31)) * 31;
        String str = this.subtype;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isLow() {
        EnforcementSeverity severity = this.metadata.getSeverity();
        return (severity != null ? severity.getSeverityLevel() : null) == EnforcementSeverityLevel.LOW;
    }

    public final boolean isModerate() {
        EnforcementSeverity severity = this.metadata.getSeverity();
        return (severity != null ? severity.getSeverityLevel() : null) == EnforcementSeverityLevel.MODERATE;
    }

    public final boolean isSevere() {
        EnforcementSeverity severity = this.metadata.getSeverity();
        return (severity != null ? severity.getSeverityLevel() : null) == EnforcementSeverityLevel.SEVERE;
    }

    public final Integer pointValue() {
        EnforcementSeverity severity = this.metadata.getSeverity();
        if (severity != null) {
            return Integer.valueOf(severity.getPointValue());
        }
        return null;
    }

    public final long timestamp() {
        return this.metadata.getTimestamp();
    }

    public String toString() {
        EnforcementMetadata enforcementMetadata = this.metadata;
        EnforcementType enforcementType = this.type;
        String str = this.subtype;
        StringBuilder sb = new StringBuilder("Enforcement(metadata=");
        sb.append(enforcementMetadata);
        sb.append(", type=");
        sb.append(enforcementType);
        sb.append(", subtype=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.metadata.writeToParcel(dest, flags);
        dest.writeString(this.type.name());
        dest.writeString(this.subtype);
    }
}
