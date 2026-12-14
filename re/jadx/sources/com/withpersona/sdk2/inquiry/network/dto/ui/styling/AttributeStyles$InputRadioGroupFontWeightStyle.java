package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$InputRadioGroupFontWeightStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$InputRadioGroupFontWeightStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$InputRadioGroupFontWeightStyle> CREATOR = new Creator();
    public final StyleElements.FontWeightContainer base;
    public final StyleElements.FontWeightContainer description;
    public final StyleElements.FontWeightContainer error;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$InputRadioGroupFontWeightStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$InputRadioGroupFontWeightStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$InputRadioGroupFontWeightStyle(parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$InputRadioGroupFontWeightStyle[] newArray(int i2) {
            return new AttributeStyles$InputRadioGroupFontWeightStyle[i2];
        }
    }

    public AttributeStyles$InputRadioGroupFontWeightStyle(StyleElements.FontWeightContainer fontWeightContainer, StyleElements.FontWeightContainer fontWeightContainer2, StyleElements.FontWeightContainer fontWeightContainer3) {
        this.base = fontWeightContainer;
        this.description = fontWeightContainer2;
        this.error = fontWeightContainer3;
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
        StyleElements.FontWeightContainer fontWeightContainer2 = this.description;
        if (fontWeightContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer2.writeToParcel(dest, i2);
        }
        StyleElements.FontWeightContainer fontWeightContainer3 = this.error;
        if (fontWeightContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontWeightContainer3.writeToParcel(dest, i2);
        }
    }
}
