package com.amazon.rabbit.doorstepservices.android.data.otp.ondemandotp.model;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TRData.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/TRData;", "Landroid/os/Parcelable;", "trId", "", "scannableId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTrId", "()Ljava/lang/String;", "getScannableId", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TRData implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String scannableId;
    private final String trId;

    /* JADX INFO: renamed from: com.amazon.rabbit.doorstepservices.android.data.otp.ondemandotp.model.TRData$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TRData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/TRData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/TRData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/TRData;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<TRData> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TRData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string == null) {
                throw new IllegalArgumentException("trId cannot be null");
            }
            String string2 = parcel.readString();
            if (string2 != null) {
                return new TRData(string, string2);
            }
            throw new IllegalArgumentException("scannableId cannot be null");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TRData[] newArray(int size) {
            return new TRData[size];
        }
    }

    public TRData(String trId, String scannableId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.trId = trId;
        this.scannableId = scannableId;
    }

    public static /* synthetic */ TRData copy$default(TRData tRData, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = tRData.trId;
        }
        if ((i2 & 2) != 0) {
            str2 = tRData.scannableId;
        }
        return tRData.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    public final TRData copy(String trId, String scannableId) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new TRData(trId, scannableId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TRData)) {
            return false;
        }
        TRData tRData = (TRData) other;
        return Intrinsics.areEqual(this.trId, tRData.trId) && Intrinsics.areEqual(this.scannableId, tRData.scannableId);
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getTrId() {
        return this.trId;
    }

    public int hashCode() {
        return this.scannableId.hashCode() + (this.trId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("TRData(trId=", this.trId, ", scannableId=", this.scannableId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.trId);
        parcel.writeString(this.scannableId);
    }
}
