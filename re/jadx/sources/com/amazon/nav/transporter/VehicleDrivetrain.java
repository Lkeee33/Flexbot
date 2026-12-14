package com.amazon.nav.transporter;

import a.D$$ExternalSyntheticOutline1;
import a.F$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleDrivetrain.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0005H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J;\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u00061"}, d2 = {"Lcom/amazon/nav/transporter/VehicleDrivetrain;", "Landroid/os/Parcelable;", "propulsion", "Lcom/amazon/nav/transporter/PropulsionType;", "wheelCount", "", "axleCount", "maxRangeMeters", "", "batteryCapacityWattHours", "<init>", "(Lcom/amazon/nav/transporter/PropulsionType;IIFF)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getPropulsion", "()Lcom/amazon/nav/transporter/PropulsionType;", "setPropulsion", "(Lcom/amazon/nav/transporter/PropulsionType;)V", "getWheelCount", "()I", "setWheelCount", "(I)V", "getAxleCount", "setAxleCount", "getMaxRangeMeters", "()F", "setMaxRangeMeters", "(F)V", "getBatteryCapacityWattHours", "setBatteryCapacityWattHours", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleDrivetrain implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int axleCount;
    private float batteryCapacityWattHours;
    private float maxRangeMeters;
    private PropulsionType propulsion;
    private int wheelCount;

    /* JADX INFO: renamed from: com.amazon.nav.transporter.VehicleDrivetrain$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VehicleDrivetrain.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/nav/transporter/VehicleDrivetrain$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/nav/transporter/VehicleDrivetrain;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/nav/transporter/VehicleDrivetrain;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<VehicleDrivetrain> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VehicleDrivetrain createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VehicleDrivetrain(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VehicleDrivetrain[] newArray(int size) {
            return new VehicleDrivetrain[size];
        }
    }

    public VehicleDrivetrain() {
        this(null, 0, 0, 0.0f, 0.0f, 31, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VehicleDrivetrain(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this(PropulsionType.valueOf(string), parcel.readInt(), parcel.readInt(), parcel.readFloat(), parcel.readFloat());
    }

    public VehicleDrivetrain(PropulsionType propulsion, int i2, int i3, float f2, float f3) {
        Intrinsics.checkNotNullParameter(propulsion, "propulsion");
        this.propulsion = propulsion;
        this.wheelCount = i2;
        this.axleCount = i3;
        this.maxRangeMeters = f2;
        this.batteryCapacityWattHours = f3;
    }

    public /* synthetic */ VehicleDrivetrain(PropulsionType propulsionType, int i2, int i3, float f2, float f3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? PropulsionType.FUEL : propulsionType, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? 0.0f : f2, (i4 & 16) != 0 ? 0.0f : f3);
    }

    public static /* synthetic */ VehicleDrivetrain copy$default(VehicleDrivetrain vehicleDrivetrain, PropulsionType propulsionType, int i2, int i3, float f2, float f3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            propulsionType = vehicleDrivetrain.propulsion;
        }
        if ((i4 & 2) != 0) {
            i2 = vehicleDrivetrain.wheelCount;
        }
        if ((i4 & 4) != 0) {
            i3 = vehicleDrivetrain.axleCount;
        }
        if ((i4 & 8) != 0) {
            f2 = vehicleDrivetrain.maxRangeMeters;
        }
        if ((i4 & 16) != 0) {
            f3 = vehicleDrivetrain.batteryCapacityWattHours;
        }
        float f4 = f3;
        int i5 = i3;
        return vehicleDrivetrain.copy(propulsionType, i2, i5, f2, f4);
    }

    public final VehicleDrivetrain axleCount(int axleCount) {
        this.axleCount = axleCount;
        return this;
    }

    public final VehicleDrivetrain batteryCapacityWattHours(float batteryCapacityWattHours) {
        this.batteryCapacityWattHours = batteryCapacityWattHours;
        return this;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PropulsionType getPropulsion() {
        return this.propulsion;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWheelCount() {
        return this.wheelCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAxleCount() {
        return this.axleCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMaxRangeMeters() {
        return this.maxRangeMeters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getBatteryCapacityWattHours() {
        return this.batteryCapacityWattHours;
    }

    public final VehicleDrivetrain copy(PropulsionType propulsion, int wheelCount, int axleCount, float maxRangeMeters, float batteryCapacityWattHours) {
        Intrinsics.checkNotNullParameter(propulsion, "propulsion");
        return new VehicleDrivetrain(propulsion, wheelCount, axleCount, maxRangeMeters, batteryCapacityWattHours);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleDrivetrain)) {
            return false;
        }
        VehicleDrivetrain vehicleDrivetrain = (VehicleDrivetrain) other;
        return this.propulsion == vehicleDrivetrain.propulsion && this.wheelCount == vehicleDrivetrain.wheelCount && this.axleCount == vehicleDrivetrain.axleCount && Float.compare(this.maxRangeMeters, vehicleDrivetrain.maxRangeMeters) == 0 && Float.compare(this.batteryCapacityWattHours, vehicleDrivetrain.batteryCapacityWattHours) == 0;
    }

    public final int getAxleCount() {
        return this.axleCount;
    }

    public final float getBatteryCapacityWattHours() {
        return this.batteryCapacityWattHours;
    }

    public final float getMaxRangeMeters() {
        return this.maxRangeMeters;
    }

    public final PropulsionType getPropulsion() {
        return this.propulsion;
    }

    public final int getWheelCount() {
        return this.wheelCount;
    }

    public int hashCode() {
        return Float.hashCode(this.batteryCapacityWattHours) + MetricSchema$$ExternalSyntheticOutline1.m(this.maxRangeMeters, F$$ExternalSyntheticOutline0.m(this.axleCount, F$$ExternalSyntheticOutline0.m(this.wheelCount, this.propulsion.hashCode() * 31, 31), 31), 31);
    }

    public final VehicleDrivetrain maxRangeMeters(float maxRangeMeters) {
        this.maxRangeMeters = maxRangeMeters;
        return this;
    }

    public final VehicleDrivetrain propulsion(PropulsionType propulsion) {
        Intrinsics.checkNotNullParameter(propulsion, "propulsion");
        this.propulsion = propulsion;
        return this;
    }

    public final void setAxleCount(int i2) {
        this.axleCount = i2;
    }

    public final void setBatteryCapacityWattHours(float f2) {
        this.batteryCapacityWattHours = f2;
    }

    public final void setMaxRangeMeters(float f2) {
        this.maxRangeMeters = f2;
    }

    public final void setPropulsion(PropulsionType propulsionType) {
        Intrinsics.checkNotNullParameter(propulsionType, "<set-?>");
        this.propulsion = propulsionType;
    }

    public final void setWheelCount(int i2) {
        this.wheelCount = i2;
    }

    public String toString() {
        PropulsionType propulsionType = this.propulsion;
        int i2 = this.wheelCount;
        int i3 = this.axleCount;
        float f2 = this.maxRangeMeters;
        float f3 = this.batteryCapacityWattHours;
        StringBuilder sb = new StringBuilder("VehicleDrivetrain(propulsion=");
        sb.append(propulsionType);
        sb.append(", wheelCount=");
        sb.append(i2);
        sb.append(", axleCount=");
        sb.append(i3);
        sb.append(", maxRangeMeters=");
        sb.append(f2);
        sb.append(", batteryCapacityWattHours=");
        return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, f3);
    }

    public final VehicleDrivetrain wheelCount(int wheelCount) {
        this.wheelCount = wheelCount;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.propulsion.name());
        parcel.writeInt(this.wheelCount);
        parcel.writeInt(this.axleCount);
        parcel.writeFloat(this.maxRangeMeters);
        parcel.writeFloat(this.batteryCapacityWattHours);
    }
}
