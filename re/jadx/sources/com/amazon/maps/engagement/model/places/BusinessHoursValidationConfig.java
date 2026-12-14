package com.amazon.maps.engagement.model.places;

import a.F$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.maps.engagement.model.ValidationToastConfig;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BusinessHours.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0003J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\""}, d2 = {"Lcom/amazon/maps/engagement/model/places/BusinessHoursValidationConfig;", "Landroid/os/Parcelable;", "minimumHoursForOpenDay", "", "minimumOpenDaysPerWeek", "minimumHoursError", "Lcom/amazon/maps/engagement/model/ValidationToastConfig;", "minimumOpenDaysError", "<init>", "(IILcom/amazon/maps/engagement/model/ValidationToastConfig;Lcom/amazon/maps/engagement/model/ValidationToastConfig;)V", "getMinimumHoursForOpenDay", "()I", "getMinimumOpenDaysPerWeek", "getMinimumHoursError", "()Lcom/amazon/maps/engagement/model/ValidationToastConfig;", "getMinimumOpenDaysError", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MapsEngagementAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BusinessHoursValidationConfig implements Parcelable {
    public static final Parcelable.Creator<BusinessHoursValidationConfig> CREATOR = new Creator();
    private final ValidationToastConfig minimumHoursError;
    private final int minimumHoursForOpenDay;
    private final ValidationToastConfig minimumOpenDaysError;
    private final int minimumOpenDaysPerWeek;

    /* JADX INFO: compiled from: BusinessHours.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BusinessHoursValidationConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BusinessHoursValidationConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            Parcelable.Creator<ValidationToastConfig> creator = ValidationToastConfig.CREATOR;
            return new BusinessHoursValidationConfig(i2, i3, creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BusinessHoursValidationConfig[] newArray(int i2) {
            return new BusinessHoursValidationConfig[i2];
        }
    }

    public BusinessHoursValidationConfig() {
        this(0, 0, null, null, 15, null);
    }

    public BusinessHoursValidationConfig(int i2, int i3, ValidationToastConfig minimumHoursError, ValidationToastConfig minimumOpenDaysError) {
        Intrinsics.checkNotNullParameter(minimumHoursError, "minimumHoursError");
        Intrinsics.checkNotNullParameter(minimumOpenDaysError, "minimumOpenDaysError");
        this.minimumHoursForOpenDay = i2;
        this.minimumOpenDaysPerWeek = i3;
        this.minimumHoursError = minimumHoursError;
        this.minimumOpenDaysError = minimumOpenDaysError;
    }

    public /* synthetic */ BusinessHoursValidationConfig(int i2, int i3, ValidationToastConfig validationToastConfig, ValidationToastConfig validationToastConfig2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 180 : i2, (i4 & 2) != 0 ? 3 : i3, (i4 & 4) != 0 ? ValidationToastConfig.INSTANCE.getDefaultMinimumHours() : validationToastConfig, (i4 & 8) != 0 ? ValidationToastConfig.INSTANCE.getDefaultMinimumOpenDays() : validationToastConfig2);
    }

    public static /* synthetic */ BusinessHoursValidationConfig copy$default(BusinessHoursValidationConfig businessHoursValidationConfig, int i2, int i3, ValidationToastConfig validationToastConfig, ValidationToastConfig validationToastConfig2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = businessHoursValidationConfig.minimumHoursForOpenDay;
        }
        if ((i4 & 2) != 0) {
            i3 = businessHoursValidationConfig.minimumOpenDaysPerWeek;
        }
        if ((i4 & 4) != 0) {
            validationToastConfig = businessHoursValidationConfig.minimumHoursError;
        }
        if ((i4 & 8) != 0) {
            validationToastConfig2 = businessHoursValidationConfig.minimumOpenDaysError;
        }
        return businessHoursValidationConfig.copy(i2, i3, validationToastConfig, validationToastConfig2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinimumHoursForOpenDay() {
        return this.minimumHoursForOpenDay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinimumOpenDaysPerWeek() {
        return this.minimumOpenDaysPerWeek;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ValidationToastConfig getMinimumHoursError() {
        return this.minimumHoursError;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ValidationToastConfig getMinimumOpenDaysError() {
        return this.minimumOpenDaysError;
    }

    public final BusinessHoursValidationConfig copy(int minimumHoursForOpenDay, int minimumOpenDaysPerWeek, ValidationToastConfig minimumHoursError, ValidationToastConfig minimumOpenDaysError) {
        Intrinsics.checkNotNullParameter(minimumHoursError, "minimumHoursError");
        Intrinsics.checkNotNullParameter(minimumOpenDaysError, "minimumOpenDaysError");
        return new BusinessHoursValidationConfig(minimumHoursForOpenDay, minimumOpenDaysPerWeek, minimumHoursError, minimumOpenDaysError);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BusinessHoursValidationConfig)) {
            return false;
        }
        BusinessHoursValidationConfig businessHoursValidationConfig = (BusinessHoursValidationConfig) other;
        return this.minimumHoursForOpenDay == businessHoursValidationConfig.minimumHoursForOpenDay && this.minimumOpenDaysPerWeek == businessHoursValidationConfig.minimumOpenDaysPerWeek && Intrinsics.areEqual(this.minimumHoursError, businessHoursValidationConfig.minimumHoursError) && Intrinsics.areEqual(this.minimumOpenDaysError, businessHoursValidationConfig.minimumOpenDaysError);
    }

    public final ValidationToastConfig getMinimumHoursError() {
        return this.minimumHoursError;
    }

    public final int getMinimumHoursForOpenDay() {
        return this.minimumHoursForOpenDay;
    }

    public final ValidationToastConfig getMinimumOpenDaysError() {
        return this.minimumOpenDaysError;
    }

    public final int getMinimumOpenDaysPerWeek() {
        return this.minimumOpenDaysPerWeek;
    }

    public int hashCode() {
        return this.minimumOpenDaysError.hashCode() + ((this.minimumHoursError.hashCode() + F$$ExternalSyntheticOutline0.m(this.minimumOpenDaysPerWeek, Integer.hashCode(this.minimumHoursForOpenDay) * 31, 31)) * 31);
    }

    public String toString() {
        int i2 = this.minimumHoursForOpenDay;
        int i3 = this.minimumOpenDaysPerWeek;
        ValidationToastConfig validationToastConfig = this.minimumHoursError;
        ValidationToastConfig validationToastConfig2 = this.minimumOpenDaysError;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("BusinessHoursValidationConfig(minimumHoursForOpenDay=", i2, ", minimumOpenDaysPerWeek=", i3, ", minimumHoursError=");
        sbM.append(validationToastConfig);
        sbM.append(", minimumOpenDaysError=");
        sbM.append(validationToastConfig2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.minimumHoursForOpenDay);
        dest.writeInt(this.minimumOpenDaysPerWeek);
        this.minimumHoursError.writeToParcel(dest, flags);
        this.minimumOpenDaysError.writeToParcel(dest, flags);
    }
}
