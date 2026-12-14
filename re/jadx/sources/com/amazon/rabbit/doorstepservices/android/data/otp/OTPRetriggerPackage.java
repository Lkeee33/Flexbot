package com.amazon.rabbit.doorstepservices.android.data.otp;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.pickup.fsm.FSMConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OTPRetriggerPackage.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/otp/OTPRetriggerPackage;", "Landroid/os/Parcelable;", "trackingId", "", FSMConstants.ORDER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTrackingId", "()Ljava/lang/String;", "getOrderId", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OTPRetriggerPackage implements Parcelable {
    public static final Parcelable.Creator<OTPRetriggerPackage> CREATOR = new Creator();
    private final String orderId;
    private final String trackingId;

    /* JADX INFO: compiled from: OTPRetriggerPackage.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OTPRetriggerPackage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPRetriggerPackage createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OTPRetriggerPackage(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPRetriggerPackage[] newArray(int i2) {
            return new OTPRetriggerPackage[i2];
        }
    }

    public OTPRetriggerPackage(String trackingId, String str) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        this.trackingId = trackingId;
        this.orderId = str;
    }

    public static /* synthetic */ OTPRetriggerPackage copy$default(OTPRetriggerPackage oTPRetriggerPackage, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = oTPRetriggerPackage.trackingId;
        }
        if ((i2 & 2) != 0) {
            str2 = oTPRetriggerPackage.orderId;
        }
        return oTPRetriggerPackage.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrackingId() {
        return this.trackingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final OTPRetriggerPackage copy(String trackingId, String orderId) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        return new OTPRetriggerPackage(trackingId, orderId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTPRetriggerPackage)) {
            return false;
        }
        OTPRetriggerPackage oTPRetriggerPackage = (OTPRetriggerPackage) other;
        return Intrinsics.areEqual(this.trackingId, oTPRetriggerPackage.trackingId) && Intrinsics.areEqual(this.orderId, oTPRetriggerPackage.orderId);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getTrackingId() {
        return this.trackingId;
    }

    public int hashCode() {
        int iHashCode = this.trackingId.hashCode() * 31;
        String str = this.orderId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("OTPRetriggerPackage(trackingId=", this.trackingId, ", orderId=", this.orderId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.trackingId);
        dest.writeString(this.orderId);
    }
}
