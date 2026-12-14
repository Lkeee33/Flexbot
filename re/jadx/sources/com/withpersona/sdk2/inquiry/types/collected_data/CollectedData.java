package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.driversafety.enforcement.models.EnforcementSummary$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: CollectedData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/CollectedData;", "Ljava/io/Closeable;", "Landroid/os/Parcelable;", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CollectedData implements Closeable, Parcelable {
    public static final Parcelable.Creator<CollectedData> CREATOR = new Creator();
    public final List<StepData> stepData;

    /* JADX INFO: compiled from: CollectedData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CollectedData> {
        @Override // android.os.Parcelable.Creator
        public final CollectedData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iM = 0;
            while (iM != i2) {
                iM = LMSigParameters$1$$ExternalSyntheticOutline0.m(CollectedData.class, parcel, arrayList, iM, 1);
            }
            return new CollectedData(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final CollectedData[] newArray(int i2) {
            return new CollectedData[i2];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CollectedData(List<? extends StepData> stepData) {
        Intrinsics.checkNotNullParameter(stepData, "stepData");
        this.stepData = stepData;
    }

    public static CollectedData copy$default(CollectedData collectedData, List stepData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stepData = collectedData.stepData;
        }
        collectedData.getClass();
        Intrinsics.checkNotNullParameter(stepData, "stepData");
        return new CollectedData(stepData);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator<T> it = this.stepData.iterator();
        while (it.hasNext()) {
            ((StepData) it.next()).close();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CollectedData) && Intrinsics.areEqual(this.stepData, ((CollectedData) obj).stepData);
    }

    public final int hashCode() {
        return this.stepData.hashCode();
    }

    public final String toString() {
        return j$a$$ExternalSyntheticOutline1.m("CollectedData(stepData=", CrashDetailKeys.CLOSED_PARENTHESIS, this.stepData);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Iterator itM = EnforcementSummary$$ExternalSyntheticOutline0.m(this.stepData, dest);
        while (itM.hasNext()) {
            dest.writeParcelable((Parcelable) itM.next(), i2);
        }
    }
}
