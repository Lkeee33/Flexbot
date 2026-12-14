package com.amazon.rabbit.android.keyforbusiness.lockbox.common;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.bundles.AddressBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxDeliveryBundle.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JC\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u0005¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "Landroid/os/Parcelable;", "lockbox", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/Lockbox;", "addressBundle", "Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;", QueryValidator.TR_ID_PARAM, "", "", "stopId", "substopKey", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/Lockbox;Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getLockbox", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/Lockbox;", "getAddressBundle$annotations", "()V", "getAddressBundle", "()Lcom/amazon/lastmile/itinerary/models/bundles/AddressBundle;", "getTransportRequestIds", "()Ljava/util/List;", "getStopId", "()Ljava/lang/String;", "getSubstopKey", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxDeliveryBundle implements Parcelable {
    private final AddressBundle addressBundle;
    private final Lockbox lockbox;
    private final String stopId;
    private final String substopKey;
    private final List<String> transportRequestIds;
    public static final Parcelable.Creator<LockboxDeliveryBundle> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LockboxDeliveryBundle.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LockboxDeliveryBundle> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LockboxDeliveryBundle createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LockboxDeliveryBundle(parcel.readInt() == 0 ? null : Lockbox.CREATOR.createFromParcel(parcel), AddressBundleParceler.INSTANCE.m16800create(parcel), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LockboxDeliveryBundle[] newArray(int i2) {
            return new LockboxDeliveryBundle[i2];
        }
    }

    public LockboxDeliveryBundle(Lockbox lockbox, AddressBundle addressBundle, List<String> transportRequestIds, String stopId, String substopKey) {
        Intrinsics.checkNotNullParameter(addressBundle, "addressBundle");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        this.lockbox = lockbox;
        this.addressBundle = addressBundle;
        this.transportRequestIds = transportRequestIds;
        this.stopId = stopId;
        this.substopKey = substopKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockboxDeliveryBundle copy$default(LockboxDeliveryBundle lockboxDeliveryBundle, Lockbox lockbox, AddressBundle addressBundle, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockbox = lockboxDeliveryBundle.lockbox;
        }
        if ((i2 & 2) != 0) {
            addressBundle = lockboxDeliveryBundle.addressBundle;
        }
        if ((i2 & 4) != 0) {
            list = lockboxDeliveryBundle.transportRequestIds;
        }
        if ((i2 & 8) != 0) {
            str = lockboxDeliveryBundle.stopId;
        }
        if ((i2 & 16) != 0) {
            str2 = lockboxDeliveryBundle.substopKey;
        }
        String str3 = str2;
        List list2 = list;
        return lockboxDeliveryBundle.copy(lockbox, addressBundle, list2, str, str3);
    }

    public static /* synthetic */ void getAddressBundle$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Lockbox getLockbox() {
        return this.lockbox;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AddressBundle getAddressBundle() {
        return this.addressBundle;
    }

    public final List<String> component3() {
        return this.transportRequestIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final LockboxDeliveryBundle copy(Lockbox lockbox, AddressBundle addressBundle, List<String> transportRequestIds, String stopId, String substopKey) {
        Intrinsics.checkNotNullParameter(addressBundle, "addressBundle");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        return new LockboxDeliveryBundle(lockbox, addressBundle, transportRequestIds, stopId, substopKey);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxDeliveryBundle)) {
            return false;
        }
        LockboxDeliveryBundle lockboxDeliveryBundle = (LockboxDeliveryBundle) other;
        return Intrinsics.areEqual(this.lockbox, lockboxDeliveryBundle.lockbox) && Intrinsics.areEqual(this.addressBundle, lockboxDeliveryBundle.addressBundle) && Intrinsics.areEqual(this.transportRequestIds, lockboxDeliveryBundle.transportRequestIds) && Intrinsics.areEqual(this.stopId, lockboxDeliveryBundle.stopId) && Intrinsics.areEqual(this.substopKey, lockboxDeliveryBundle.substopKey);
    }

    public final AddressBundle getAddressBundle() {
        return this.addressBundle;
    }

    public final Lockbox getLockbox() {
        return this.lockbox;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public int hashCode() {
        Lockbox lockbox = this.lockbox;
        return this.substopKey.hashCode() + c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((this.addressBundle.hashCode() + ((lockbox == null ? 0 : lockbox.hashCode()) * 31)) * 31, 31, this.transportRequestIds), 31, this.stopId);
    }

    public String toString() {
        Lockbox lockbox = this.lockbox;
        AddressBundle addressBundle = this.addressBundle;
        List<String> list = this.transportRequestIds;
        String str = this.stopId;
        String str2 = this.substopKey;
        StringBuilder sb = new StringBuilder("LockboxDeliveryBundle(lockbox=");
        sb.append(lockbox);
        sb.append(", addressBundle=");
        sb.append(addressBundle);
        sb.append(", transportRequestIds=");
        LinearGradient$$ExternalSyntheticOutline0.m(", stopId=", str, ", substopKey=", sb, list);
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Lockbox lockbox = this.lockbox;
        if (lockbox == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            lockbox.writeToParcel(dest, flags);
        }
        AddressBundleParceler.INSTANCE.write(this.addressBundle, dest, flags);
        dest.writeStringList(this.transportRequestIds);
        dest.writeString(this.stopId);
        dest.writeString(this.substopKey);
    }
}
