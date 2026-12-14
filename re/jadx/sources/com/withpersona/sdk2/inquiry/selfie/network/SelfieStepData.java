package com.withpersona.sdk2.inquiry.selfie.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.withpersona.sdk2.inquiry.selfie.Selfie;
import com.withpersona.sdk2.inquiry.shared.data_collection.StepData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfieStepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/selfie/network/SelfieStepData;", "Lcom/withpersona/sdk2/inquiry/shared/data_collection/StepData;", "selfie_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelfieStepData implements StepData {
    public static final Parcelable.Creator<SelfieStepData> CREATOR = new Creator();
    public final Selfie centerCapture;
    public final Selfie downCapture;
    public final Selfie leftCapture;
    public final Selfie rightCapture;
    public final String stepName;
    public final Selfie upCapture;

    /* JADX INFO: compiled from: SelfieStepData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelfieStepData> {
        @Override // android.os.Parcelable.Creator
        public final SelfieStepData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelfieStepData(parcel.readString(), (Selfie) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (Selfie) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (Selfie) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (Selfie) parcel.readParcelable(SelfieStepData.class.getClassLoader()), (Selfie) parcel.readParcelable(SelfieStepData.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final SelfieStepData[] newArray(int i2) {
            return new SelfieStepData[i2];
        }
    }

    public SelfieStepData(String stepName, Selfie selfie, Selfie selfie2, Selfie selfie3, Selfie selfie4, Selfie selfie5) {
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.stepName = stepName;
        this.centerCapture = selfie;
        this.leftCapture = selfie2;
        this.rightCapture = selfie3;
        this.upCapture = selfie4;
        this.downCapture = selfie5;
    }

    public static SelfieStepData copy$default(SelfieStepData selfieStepData, String stepName, Selfie selfie, Selfie selfie2, Selfie selfie3, Selfie selfie4, Selfie selfie5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stepName = selfieStepData.stepName;
        }
        if ((i2 & 2) != 0) {
            selfie = selfieStepData.centerCapture;
        }
        if ((i2 & 4) != 0) {
            selfie2 = selfieStepData.leftCapture;
        }
        if ((i2 & 8) != 0) {
            selfie3 = selfieStepData.rightCapture;
        }
        if ((i2 & 16) != 0) {
            selfie4 = selfieStepData.upCapture;
        }
        if ((i2 & 32) != 0) {
            selfie5 = selfieStepData.downCapture;
        }
        Selfie selfie6 = selfie5;
        selfieStepData.getClass();
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        Selfie selfie7 = selfie4;
        Selfie selfie8 = selfie2;
        return new SelfieStepData(stepName, selfie, selfie8, selfie3, selfie7, selfie6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfieStepData)) {
            return false;
        }
        SelfieStepData selfieStepData = (SelfieStepData) obj;
        return Intrinsics.areEqual(this.stepName, selfieStepData.stepName) && Intrinsics.areEqual(this.centerCapture, selfieStepData.centerCapture) && Intrinsics.areEqual(this.leftCapture, selfieStepData.leftCapture) && Intrinsics.areEqual(this.rightCapture, selfieStepData.rightCapture) && Intrinsics.areEqual(this.upCapture, selfieStepData.upCapture) && Intrinsics.areEqual(this.downCapture, selfieStepData.downCapture);
    }

    public final int hashCode() {
        int iHashCode = this.stepName.hashCode() * 31;
        Selfie selfie = this.centerCapture;
        int iHashCode2 = (iHashCode + (selfie == null ? 0 : selfie.hashCode())) * 31;
        Selfie selfie2 = this.leftCapture;
        int iHashCode3 = (iHashCode2 + (selfie2 == null ? 0 : selfie2.hashCode())) * 31;
        Selfie selfie3 = this.rightCapture;
        int iHashCode4 = (iHashCode3 + (selfie3 == null ? 0 : selfie3.hashCode())) * 31;
        Selfie selfie4 = this.upCapture;
        int iHashCode5 = (iHashCode4 + (selfie4 == null ? 0 : selfie4.hashCode())) * 31;
        Selfie selfie5 = this.downCapture;
        return iHashCode5 + (selfie5 != null ? selfie5.hashCode() : 0);
    }

    public final String toString() {
        return "SelfieStepData(stepName=" + this.stepName + ", centerCapture=" + this.centerCapture + ", leftCapture=" + this.leftCapture + ", rightCapture=" + this.rightCapture + ", upCapture=" + this.upCapture + ", downCapture=" + this.downCapture + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.stepName);
        dest.writeParcelable(this.centerCapture, i2);
        dest.writeParcelable(this.leftCapture, i2);
        dest.writeParcelable(this.rightCapture, i2);
        dest.writeParcelable(this.upCapture, i2);
        dest.writeParcelable(this.downCapture, i2);
    }
}
