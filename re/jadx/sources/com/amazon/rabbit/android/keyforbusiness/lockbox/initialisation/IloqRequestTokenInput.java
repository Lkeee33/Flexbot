package com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.itinerary.models.bundles.AddressBundle;
import com.amazon.rabbit.android.keyforbusiness.common.utils.AddressBundleExtensionsKt;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.LockboxDeliveryBundle;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IloqTokenManagementRepository.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqRequestTokenInput;", "", "lockboxDeliveryBundle", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;)V", "getLockboxDeliveryBundle", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/common/LockboxDeliveryBundle;", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "getAccessPointId", "()Ljava/lang/String;", "unlockPlaceId", "getUnlockPlaceId", "stopId", "getStopId", "uniqueIds", "", "getUniqueIds", "()Ljava/util/Set;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IloqRequestTokenInput {
    public static final int $stable = 8;
    private final String accessPointId;
    private final LockboxDeliveryBundle lockboxDeliveryBundle;
    private final String unlockPlaceId;

    public IloqRequestTokenInput(LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        this.lockboxDeliveryBundle = lockboxDeliveryBundle;
        if (lockboxDeliveryBundle.getLockbox() == null) {
            throw new IllegalArgumentException("lockbox in LockboxDeliveryBundle was null");
        }
        this.accessPointId = lockboxDeliveryBundle.getLockbox().getId();
        AddressBundle addressBundle = lockboxDeliveryBundle.getAddressBundle();
        String unlockPlaceId = AddressBundleExtensionsKt.getUnlockPlaceId(addressBundle);
        if (unlockPlaceId == null) {
            throw new IllegalArgumentException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Could not find a place ID for unlock for address ", addressBundle.getAddress().getId()).toString());
        }
        this.unlockPlaceId = unlockPlaceId;
    }

    public static /* synthetic */ IloqRequestTokenInput copy$default(IloqRequestTokenInput iloqRequestTokenInput, LockboxDeliveryBundle lockboxDeliveryBundle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            lockboxDeliveryBundle = iloqRequestTokenInput.lockboxDeliveryBundle;
        }
        return iloqRequestTokenInput.copy(lockboxDeliveryBundle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final IloqRequestTokenInput copy(LockboxDeliveryBundle lockboxDeliveryBundle) {
        Intrinsics.checkNotNullParameter(lockboxDeliveryBundle, "lockboxDeliveryBundle");
        return new IloqRequestTokenInput(lockboxDeliveryBundle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IloqRequestTokenInput) && Intrinsics.areEqual(this.lockboxDeliveryBundle, ((IloqRequestTokenInput) other).lockboxDeliveryBundle);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final LockboxDeliveryBundle getLockboxDeliveryBundle() {
        return this.lockboxDeliveryBundle;
    }

    public final String getStopId() {
        return this.lockboxDeliveryBundle.getStopId();
    }

    public final Set<String> getUniqueIds() {
        return CollectionsKt___CollectionsKt.toSet(this.lockboxDeliveryBundle.getTransportRequestIds());
    }

    public final String getUnlockPlaceId() {
        return this.unlockPlaceId;
    }

    public int hashCode() {
        return this.lockboxDeliveryBundle.hashCode();
    }

    public String toString() {
        return "IloqRequestTokenInput(lockboxDeliveryBundle=" + this.lockboxDeliveryBundle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
