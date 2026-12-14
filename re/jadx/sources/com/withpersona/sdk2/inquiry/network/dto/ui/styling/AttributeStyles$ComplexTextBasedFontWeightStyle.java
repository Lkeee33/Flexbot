package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$ComplexTextBasedFontWeightStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$ComplexTextBasedFontWeightStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$ComplexTextBasedFontWeightStyle> CREATOR = new Creator();
    public final StyleElements.FontWeightContainer base;
    public final StyleElements.FontWeightContainer error;
    public final StyleElements.FontWeightContainer label;
    public final StyleElements.FontWeightContainer placeholder;
    public final StyleElements.FontWeightContainer value;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$ComplexTextBasedFontWeightStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedFontWeightStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$ComplexTextBasedFontWeightStyle(parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedFontWeightStyle[] newArray(int i2) {
            return new AttributeStyles$ComplexTextBasedFontWeightStyle[i2];
        }
    }

    public AttributeStyles$ComplexTextBasedFontWeightStyle(StyleElements.FontWeightContainer fontWeightContainer, StyleElements.FontWeightContainer fontWeightContainer2, StyleElements.FontWeightContainer fontWeightContainer3, StyleElements.FontWeightContainer fontWeightContainer4, StyleElements.FontWeightContainer fontWeightContainer5) {
        this.base = fontWeightContainer;
        this.value = fontWeightContainer2;
        this.placeholder = fontWeightContainer3;
        this.label = fontWeightContainer4;
        this.error = fontWeightContainer5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.FontWeightContainer fontWeightContainer = this.base;
        if (fontWeightContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer.writeToParcel(dest, i2);
        }
        StyleElements.FontWeightContainer fontWeightContainer2 = this.value;
        if (fontWeightContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer2.writeToParcel(dest, i2);
        }
        StyleElements.FontWeightContainer fontWeightContainer3 = this.placeholder;
        if (fontWeightContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer3.writeToParcel(dest, i2);
        }
        StyleElements.FontWeightContainer fontWeightContainer4 = this.label;
        if (fontWeightContainer4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer4.writeToParcel(dest, i2);
        }
        StyleElements.FontWeightContainer fontWeightContainer5 = this.error;
        if (fontWeightContainer5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer5.writeToParcel(dest, i2);
        }
    }
}
