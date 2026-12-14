package com.amazon.rabbit.android.workflows.delivery;

import a.Q$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeliveryBoxOutput.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/workflows/delivery/DeliveryBoxOutput;", "Landroid/os/Parcelable;", "lockerId", "", FeedbackDaoConstants.COL_ACCESS_CODE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLockerId", "()Ljava/lang/String;", "getAccessCode", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeliveryBoxOutput implements Parcelable {
    public static final int $stable = 0;
    private final String accessCode;
    private final String lockerId;
    public static final Parcelable.Creator<DeliveryBoxOutput> CREATOR = new Parcelable.Creator<DeliveryBoxOutput>() { // from class: com.amazon.rabbit.android.workflows.delivery.DeliveryBoxOutput$special$$inlined$createParcel$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeliveryBoxOutput createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new DeliveryBoxOutput(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeliveryBoxOutput[] newArray(int size) {
            return new DeliveryBoxOutput[size];
        }
    };

    /* JADX WARN: Illegal instructions before constructor call */
    public DeliveryBoxOutput(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        this(string, string2 != null ? string2 : "");
    }

    public DeliveryBoxOutput(String lockerId, String accessCode) {
        Intrinsics.checkNotNullParameter(lockerId, "lockerId");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        this.lockerId = lockerId;
        this.accessCode = accessCode;
    }

    public static /* synthetic */ DeliveryBoxOutput copy$default(DeliveryBoxOutput deliveryBoxOutput, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deliveryBoxOutput.lockerId;
        }
        if ((i2 & 2) != 0) {
            str2 = deliveryBoxOutput.accessCode;
        }
        return deliveryBoxOutput.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLockerId() {
        return this.lockerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessCode() {
        return this.accessCode;
    }

    public final DeliveryBoxOutput copy(String lockerId, String accessCode) {
        Intrinsics.checkNotNullParameter(lockerId, "lockerId");
        Intrinsics.checkNotNullParameter(accessCode, "accessCode");
        return new DeliveryBoxOutput(lockerId, accessCode);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryBoxOutput)) {
            return false;
        }
        DeliveryBoxOutput deliveryBoxOutput = (DeliveryBoxOutput) other;
        return Intrinsics.areEqual(this.lockerId, deliveryBoxOutput.lockerId) && Intrinsics.areEqual(this.accessCode, deliveryBoxOutput.accessCode);
    }

    public final String getAccessCode() {
        return this.accessCode;
    }

    public final String getLockerId() {
        return this.lockerId;
    }

    public int hashCode() {
        return this.accessCode.hashCode() + (this.lockerId.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("DeliveryBoxOutput(lockerId=", this.lockerId, ", accessCode=", this.accessCode, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.lockerId);
        parcel.writeString(this.accessCode);
    }
}
