package com.amazon.driversafety.safetyenforcement.enforcement;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverity;
import com.amazon.driversafety.safetyenforcement.severity.DriverSafetyEventSeverityLevel;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyEnforcement.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0001,B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\tJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010!\u001a\u00020\u0015J\u0014\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010&\u001a\u00020\tHÖ\u0081\u0004J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006-"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "Landroid/os/Parcelable;", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "type", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", "severity", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "subtype", "", "<init>", "(JLcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;Ljava/lang/String;)V", "getTimestamp", "()J", "getType", "()Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcementType;", "getSeverity", "()Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "getSubtype", "()Ljava/lang/String;", "pointValue", "", "()Ljava/lang/Integer;", "isLow", "", "isModerate", "isSevere", "toJsonString", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverSafetyEnforcement implements Parcelable {
    private final DriverSafetyEventSeverity severity;
    private final String subtype;
    private final long timestamp;
    private final DriverSafetyEnforcementType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DriverSafetyEnforcement> CREATOR = new Creator();

    /* JADX INFO: compiled from: DriverSafetyEnforcement.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement$Companion;", "", "<init>", "()V", "invoke", "Lcom/amazon/driversafety/safetyenforcement/enforcement/DriverSafetyEnforcement;", "jsonString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DriverSafetyEnforcement invoke(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Map map = (Map) new Gson().fromJson(Map.class, jsonString);
            Intrinsics.checkNotNull(map);
            Object obj = map.get(KirchhoffDaoConstants.COLUMN_TIMESTAMP);
            Double d2 = obj instanceof Double ? (Double) obj : null;
            Object obj2 = map.get("type");
            String str = obj2 instanceof String ? (String) obj2 : null;
            DriverSafetyEnforcementType driverSafetyEnforcementTypeValueOf = str != null ? DriverSafetyEnforcementType.valueOf(str) : null;
            Object obj3 = map.get("subtype");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            if (d2 == null || driverSafetyEnforcementTypeValueOf == null) {
                return null;
            }
            Object obj4 = map.get("severity");
            String str3 = obj4 instanceof String ? (String) obj4 : null;
            return new DriverSafetyEnforcement((long) d2.doubleValue(), driverSafetyEnforcementTypeValueOf, str3 != null ? DriverSafetyEventSeverity.INSTANCE.invoke(str3) : null, str2);
        }
    }

    /* JADX INFO: compiled from: DriverSafetyEnforcement.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DriverSafetyEnforcement> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEnforcement createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DriverSafetyEnforcement(parcel.readLong(), DriverSafetyEnforcementType.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : DriverSafetyEventSeverity.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEnforcement[] newArray(int i2) {
            return new DriverSafetyEnforcement[i2];
        }
    }

    public DriverSafetyEnforcement(long j2, DriverSafetyEnforcementType type, DriverSafetyEventSeverity driverSafetyEventSeverity, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.timestamp = j2;
        this.type = type;
        this.severity = driverSafetyEventSeverity;
        this.subtype = str;
    }

    public /* synthetic */ DriverSafetyEnforcement(long j2, DriverSafetyEnforcementType driverSafetyEnforcementType, DriverSafetyEventSeverity driverSafetyEventSeverity, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, driverSafetyEnforcementType, (i2 & 4) != 0 ? null : driverSafetyEventSeverity, (i2 & 8) != 0 ? null : str);
    }

    public static /* synthetic */ DriverSafetyEnforcement copy$default(DriverSafetyEnforcement driverSafetyEnforcement, long j2, DriverSafetyEnforcementType driverSafetyEnforcementType, DriverSafetyEventSeverity driverSafetyEventSeverity, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = driverSafetyEnforcement.timestamp;
        }
        long j3 = j2;
        if ((i2 & 2) != 0) {
            driverSafetyEnforcementType = driverSafetyEnforcement.type;
        }
        DriverSafetyEnforcementType driverSafetyEnforcementType2 = driverSafetyEnforcementType;
        if ((i2 & 4) != 0) {
            driverSafetyEventSeverity = driverSafetyEnforcement.severity;
        }
        DriverSafetyEventSeverity driverSafetyEventSeverity2 = driverSafetyEventSeverity;
        if ((i2 & 8) != 0) {
            str = driverSafetyEnforcement.subtype;
        }
        return driverSafetyEnforcement.copy(j3, driverSafetyEnforcementType2, driverSafetyEventSeverity2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverSafetyEnforcementType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    public final DriverSafetyEnforcement copy(long timestamp, DriverSafetyEnforcementType type, DriverSafetyEventSeverity severity, String subtype) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new DriverSafetyEnforcement(timestamp, type, severity, subtype);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverSafetyEnforcement)) {
            return false;
        }
        DriverSafetyEnforcement driverSafetyEnforcement = (DriverSafetyEnforcement) other;
        return this.timestamp == driverSafetyEnforcement.timestamp && this.type == driverSafetyEnforcement.type && Intrinsics.areEqual(this.severity, driverSafetyEnforcement.severity) && Intrinsics.areEqual(this.subtype, driverSafetyEnforcement.subtype);
    }

    public final DriverSafetyEventSeverity getSeverity() {
        return this.severity;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final DriverSafetyEnforcementType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.type.hashCode() + (Long.hashCode(this.timestamp) * 31)) * 31;
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        int iHashCode2 = (iHashCode + (driverSafetyEventSeverity == null ? 0 : driverSafetyEventSeverity.hashCode())) * 31;
        String str = this.subtype;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isLow() {
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        return (driverSafetyEventSeverity != null ? driverSafetyEventSeverity.getSeverityLevel() : null) == DriverSafetyEventSeverityLevel.LOW;
    }

    public final boolean isModerate() {
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        return (driverSafetyEventSeverity != null ? driverSafetyEventSeverity.getSeverityLevel() : null) == DriverSafetyEventSeverityLevel.MODERATE;
    }

    public final boolean isSevere() {
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        return (driverSafetyEventSeverity != null ? driverSafetyEventSeverity.getSeverityLevel() : null) == DriverSafetyEventSeverityLevel.SEVERE;
    }

    public final Integer pointValue() {
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        if (driverSafetyEventSeverity != null) {
            return driverSafetyEventSeverity.getPointValue();
        }
        return null;
    }

    public final String toJsonString() {
        Pair pair = TuplesKt.to(KirchhoffDaoConstants.COLUMN_TIMESTAMP, Long.valueOf(this.timestamp));
        Pair pair2 = TuplesKt.to("type", this.type.name());
        Pair pair3 = TuplesKt.to("subtype", this.subtype);
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        String json = new Gson().toJson(MapsKt__MapsKt.hashMapOf(pair, pair2, pair3, TuplesKt.to("severity", driverSafetyEventSeverity != null ? driverSafetyEventSeverity.toJsonString() : null)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public String toString() {
        return "DriverSafetyEnforcement(timestamp=" + this.timestamp + ", type=" + this.type + ", severity=" + this.severity + ", subtype=" + this.subtype + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timestamp);
        dest.writeString(this.type.name());
        DriverSafetyEventSeverity driverSafetyEventSeverity = this.severity;
        if (driverSafetyEventSeverity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            driverSafetyEventSeverity.writeToParcel(dest, flags);
        }
        dest.writeString(this.subtype);
    }
}
