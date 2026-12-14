package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$ComplexTextBasedTextColorStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$ComplexTextBasedTextColorStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$ComplexTextBasedTextColorStyle> CREATOR = new Creator();
    public final StyleElements.ComplexElementColor base;
    public final StyleElements.ComplexElementColor error;
    public final StyleElements.ComplexElementColor label;
    public final StyleElements.ComplexElementColor placeholder;
    public final StyleElements.ComplexElementColor value;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$ComplexTextBasedTextColorStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedTextColorStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$ComplexTextBasedTextColorStyle(parcel.readInt() == 0 ? null : StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.ComplexElementColor.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ComplexTextBasedTextColorStyle[] newArray(int i2) {
            return new AttributeStyles$ComplexTextBasedTextColorStyle[i2];
        }
    }

    public AttributeStyles$ComplexTextBasedTextColorStyle(StyleElements.ComplexElementColor complexElementColor, StyleElements.ComplexElementColor complexElementColor2, StyleElements.ComplexElementColor complexElementColor3, StyleElements.ComplexElementColor complexElementColor4, StyleElements.ComplexElementColor complexElementColor5) {
        this.base = complexElementColor;
        this.value = complexElementColor2;
        this.placeholder = complexElementColor3;
        this.label = complexElementColor4;
        this.error = complexElementColor5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.ComplexElementColor complexElementColor = this.base;
        if (complexElementColor == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor.writeToParcel(dest, i2);
        }
        StyleElements.ComplexElementColor complexElementColor2 = this.value;
        if (complexElementColor2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor2.writeToParcel(dest, i2);
        }
        StyleElements.ComplexElementColor complexElementColor3 = this.placeholder;
        if (complexElementColor3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor3.writeToParcel(dest, i2);
        }
        StyleElements.ComplexElementColor complexElementColor4 = this.label;
        if (complexElementColor4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor4.writeToParcel(dest, i2);
        }
        StyleElements.ComplexElementColor complexElementColor5 = this.error;
        if (complexElementColor5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            complexElementColor5.writeToParcel(dest, i2);
        }
    }
}
