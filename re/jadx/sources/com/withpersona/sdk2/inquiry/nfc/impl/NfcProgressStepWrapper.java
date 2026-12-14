package com.withpersona.sdk2.inquiry.nfc.impl;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.shared.ui.progessbar.Pi2ProgressStepsView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NfcReaderViewModel.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/nfc/impl/NfcProgressStepWrapper;", "Landroid/os/Parcelable;", "nfc-impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NfcProgressStepWrapper implements Parcelable {
    public static final Parcelable.Creator<NfcProgressStepWrapper> CREATOR = new Creator();
    public final NfcScanProgress key;
    public final Pi2ProgressStepsView.ProgressStepStatus progressStepStatus;

    /* JADX INFO: compiled from: NfcReaderViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<NfcProgressStepWrapper> {
        @Override // android.os.Parcelable.Creator
        public final NfcProgressStepWrapper createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NfcProgressStepWrapper(NfcScanProgress.valueOf(parcel.readString()), Pi2ProgressStepsView.ProgressStepStatus.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final NfcProgressStepWrapper[] newArray(int i2) {
            return new NfcProgressStepWrapper[i2];
        }
    }

    public NfcProgressStepWrapper(NfcScanProgress key, Pi2ProgressStepsView.ProgressStepStatus progressStepStatus) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(progressStepStatus, "progressStepStatus");
        this.key = key;
        this.progressStepStatus = progressStepStatus;
    }

    public static NfcProgressStepWrapper copy$default(NfcProgressStepWrapper nfcProgressStepWrapper, NfcScanProgress key, Pi2ProgressStepsView.ProgressStepStatus progressStepStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            key = nfcProgressStepWrapper.key;
        }
        if ((i2 & 2) != 0) {
            progressStepStatus = nfcProgressStepWrapper.progressStepStatus;
        }
        nfcProgressStepWrapper.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(progressStepStatus, "progressStepStatus");
        return new NfcProgressStepWrapper(key, progressStepStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NfcProgressStepWrapper)) {
            return false;
        }
        NfcProgressStepWrapper nfcProgressStepWrapper = (NfcProgressStepWrapper) obj;
        return this.key == nfcProgressStepWrapper.key && this.progressStepStatus == nfcProgressStepWrapper.progressStepStatus;
    }

    public final int hashCode() {
        return this.progressStepStatus.hashCode() + (this.key.hashCode() * 31);
    }

    public final String toString() {
        return "NfcProgressStepWrapper(key=" + this.key + ", progressStepStatus=" + this.progressStepStatus + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.key.name());
        dest.writeString(this.progressStepStatus.name());
    }
}
