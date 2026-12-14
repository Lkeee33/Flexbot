package com.withpersona.sdk2.inquiry.governmentid.digitalId;

import android.os.Parcel;
import android.os.Parcelable;
import com.scandit.djinni.ext.ResultOrError$$ExternalSyntheticLambda4;
import com.withpersona.sdk2.inquiry.governmentid.network.IdClass;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DigitalIdConfig.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/governmentid/digitalId/DigitalIdRequest;", "Landroid/os/Parcelable;", "government-id_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DigitalIdRequest implements Parcelable {
    public static final Parcelable.Creator<DigitalIdRequest> CREATOR = new Creator();
    public final Map<String, Integer> elementToStoreLength;
    public final IdClass idType;
    public final String minAge;

    /* JADX INFO: compiled from: DigitalIdConfig.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DigitalIdRequest> {
        @Override // android.os.Parcelable.Creator
        public final DigitalIdRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            IdClass idClassValueOf = IdClass.valueOf(parcel.readString());
            String string = parcel.readString();
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
            }
            return new DigitalIdRequest(idClassValueOf, string, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final DigitalIdRequest[] newArray(int i2) {
            return new DigitalIdRequest[i2];
        }
    }

    public DigitalIdRequest(IdClass idType, String minAge, Map<String, Integer> elementToStoreLength) {
        Intrinsics.checkNotNullParameter(idType, "idType");
        Intrinsics.checkNotNullParameter(minAge, "minAge");
        Intrinsics.checkNotNullParameter(elementToStoreLength, "elementToStoreLength");
        this.idType = idType;
        this.minAge = minAge;
        this.elementToStoreLength = elementToStoreLength;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.idType.name());
        dest.writeString(this.minAge);
        Iterator itM = ResultOrError$$ExternalSyntheticLambda4.m(dest, this.elementToStoreLength);
        while (itM.hasNext()) {
            Map.Entry entry = (Map.Entry) itM.next();
            dest.writeString((String) entry.getKey());
            dest.writeInt(((Number) entry.getValue()).intValue());
        }
    }
}
