package com.withpersona.sdk2.inquiry.steps.ui.components.utils;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.nfc.ChipAuthenticationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GovernmentIdNfcDataController.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/utils/GovernmentIdNfcData;", "Landroid/os/Parcelable;", "ui-step-renderer_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GovernmentIdNfcData implements Parcelable {
    public static final Parcelable.Creator<GovernmentIdNfcData> CREATOR = new Creator();
    public final ChipAuthenticationStatus chipAuthenticationStatus;
    public final Uri dg1Uri;
    public final Uri dg2Uri;
    public final Uri sodUri;

    /* JADX INFO: compiled from: GovernmentIdNfcDataController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GovernmentIdNfcData> {
        @Override // android.os.Parcelable.Creator
        public final GovernmentIdNfcData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GovernmentIdNfcData((Uri) parcel.readParcelable(GovernmentIdNfcData.class.getClassLoader()), (Uri) parcel.readParcelable(GovernmentIdNfcData.class.getClassLoader()), (Uri) parcel.readParcelable(GovernmentIdNfcData.class.getClassLoader()), ChipAuthenticationStatus.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final GovernmentIdNfcData[] newArray(int i2) {
            return new GovernmentIdNfcData[i2];
        }
    }

    public GovernmentIdNfcData(Uri uri, Uri uri2, Uri uri3, ChipAuthenticationStatus chipAuthenticationStatus) {
        Intrinsics.checkNotNullParameter(chipAuthenticationStatus, "chipAuthenticationStatus");
        this.dg1Uri = uri;
        this.dg2Uri = uri2;
        this.sodUri = uri3;
        this.chipAuthenticationStatus = chipAuthenticationStatus;
    }

    public static GovernmentIdNfcData copy$default(GovernmentIdNfcData governmentIdNfcData, Uri uri, Uri uri2, Uri uri3, ChipAuthenticationStatus chipAuthenticationStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uri = governmentIdNfcData.dg1Uri;
        }
        if ((i2 & 2) != 0) {
            uri2 = governmentIdNfcData.dg2Uri;
        }
        if ((i2 & 4) != 0) {
            uri3 = governmentIdNfcData.sodUri;
        }
        if ((i2 & 8) != 0) {
            chipAuthenticationStatus = governmentIdNfcData.chipAuthenticationStatus;
        }
        governmentIdNfcData.getClass();
        Intrinsics.checkNotNullParameter(chipAuthenticationStatus, "chipAuthenticationStatus");
        return new GovernmentIdNfcData(uri, uri2, uri3, chipAuthenticationStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GovernmentIdNfcData)) {
            return false;
        }
        GovernmentIdNfcData governmentIdNfcData = (GovernmentIdNfcData) obj;
        return Intrinsics.areEqual(this.dg1Uri, governmentIdNfcData.dg1Uri) && Intrinsics.areEqual(this.dg2Uri, governmentIdNfcData.dg2Uri) && Intrinsics.areEqual(this.sodUri, governmentIdNfcData.sodUri) && this.chipAuthenticationStatus == governmentIdNfcData.chipAuthenticationStatus;
    }

    public final int hashCode() {
        Uri uri = this.dg1Uri;
        int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
        Uri uri2 = this.dg2Uri;
        int iHashCode2 = (iHashCode + (uri2 == null ? 0 : uri2.hashCode())) * 31;
        Uri uri3 = this.sodUri;
        return this.chipAuthenticationStatus.hashCode() + ((iHashCode2 + (uri3 != null ? uri3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GovernmentIdNfcData(dg1Uri=" + this.dg1Uri + ", dg2Uri=" + this.dg2Uri + ", sodUri=" + this.sodUri + ", chipAuthenticationStatus=" + this.chipAuthenticationStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.dg1Uri, i2);
        dest.writeParcelable(this.dg2Uri, i2);
        dest.writeParcelable(this.sodUri, i2);
        dest.writeString(this.chipAuthenticationStatus.name());
    }
}
