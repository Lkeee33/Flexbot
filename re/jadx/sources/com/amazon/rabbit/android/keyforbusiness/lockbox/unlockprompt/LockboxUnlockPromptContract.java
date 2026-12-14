package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockprompt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.LockboxDeliveryBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxUnlockPromptContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract;", "Landroid/os/Parcelable;", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;)V", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "getIngressPoint", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "IngressPoint", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxUnlockPromptContract implements Parcelable {
    private final IngressPoint ingressPoint;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;
    public static final Parcelable.Creator<LockboxUnlockPromptContract> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LockboxUnlockPromptContract.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LockboxUnlockPromptContract> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LockboxUnlockPromptContract createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LockboxUnlockPromptContract(LockboxDeliveryBundle.CREATOR.createFromParcel(parcel), IngressPoint.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LockboxUnlockPromptContract[] newArray(int i2) {
            return new LockboxUnlockPromptContract[i2];
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptContract.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/LockboxUnlockPromptContract$IngressPoint;", "", "metricAttributeValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetricAttributeValue", "()Ljava/lang/String;", "UNLOCK_INFORMATION", "KEY_RETURN", "KEY_RETURN_ON_FAILED_DELIVERY", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum IngressPoint {
        UNLOCK_INFORMATION("unlock_information"),
        KEY_RETURN("key_return"),
        KEY_RETURN_ON_FAILED_DELIVERY("key_return_on_failed_delivery");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String metricAttributeValue;

        IngressPoint(String str) {
            this.metricAttributeValue = str;
        }

        public static EnumEntries<IngressPoint> getEntries() {
            return $ENTRIES;
        }

        public final String getMetricAttributeValue() {
            return this.metricAttributeValue;
        }
    }

    public LockboxUnlockPromptContract(LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
        this.ingressPoint = ingressPoint;
    }

    public static /* synthetic */ LockboxUnlockPromptContract copy$default(LockboxUnlockPromptContract lockboxUnlockPromptContract, LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockboxDeliveryBundle = lockboxUnlockPromptContract.lockboxDeliveryBundle;
        }
        if ((i2 & 2) != 0) {
            ingressPoint = lockboxUnlockPromptContract.ingressPoint;
        }
        return lockboxUnlockPromptContract.copy(lockboxDeliveryBundle, ingressPoint);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final LockboxUnlockPromptContract copy(LockboxDeliveryBundle lockboxDeliveryBundle, IngressPoint ingressPoint) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        return new LockboxUnlockPromptContract(lockboxDeliveryBundle, ingressPoint);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxUnlockPromptContract)) {
            return false;
        }
        LockboxUnlockPromptContract lockboxUnlockPromptContract = (LockboxUnlockPromptContract) other;
        return Intrinsics.areEqual(this.lockboxDeliveryBundle, lockboxUnlockPromptContract.lockboxDeliveryBundle) && this.ingressPoint == lockboxUnlockPromptContract.ingressPoint;
    }

    public final IngressPoint getIngressPoint() {
        return this.ingressPoint;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public int hashCode() {
        return this.ingressPoint.hashCode() + (this.lockboxDeliveryBundle.hashCode() * 31);
    }

    public String toString() {
        return "LockboxUnlockPromptContract(lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + ", ingressPoint=" + this.ingressPoint + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.lockboxDeliveryBundle.writeToParcel(dest, flags);
        dest.writeString(this.ingressPoint.name());
    }
}
