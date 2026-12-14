package com.withpersona.sdk2.inquiry.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.gateway.EesSyncManager$$ExternalSyntheticLambda0;
import com.withpersona.sdk2.inquiry.FieldMapping;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InquiryFieldMappings.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/internal/InquiryFieldMappings;", "Landroid/os/Parcelable;", "inquiry-dynamic-feature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InquiryFieldMappings implements Parcelable {
    public static final Parcelable.Creator<InquiryFieldMappings> CREATOR = new Creator();
    public final List<FieldMapping> fieldMappings;

    /* JADX INFO: compiled from: InquiryFieldMappings.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<InquiryFieldMappings> {
        @Override // android.os.Parcelable.Creator
        public final InquiryFieldMappings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = EesSyncManager$$ExternalSyntheticLambda0.m(FieldMapping.CREATOR, parcel, arrayList, iM, 1);
            }
            return new InquiryFieldMappings(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final InquiryFieldMappings[] newArray(int i2) {
            return new InquiryFieldMappings[i2];
        }
    }

    public InquiryFieldMappings(List<FieldMapping> fieldMappings) {
        Intrinsics.checkNotNullParameter(fieldMappings, "fieldMappings");
        this.fieldMappings = fieldMappings;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.fieldMappings, dest);
        while (itM.hasNext()) {
            ((FieldMapping) itM.next()).writeToParcel(dest, i2);
        }
    }
}
