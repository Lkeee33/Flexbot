package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$RemoteImageFillColorStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$RemoteImageFillColorStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$RemoteImageFillColorStyle> CREATOR = new Creator();
    public final StyleElements.SimpleElementColor background;
    public final StyleElements.SimpleElementColor fill;
    public final StyleElements.SimpleElementColor highlight;
    public final StyleElements.SimpleElementColor originalBackground;
    public final StyleElements.SimpleElementColor originalFill;
    public final StyleElements.SimpleElementColor originalHighlight;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$RemoteImageFillColorStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$RemoteImageFillColorStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$RemoteImageFillColorStyle(parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? StyleElements.SimpleElementColor.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$RemoteImageFillColorStyle[] newArray(int i2) {
            return new AttributeStyles$RemoteImageFillColorStyle[i2];
        }
    }

    public AttributeStyles$RemoteImageFillColorStyle(StyleElements.SimpleElementColor simpleElementColor, StyleElements.SimpleElementColor simpleElementColor2, StyleElements.SimpleElementColor simpleElementColor3, StyleElements.SimpleElementColor simpleElementColor4, StyleElements.SimpleElementColor simpleElementColor5, StyleElements.SimpleElementColor simpleElementColor6) {
        this.fill = simpleElementColor;
        this.highlight = simpleElementColor2;
        this.background = simpleElementColor3;
        this.originalFill = simpleElementColor4;
        this.originalHighlight = simpleElementColor5;
        this.originalBackground = simpleElementColor6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        StyleElements.SimpleElementColor simpleElementColor = this.fill;
        if (simpleElementColor == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor2 = this.highlight;
        if (simpleElementColor2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor2.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor3 = this.background;
        if (simpleElementColor3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor3.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor4 = this.originalFill;
        if (simpleElementColor4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor4.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor5 = this.originalHighlight;
        if (simpleElementColor5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor5.writeToParcel(dest, i2);
        }
        StyleElements.SimpleElementColor simpleElementColor6 = this.originalBackground;
        if (simpleElementColor6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            simpleElementColor6.writeToParcel(dest, i2);
        }
    }
}
