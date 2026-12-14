package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$InputRadioGroupFontFamilyStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$InputRadioGroupFontFamilyStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$InputRadioGroupFontFamilyStyle> CREATOR = new Creator();
    public final StyleElements.FontName base;
    public final StyleElements.FontName description;
    public final StyleElements.FontName error;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$InputRadioGroupFontFamilyStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$InputRadioGroupFontFamilyStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$InputRadioGroupFontFamilyStyle(parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.FontName.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$InputRadioGroupFontFamilyStyle[] newArray(int i2) {
            return new AttributeStyles$InputRadioGroupFontFamilyStyle[i2];
        }
    }

    public AttributeStyles$InputRadioGroupFontFamilyStyle(StyleElements.FontName fontName, StyleElements.FontName fontName2, StyleElements.FontName fontName3) {
        this.base = fontName;
        this.description = fontName2;
        this.error = fontName3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.FontName fontName = this.base;
        if (fontName == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName.writeToParcel(dest, i2);
        }
        StyleElements.FontName fontName2 = this.description;
        if (fontName2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName2.writeToParcel(dest, i2);
        }
        StyleElements.FontName fontName3 = this.error;
        if (fontName3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName3.writeToParcel(dest, i2);
        }
    }
}
