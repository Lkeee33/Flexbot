package com.withpersona.sdk2.inquiry.network.dto.ui.styling;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributeStyles.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/withpersona/sdk2/inquiry/network/dto/ui/styling/AttributeStyles$JpMyNumberNfcScanTextStyles", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AttributeStyles$JpMyNumberNfcScanTextStyles implements Parcelable {
    public static final Parcelable.Creator<AttributeStyles$JpMyNumberNfcScanTextStyles> CREATOR = new Creator();
    public final AttributeStyles$JpMyNumberNfcScanTextStylesContainer base;
    public final AttributeStyles$JpMyNumberNfcScanTextStylesContainer errorLabel;
    public final AttributeStyles$JpMyNumberNfcScanTextStylesContainer errorModal;

    /* JADX INFO: compiled from: AttributeStyles.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AttributeStyles$JpMyNumberNfcScanTextStyles> {
        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$JpMyNumberNfcScanTextStyles createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AttributeStyles$JpMyNumberNfcScanTextStyles(parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanTextStylesContainer.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : AttributeStyles$JpMyNumberNfcScanTextStylesContainer.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AttributeStyles$JpMyNumberNfcScanTextStylesContainer.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final AttributeStyles$JpMyNumberNfcScanTextStyles[] newArray(int i2) {
            return new AttributeStyles$JpMyNumberNfcScanTextStyles[i2];
        }
    }

    public AttributeStyles$JpMyNumberNfcScanTextStyles(AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer, AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer2, AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer3) {
        this.base = attributeStyles$JpMyNumberNfcScanTextStylesContainer;
        this.errorLabel = attributeStyles$JpMyNumberNfcScanTextStylesContainer2;
        this.errorModal = attributeStyles$JpMyNumberNfcScanTextStylesContainer3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer = this.base;
        if (attributeStyles$JpMyNumberNfcScanTextStylesContainer == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$JpMyNumberNfcScanTextStylesContainer.writeToParcel(dest, i2);
        }
        AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer2 = this.errorLabel;
        if (attributeStyles$JpMyNumberNfcScanTextStylesContainer2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$JpMyNumberNfcScanTextStylesContainer2.writeToParcel(dest, i2);
        }
        AttributeStyles$JpMyNumberNfcScanTextStylesContainer attributeStyles$JpMyNumberNfcScanTextStylesContainer3 = this.errorModal;
        if (attributeStyles$JpMyNumberNfcScanTextStylesContainer3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            attributeStyles$JpMyNumberNfcScanTextStylesContainer3.writeToParcel(dest, i2);
        }
    }
}
