package com.withpersona.sdk2.inquiry.network.dto;

import a.G$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquirySessionData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/InquirySessionDataWrapper;", "Landroid/os/Parcelable;", "network-inquiry_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InquirySessionDataWrapper implements Parcelable {
    public static final Parcelable.Creator<InquirySessionDataWrapper> CREATOR = new Creator();
    public final String accessToken;
    public final InquirySessionData inquirySessionData;
    public final String trackingEventsUrl;

    /* JADX INFO: compiled from: InquirySessionData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InquirySessionDataWrapper> {
        @Override // android.os.Parcelable.Creator
        public final InquirySessionDataWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InquirySessionDataWrapper(parcel.readString(), InquirySessionData.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final InquirySessionDataWrapper[] newArray(int i2) {
            return new InquirySessionDataWrapper[i2];
        }
    }

    public InquirySessionDataWrapper(String accessToken, InquirySessionData inquirySessionData, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(inquirySessionData, "inquirySessionData");
        this.accessToken = accessToken;
        this.inquirySessionData = inquirySessionData;
        this.trackingEventsUrl = str;
    }

    public static InquirySessionDataWrapper copy$default(InquirySessionDataWrapper inquirySessionDataWrapper, String accessToken, InquirySessionData inquirySessionData, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            accessToken = inquirySessionDataWrapper.accessToken;
        }
        if ((i2 & 2) != 0) {
            inquirySessionData = inquirySessionDataWrapper.inquirySessionData;
        }
        if ((i2 & 4) != 0) {
            str = inquirySessionDataWrapper.trackingEventsUrl;
        }
        inquirySessionDataWrapper.getClass();
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(inquirySessionData, "inquirySessionData");
        return new InquirySessionDataWrapper(accessToken, inquirySessionData, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InquirySessionDataWrapper)) {
            return false;
        }
        InquirySessionDataWrapper inquirySessionDataWrapper = (InquirySessionDataWrapper) obj;
        return Intrinsics.areEqual(this.accessToken, inquirySessionDataWrapper.accessToken) && Intrinsics.areEqual(this.inquirySessionData, inquirySessionDataWrapper.inquirySessionData) && Intrinsics.areEqual(this.trackingEventsUrl, inquirySessionDataWrapper.trackingEventsUrl);
    }

    public final int hashCode() {
        int iHashCode = (this.inquirySessionData.hashCode() + (this.accessToken.hashCode() * 31)) * 31;
        String str = this.trackingEventsUrl;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InquirySessionDataWrapper(accessToken=");
        sb.append(this.accessToken);
        sb.append(", inquirySessionData=");
        sb.append(this.inquirySessionData);
        sb.append(", trackingEventsUrl=");
        return G$$ExternalSyntheticOutline0.m(sb, this.trackingEventsUrl, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.accessToken);
        this.inquirySessionData.writeToParcel(dest, i2);
        dest.writeString(this.trackingEventsUrl);
    }
}
