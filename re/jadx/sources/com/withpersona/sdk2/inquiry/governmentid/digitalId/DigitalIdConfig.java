package com.withpersona.sdk2.inquiry.governmentid.digitalId;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalIdConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/digitalId/DigitalIdConfig;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DigitalIdConfig implements Parcelable {
    public static final Parcelable.Creator<DigitalIdConfig> CREATOR = new Creator();
    public final ArrayList digitalIdRequests;
    public final String fieldKeyMobileDriversLicense;
    public final String merchantId;
    public final String nonce;

    /* JADX INFO: compiled from: DigitalIdConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DigitalIdConfig> {
        @Override // android.os.Parcelable.Creator
        public final DigitalIdConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(DigitalIdRequest.CREATOR, parcel, arrayList, iM, 1);
            }
            return new DigitalIdConfig(string, string2, string3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final DigitalIdConfig[] newArray(int i2) {
            return new DigitalIdConfig[i2];
        }
    }

    public DigitalIdConfig(String merchantId, String nonce, String fieldKeyMobileDriversLicense, ArrayList digitalIdRequests) {
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(fieldKeyMobileDriversLicense, "fieldKeyMobileDriversLicense");
        Intrinsics.checkNotNullParameter(digitalIdRequests, "digitalIdRequests");
        this.merchantId = merchantId;
        this.nonce = nonce;
        this.fieldKeyMobileDriversLicense = fieldKeyMobileDriversLicense;
        this.digitalIdRequests = digitalIdRequests;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.merchantId);
        dest.writeString(this.nonce);
        dest.writeString(this.fieldKeyMobileDriversLicense);
        ArrayList arrayList = this.digitalIdRequests;
        dest.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((DigitalIdRequest) it.next()).writeToParcel(dest, i2);
        }
    }
}
