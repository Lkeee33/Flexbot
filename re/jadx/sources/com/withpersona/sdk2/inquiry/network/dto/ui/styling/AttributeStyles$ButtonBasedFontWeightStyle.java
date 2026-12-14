package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$ButtonBasedFontWeightStyle", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$ButtonBasedFontWeightStyle implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$ButtonBasedFontWeightStyle> CREATOR = new Creator();
    public final StyleElements.FontWeightContainer base;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$ButtonBasedFontWeightStyle> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ButtonBasedFontWeightStyle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$ButtonBasedFontWeightStyle(parcel.readInt() == 0 ? null : StyleElements.FontWeightContainer.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$ButtonBasedFontWeightStyle[] newArray(int i2) {
            return new AttributeStyles$ButtonBasedFontWeightStyle[i2];
        }
    }

    public AttributeStyles$ButtonBasedFontWeightStyle(StyleElements.FontWeightContainer fontWeightContainer) {
        this.base = fontWeightContainer;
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
    }
}
