package com.withpersona.sdk2.inquiry.types.collected_data;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.io.File;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepData.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/SelfieCapture;", "Landroid/os/Parcelable;", "CaptureMethod", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelfieCapture implements Parcelable {
    public static final Parcelable.Creator<SelfieCapture> CREATOR = new Creator();
    public final CaptureMethod captureMethod;
    public final File data;

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/withpersona/sdk2/inquiry/types/collected_data/SelfieCapture$CaptureMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Manual", "Auto", "inquiry-types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CaptureMethod {
        Manual,
        Auto;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CaptureMethod> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StepData.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelfieCapture> {
        @Override // android.os.Parcelable.Creator
        public final SelfieCapture createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SelfieCapture(CaptureMethod.valueOf(parcel.readString()), (File) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        public final SelfieCapture[] newArray(int i2) {
            return new SelfieCapture[i2];
        }
    }

    public SelfieCapture(CaptureMethod captureMethod, File data) {
        Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
        Intrinsics.checkNotNullParameter(data, "data");
        this.captureMethod = captureMethod;
        this.data = data;
    }

    public static SelfieCapture copy$default(SelfieCapture selfieCapture, CaptureMethod captureMethod, File data, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            captureMethod = selfieCapture.captureMethod;
        }
        if ((i2 & 2) != 0) {
            data = selfieCapture.data;
        }
        selfieCapture.getClass();
        Intrinsics.checkNotNullParameter(captureMethod, "captureMethod");
        Intrinsics.checkNotNullParameter(data, "data");
        return new SelfieCapture(captureMethod, data);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfieCapture)) {
            return false;
        }
        SelfieCapture selfieCapture = (SelfieCapture) obj;
        return this.captureMethod == selfieCapture.captureMethod && Intrinsics.areEqual(this.data, selfieCapture.data);
    }

    public final int hashCode() {
        return this.data.hashCode() + (this.captureMethod.hashCode() * 31);
    }

    public final String toString() {
        return "SelfieCapture(captureMethod=" + this.captureMethod + ", data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.captureMethod.name());
        dest.writeSerializable(this.data);
    }
}
