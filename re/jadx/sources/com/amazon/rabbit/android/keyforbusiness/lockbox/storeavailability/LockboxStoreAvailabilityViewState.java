package com.amazon.rabbit.android.keyforbusiness.lockbox.storeavailability;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxStoreAvailabilityContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/storeavailability/LockboxStoreAvailabilityViewState;", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/storeavailability/LockboxStoreAvailabilityViewState$StoreAddress;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/storeavailability/LockboxStoreAvailabilityViewState$StoreAddress;)V", "getAddress", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/storeavailability/LockboxStoreAvailabilityViewState$StoreAddress;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreAddress", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxStoreAvailabilityViewState {
    public static final int $stable = 8;
    private final StoreAddress address;

    /* JADX INFO: compiled from: LockboxStoreAvailabilityContract.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/storeavailability/LockboxStoreAvailabilityViewState$StoreAddress;", "", "name", "", "addressLines", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getAddressLines", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StoreAddress {
        public static final int $stable = 8;
        private final List<String> addressLines;
        private final String name;

        public StoreAddress(String str, List<String> addressLines) {
            Intrinsics.checkNotNullParameter(addressLines, "addressLines");
            this.name = str;
            this.addressLines = addressLines;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ StoreAddress copy$default(StoreAddress storeAddress, String str, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = storeAddress.name;
            }
            if ((i2 & 2) != 0) {
                list = storeAddress.addressLines;
            }
            return storeAddress.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final List<String> component2() {
            return this.addressLines;
        }

        public final StoreAddress copy(String name, List<String> addressLines) {
            Intrinsics.checkNotNullParameter(addressLines, "addressLines");
            return new StoreAddress(name, addressLines);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreAddress)) {
                return false;
            }
            StoreAddress storeAddress = (StoreAddress) other;
            return Intrinsics.areEqual(this.name, storeAddress.name) && Intrinsics.areEqual(this.addressLines, storeAddress.addressLines);
        }

        public final List<String> getAddressLines() {
            return this.addressLines;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            String str = this.name;
            return this.addressLines.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public String toString() {
            return FragmentTransaction$$ExternalSyntheticOutline0.m("StoreAddress(name=", this.name, ", addressLines=", CrashDetailKeys.CLOSED_PARENTHESIS, this.addressLines);
        }
    }

    public LockboxStoreAvailabilityViewState(StoreAddress address) {
        Intrinsics.checkNotNullParameter(address, "address");
        this.address = address;
    }

    public static /* synthetic */ LockboxStoreAvailabilityViewState copy$default(LockboxStoreAvailabilityViewState lockboxStoreAvailabilityViewState, StoreAddress storeAddress, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            storeAddress = lockboxStoreAvailabilityViewState.address;
        }
        return lockboxStoreAvailabilityViewState.copy(storeAddress);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoreAddress getAddress() {
        return this.address;
    }

    public final LockboxStoreAvailabilityViewState copy(StoreAddress address) {
        Intrinsics.checkNotNullParameter(address, "address");
        return new LockboxStoreAvailabilityViewState(address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockboxStoreAvailabilityViewState) && Intrinsics.areEqual(this.address, ((LockboxStoreAvailabilityViewState) other).address);
    }

    public final StoreAddress getAddress() {
        return this.address;
    }

    public int hashCode() {
        return this.address.hashCode();
    }

    public String toString() {
        return "LockboxStoreAvailabilityViewState(address=" + this.address + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
