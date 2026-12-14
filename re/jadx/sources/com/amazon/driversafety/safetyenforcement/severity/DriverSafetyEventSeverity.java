package com.amazon.driversafety.safetyenforcement.severity;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementMetadata$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DriverSafetyEventSeverity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J$\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0003J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u000eHÖ\u0081\u0004J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0003R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "Landroid/os/Parcelable;", "pointValue", "", "severityLevel", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;", "<init>", "(Ljava/lang/Integer;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;)V", "getPointValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeverityLevel", "()Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;", "toJsonString", "", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverityLevel;)Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DriverSafetyEventSeverity implements Parcelable {
    private final Integer pointValue;
    private final DriverSafetyEventSeverityLevel severityLevel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DriverSafetyEventSeverity> CREATOR = new Creator();

    /* JADX INFO: compiled from: DriverSafetyEventSeverity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity$Companion;", "", "<init>", "()V", "invoke", "Lcom/amazon/driversafety/safetyenforcement/severity/DriverSafetyEventSeverity;", "jsonString", "", "DriverSafetyEnforcement-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DriverSafetyEventSeverity invoke(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            Map map = (Map) new Gson().fromJson(Map.class, jsonString);
            Intrinsics.checkNotNull(map);
            Object obj = map.get("severityLevel");
            String str = obj instanceof String ? (String) obj : null;
            DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevelValueOf = str != null ? DriverSafetyEventSeverityLevel.valueOf(str) : null;
            if (driverSafetyEventSeverityLevelValueOf == null) {
                return null;
            }
            Object obj2 = map.get("pointValue");
            Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
            return new DriverSafetyEventSeverity(d2 != null ? Integer.valueOf((int) d2.doubleValue()) : null, driverSafetyEventSeverityLevelValueOf);
        }
    }

    /* JADX INFO: compiled from: DriverSafetyEventSeverity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DriverSafetyEventSeverity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEventSeverity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DriverSafetyEventSeverity(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), DriverSafetyEventSeverityLevel.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DriverSafetyEventSeverity[] newArray(int i2) {
            return new DriverSafetyEventSeverity[i2];
        }
    }

    public DriverSafetyEventSeverity(Integer num, DriverSafetyEventSeverityLevel severityLevel) {
        Intrinsics.checkNotNullParameter(severityLevel, "severityLevel");
        this.pointValue = num;
        this.severityLevel = severityLevel;
    }

    public /* synthetic */ DriverSafetyEventSeverity(Integer num, DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, driverSafetyEventSeverityLevel);
    }

    public static /* synthetic */ DriverSafetyEventSeverity copy$default(DriverSafetyEventSeverity driverSafetyEventSeverity, Integer num, DriverSafetyEventSeverityLevel driverSafetyEventSeverityLevel, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = driverSafetyEventSeverity.pointValue;
        }
        if ((i2 & 2) != 0) {
            driverSafetyEventSeverityLevel = driverSafetyEventSeverity.severityLevel;
        }
        return driverSafetyEventSeverity.copy(num, driverSafetyEventSeverityLevel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getPointValue() {
        return this.pointValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DriverSafetyEventSeverityLevel getSeverityLevel() {
        return this.severityLevel;
    }

    public final DriverSafetyEventSeverity copy(Integer pointValue, DriverSafetyEventSeverityLevel severityLevel) {
        Intrinsics.checkNotNullParameter(severityLevel, "severityLevel");
        return new DriverSafetyEventSeverity(pointValue, severityLevel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriverSafetyEventSeverity)) {
            return false;
        }
        DriverSafetyEventSeverity driverSafetyEventSeverity = (DriverSafetyEventSeverity) other;
        return Intrinsics.areEqual(this.pointValue, driverSafetyEventSeverity.pointValue) && this.severityLevel == driverSafetyEventSeverity.severityLevel;
    }

    public final Integer getPointValue() {
        return this.pointValue;
    }

    public final DriverSafetyEventSeverityLevel getSeverityLevel() {
        return this.severityLevel;
    }

    public int hashCode() {
        Integer num = this.pointValue;
        return this.severityLevel.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toJsonString() {
        String json = new Gson().toJson(MapsKt__MapsKt.hashMapOf(TuplesKt.to("pointValue", this.pointValue), TuplesKt.to("severityLevel", this.severityLevel.name())));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public String toString() {
        return "DriverSafetyEventSeverity(pointValue=" + this.pointValue + ", severityLevel=" + this.severityLevel + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.pointValue;
        if (num == null) {
            dest.writeInt(0);
        } else {
            EnforcementMetadata$$ExternalSyntheticOutline0.m(dest, 1, num);
        }
        dest.writeString(this.severityLevel.name());
    }
}
