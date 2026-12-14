package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$JpMyNumberNfcScanButtonStyles", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$JpMyNumberNfcScanButtonStyles implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$JpMyNumberNfcScanButtonStyles> CREATOR = new Creator();
    public final AttributeStyles$JpMyNumberNfcScanButtonStylesContainer base;
    public final AttributeStyles$JpMyNumberNfcScanButtonStylesContainer errorModal;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$JpMyNumberNfcScanButtonStyles> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$JpMyNumberNfcScanButtonStyles createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$JpMyNumberNfcScanButtonStyles(parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanButtonStylesContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AttributeStyles$JpMyNumberNfcScanButtonStylesContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$JpMyNumberNfcScanButtonStyles[] newArray(int i2) {
            return new AttributeStyles$JpMyNumberNfcScanButtonStyles[i2];
        }
    }

    public AttributeStyles$JpMyNumberNfcScanButtonStyles(AttributeStyles$JpMyNumberNfcScanButtonStylesContainer attributeStyles$JpMyNumberNfcScanButtonStylesContainer, AttributeStyles$JpMyNumberNfcScanButtonStylesContainer attributeStyles$JpMyNumberNfcScanButtonStylesContainer2) {
        this.base = attributeStyles$JpMyNumberNfcScanButtonStylesContainer;
        this.errorModal = attributeStyles$JpMyNumberNfcScanButtonStylesContainer2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AttributeStyles$JpMyNumberNfcScanButtonStylesContainer attributeStyles$JpMyNumberNfcScanButtonStylesContainer = this.base;
        if (attributeStyles$JpMyNumberNfcScanButtonStylesContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$JpMyNumberNfcScanButtonStylesContainer.writeToParcel(dest, i2);
        }
        AttributeStyles$JpMyNumberNfcScanButtonStylesContainer attributeStyles$JpMyNumberNfcScanButtonStylesContainer2 = this.errorModal;
        if (attributeStyles$JpMyNumberNfcScanButtonStylesContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$JpMyNumberNfcScanButtonStylesContainer2.writeToParcel(dest, i2);
        }
    }
}
