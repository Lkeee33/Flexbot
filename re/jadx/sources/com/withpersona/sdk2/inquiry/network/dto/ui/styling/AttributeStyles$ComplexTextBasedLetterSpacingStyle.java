package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$ComplexTextBasedLetterSpacingStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$ComplexTextBasedLetterSpacingStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$ComplexTextBasedLetterSpacingStyle> CREATOR = new Creator();
    public final StyleElements.Measurement base;
    public final StyleElements.Measurement error;
    public final StyleElements.Measurement label;
    public final StyleElements.Measurement placeholder;
    public final StyleElements.Measurement value;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$ComplexTextBasedLetterSpacingStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedLetterSpacingStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$ComplexTextBasedLetterSpacingStyle(parcel.readInt() == 0 ? null : StyleElements.Measurement.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.Measurement.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.Measurement.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.Measurement.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.Measurement.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedLetterSpacingStyle[] newArray(int i2) {
            return new AttributeStyles$ComplexTextBasedLetterSpacingStyle[i2];
        }
    }

    public AttributeStyles$ComplexTextBasedLetterSpacingStyle(StyleElements.Measurement measurement, StyleElements.Measurement measurement2, StyleElements.Measurement measurement3, StyleElements.Measurement measurement4, StyleElements.Measurement measurement5) {
        this.base = measurement;
        this.value = measurement2;
        this.placeholder = measurement3;
        this.label = measurement4;
        this.error = measurement5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.Measurement measurement = this.base;
        if (measurement == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement.writeToParcel(dest, i2);
        }
        StyleElements.Measurement measurement2 = this.value;
        if (measurement2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement2.writeToParcel(dest, i2);
        }
        StyleElements.Measurement measurement3 = this.placeholder;
        if (measurement3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement3.writeToParcel(dest, i2);
        }
        StyleElements.Measurement measurement4 = this.label;
        if (measurement4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement4.writeToParcel(dest, i2);
        }
        StyleElements.Measurement measurement5 = this.error;
        if (measurement5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            measurement5.writeToParcel(dest, i2);
        }
    }
}
