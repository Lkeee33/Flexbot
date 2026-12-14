package com.amazon.rabbit.android.securedelivery.buildlockactiondata;

import com.amazon.lastmile.itinerary.models.Address;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BuildLockActionDataTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÀ\u0003¢\u0006\u0002\b\nJ\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/buildlockactiondata/LockActionAddressBundle;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/lastmile/itinerary/models/Address;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Address;", "<init>", "(Lcom/amazon/lastmile/itinerary/models/Address;)V", "getAddress$RabbitAndroidSecureDelivery_release", "()Lcom/amazon/lastmile/itinerary/models/Address;", "component1", "component1$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockActionAddressBundle {
    private final Address address;

    /* JADX WARN: Multi-variable type inference failed */
    public LockActionAddressBundle() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LockActionAddressBundle(Address address) {
        this.address = address;
    }

    public /* synthetic */ LockActionAddressBundle(Address address, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : address);
    }

    public static /* synthetic */ LockActionAddressBundle copy$default(LockActionAddressBundle lockActionAddressBundle, Address address, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            address = lockActionAddressBundle.address;
        }
        return lockActionAddressBundle.copy(address);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final LockActionAddressBundle copy(Address address) {
        return new LockActionAddressBundle(address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockActionAddressBundle) && Intrinsics.areEqual(this.address, ((LockActionAddressBundle) other).address);
    }

    public final Address getAddress$RabbitAndroidSecureDelivery_release() {
        return this.address;
    }

    public int hashCode() {
        Address address = this.address;
        if (address == null) {
            return 0;
        }
        return address.hashCode();
    }

    public String toString() {
        return "LockActionAddressBundle(address=" + this.address + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
