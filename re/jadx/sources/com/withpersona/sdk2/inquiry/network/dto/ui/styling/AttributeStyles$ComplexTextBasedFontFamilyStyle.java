package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$ComplexTextBasedFontFamilyStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$ComplexTextBasedFontFamilyStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$ComplexTextBasedFontFamilyStyle> CREATOR = new Creator();
    public final StyleElements.FontName base;
    public final StyleElements.FontName error;
    public final StyleElements.FontName label;
    public final StyleElements.FontName placeholder;
    public final StyleElements.FontName value;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$ComplexTextBasedFontFamilyStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedFontFamilyStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$ComplexTextBasedFontFamilyStyle(parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.FontName.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.FontName.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedFontFamilyStyle[] newArray(int i2) {
            return new AttributeStyles$ComplexTextBasedFontFamilyStyle[i2];
        }
    }

    public AttributeStyles$ComplexTextBasedFontFamilyStyle(StyleElements.FontName fontName, StyleElements.FontName fontName2, StyleElements.FontName fontName3, StyleElements.FontName fontName4, StyleElements.FontName fontName5) {
        this.base = fontName;
        this.value = fontName2;
        this.placeholder = fontName3;
        this.label = fontName4;
        this.error = fontName5;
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
        StyleElements.FontName fontName2 = this.value;
        if (fontName2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName2.writeToParcel(dest, i2);
        }
        StyleElements.FontName fontName3 = this.placeholder;
        if (fontName3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName3.writeToParcel(dest, i2);
        }
        StyleElements.FontName fontName4 = this.label;
        if (fontName4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName4.writeToParcel(dest, i2);
        }
        StyleElements.FontName fontName5 = this.error;
        if (fontName5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            fontName5.writeToParcel(dest, i2);
        }
    }
}
