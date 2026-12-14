package com.amazon.nav.transporter;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleDimensions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0003J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003JY\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0083\u0004J\n\u00104\u001a\u00020%HÖ\u0081\u0004J\n\u00105\u001a\u000206HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013¨\u00068"}, d2 = {"Lcom/amazon/nav/transporter/VehicleDimensions;", "Landroid/os/Parcelable;", "vehicleHeightMeters", "", "vehicleLengthMeters", "widthMeters", "wheelbaseLengthMeters", "crossWeightKilograms", "cargoVolumeCubicMeters", "cargoLengthMeters", "cargoWidthMeters", "<init>", "(FFFFFFFF)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getVehicleHeightMeters", "()F", "setVehicleHeightMeters", "(F)V", "getVehicleLengthMeters", "setVehicleLengthMeters", "getWidthMeters", "setWidthMeters", "getWheelbaseLengthMeters", "setWheelbaseLengthMeters", "getCrossWeightKilograms", "setCrossWeightKilograms", "getCargoVolumeCubicMeters", "setCargoVolumeCubicMeters", "getCargoLengthMeters", "setCargoLengthMeters", "getCargoWidthMeters", "setCargoWidthMeters", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleDimensions implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private float cargoLengthMeters;
    private float cargoVolumeCubicMeters;
    private float cargoWidthMeters;
    private float crossWeightKilograms;
    private float vehicleHeightMeters;
    private float vehicleLengthMeters;
    private float wheelbaseLengthMeters;
    private float widthMeters;

    /* JADX INFO: renamed from: com.amazon.nav.transporter.VehicleDimensions$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VehicleDimensions.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/nav/transporter/VehicleDimensions$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/nav/transporter/VehicleDimensions;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/nav/transporter/VehicleDimensions;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<VehicleDimensions> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VehicleDimensions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VehicleDimensions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VehicleDimensions[] newArray(int size) {
            return new VehicleDimensions[size];
        }
    }

    public VehicleDimensions() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255, null);
    }

    public VehicleDimensions(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.vehicleHeightMeters = f2;
        this.vehicleLengthMeters = f3;
        this.widthMeters = f4;
        this.wheelbaseLengthMeters = f5;
        this.crossWeightKilograms = f6;
        this.cargoVolumeCubicMeters = f7;
        this.cargoLengthMeters = f8;
        this.cargoWidthMeters = f9;
    }

    public /* synthetic */ VehicleDimensions(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? 0.0f : f5, (i2 & 16) != 0 ? 0.0f : f6, (i2 & 32) != 0 ? 0.0f : f7, (i2 & 64) != 0 ? 0.0f : f8, (i2 & 128) != 0 ? 0.0f : f9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VehicleDimensions(Parcel parcel) {
        this(parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public static /* synthetic */ VehicleDimensions copy$default(VehicleDimensions vehicleDimensions, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = vehicleDimensions.vehicleHeightMeters;
        }
        if ((i2 & 2) != 0) {
            f3 = vehicleDimensions.vehicleLengthMeters;
        }
        if ((i2 & 4) != 0) {
            f4 = vehicleDimensions.widthMeters;
        }
        if ((i2 & 8) != 0) {
            f5 = vehicleDimensions.wheelbaseLengthMeters;
        }
        if ((i2 & 16) != 0) {
            f6 = vehicleDimensions.crossWeightKilograms;
        }
        if ((i2 & 32) != 0) {
            f7 = vehicleDimensions.cargoVolumeCubicMeters;
        }
        if ((i2 & 64) != 0) {
            f8 = vehicleDimensions.cargoLengthMeters;
        }
        if ((i2 & 128) != 0) {
            f9 = vehicleDimensions.cargoWidthMeters;
        }
        float f10 = f8;
        float f11 = f9;
        float f12 = f6;
        float f13 = f7;
        return vehicleDimensions.copy(f2, f3, f4, f5, f12, f13, f10, f11);
    }

    public final VehicleDimensions cargoLengthMeters(float cargoLengthMeters) {
        this.cargoLengthMeters = cargoLengthMeters;
        return this;
    }

    public final VehicleDimensions cargoVolumeCubicMeters(float cargoVolumeCubicMeters) {
        this.cargoVolumeCubicMeters = cargoVolumeCubicMeters;
        return this;
    }

    public final VehicleDimensions cargoWidthMeters(float cargoWidthMeters) {
        this.cargoWidthMeters = cargoWidthMeters;
        return this;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getVehicleHeightMeters() {
        return this.vehicleHeightMeters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getVehicleLengthMeters() {
        return this.vehicleLengthMeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getWidthMeters() {
        return this.widthMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getWheelbaseLengthMeters() {
        return this.wheelbaseLengthMeters;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getCrossWeightKilograms() {
        return this.crossWeightKilograms;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getCargoVolumeCubicMeters() {
        return this.cargoVolumeCubicMeters;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getCargoLengthMeters() {
        return this.cargoLengthMeters;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getCargoWidthMeters() {
        return this.cargoWidthMeters;
    }

    public final VehicleDimensions copy(float vehicleHeightMeters, float vehicleLengthMeters, float widthMeters, float wheelbaseLengthMeters, float crossWeightKilograms, float cargoVolumeCubicMeters, float cargoLengthMeters, float cargoWidthMeters) {
        return new VehicleDimensions(vehicleHeightMeters, vehicleLengthMeters, widthMeters, wheelbaseLengthMeters, crossWeightKilograms, cargoVolumeCubicMeters, cargoLengthMeters, cargoWidthMeters);
    }

    public final VehicleDimensions crossWeightKilograms(float crossWeightKilograms) {
        this.crossWeightKilograms = crossWeightKilograms;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleDimensions)) {
            return false;
        }
        VehicleDimensions vehicleDimensions = (VehicleDimensions) other;
        return Float.compare(this.vehicleHeightMeters, vehicleDimensions.vehicleHeightMeters) == 0 && Float.compare(this.vehicleLengthMeters, vehicleDimensions.vehicleLengthMeters) == 0 && Float.compare(this.widthMeters, vehicleDimensions.widthMeters) == 0 && Float.compare(this.wheelbaseLengthMeters, vehicleDimensions.wheelbaseLengthMeters) == 0 && Float.compare(this.crossWeightKilograms, vehicleDimensions.crossWeightKilograms) == 0 && Float.compare(this.cargoVolumeCubicMeters, vehicleDimensions.cargoVolumeCubicMeters) == 0 && Float.compare(this.cargoLengthMeters, vehicleDimensions.cargoLengthMeters) == 0 && Float.compare(this.cargoWidthMeters, vehicleDimensions.cargoWidthMeters) == 0;
    }

    public final float getCargoLengthMeters() {
        return this.cargoLengthMeters;
    }

    public final float getCargoVolumeCubicMeters() {
        return this.cargoVolumeCubicMeters;
    }

    public final float getCargoWidthMeters() {
        return this.cargoWidthMeters;
    }

    public final float getCrossWeightKilograms() {
        return this.crossWeightKilograms;
    }

    public final float getVehicleHeightMeters() {
        return this.vehicleHeightMeters;
    }

    public final float getVehicleLengthMeters() {
        return this.vehicleLengthMeters;
    }

    public final float getWheelbaseLengthMeters() {
        return this.wheelbaseLengthMeters;
    }

    public final float getWidthMeters() {
        return this.widthMeters;
    }

    public int hashCode() {
        return Float.hashCode(this.cargoWidthMeters) + MetricSchema$$ExternalSyntheticOutline1.m(this.cargoLengthMeters, MetricSchema$$ExternalSyntheticOutline1.m(this.cargoVolumeCubicMeters, MetricSchema$$ExternalSyntheticOutline1.m(this.crossWeightKilograms, MetricSchema$$ExternalSyntheticOutline1.m(this.wheelbaseLengthMeters, MetricSchema$$ExternalSyntheticOutline1.m(this.widthMeters, MetricSchema$$ExternalSyntheticOutline1.m(this.vehicleLengthMeters, Float.hashCode(this.vehicleHeightMeters) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void setCargoLengthMeters(float f2) {
        this.cargoLengthMeters = f2;
    }

    public final void setCargoVolumeCubicMeters(float f2) {
        this.cargoVolumeCubicMeters = f2;
    }

    public final void setCargoWidthMeters(float f2) {
        this.cargoWidthMeters = f2;
    }

    public final void setCrossWeightKilograms(float f2) {
        this.crossWeightKilograms = f2;
    }

    public final void setVehicleHeightMeters(float f2) {
        this.vehicleHeightMeters = f2;
    }

    public final void setVehicleLengthMeters(float f2) {
        this.vehicleLengthMeters = f2;
    }

    public final void setWheelbaseLengthMeters(float f2) {
        this.wheelbaseLengthMeters = f2;
    }

    public final void setWidthMeters(float f2) {
        this.widthMeters = f2;
    }

    public String toString() {
        float f2 = this.vehicleHeightMeters;
        float f3 = this.vehicleLengthMeters;
        float f4 = this.widthMeters;
        float f5 = this.wheelbaseLengthMeters;
        float f6 = this.crossWeightKilograms;
        float f7 = this.cargoVolumeCubicMeters;
        float f8 = this.cargoLengthMeters;
        float f9 = this.cargoWidthMeters;
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("VehicleDimensions(vehicleHeightMeters=", f2, ", vehicleLengthMeters=", f3, ", widthMeters=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f4, ", wheelbaseLengthMeters=", f5, ", crossWeightKilograms=");
        GraphLocation$$ExternalSyntheticOutline0.m(sbM, f6, ", cargoVolumeCubicMeters=", f7, ", cargoLengthMeters=");
        sbM.append(f8);
        sbM.append(", cargoWidthMeters=");
        sbM.append(f9);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    public final VehicleDimensions vehicleHeightMeters(float vehicleHeightMeters) {
        this.vehicleHeightMeters = vehicleHeightMeters;
        return this;
    }

    public final VehicleDimensions vehicleLengthMeters(float vehicleLengthMeters) {
        this.vehicleLengthMeters = vehicleLengthMeters;
        return this;
    }

    public final VehicleDimensions wheelbaseLengthMeters(float wheelbaseLengthMeters) {
        this.wheelbaseLengthMeters = wheelbaseLengthMeters;
        return this;
    }

    public final VehicleDimensions widthMeters(float widthMeters) {
        this.widthMeters = widthMeters;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeFloat(this.vehicleHeightMeters);
        parcel.writeFloat(this.vehicleLengthMeters);
        parcel.writeFloat(this.widthMeters);
        parcel.writeFloat(this.wheelbaseLengthMeters);
        parcel.writeFloat(this.crossWeightKilograms);
        parcel.writeFloat(this.cargoVolumeCubicMeters);
        parcel.writeFloat(this.cargoLengthMeters);
        parcel.writeFloat(this.cargoWidthMeters);
    }
}
