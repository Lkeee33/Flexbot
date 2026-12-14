package com.amazon.rabbit.android.presentation.delivery.deliverybox;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: EnterDeliveryBoxInfoInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoViewState;", "", "<init>", "()V", "Initial", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoViewState$Initial;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EnterDeliveryBoxInfoViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: EnterDeliveryBoxInfoInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000bJ\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoViewState$Initial;", "Lcom/amazon/rabbit/android/presentation/delivery/deliverybox/EnterDeliveryBoxInfoViewState;", "requireLockerId", "", "requireAccessCode", "<init>", "(ZZ)V", "getRequireLockerId$app_StandaloneDefaultPermProdRelease", "()Z", "getRequireAccessCode$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initial extends EnterDeliveryBoxInfoViewState {
        public static final int $stable = 0;
        private final boolean requireAccessCode;
        private final boolean requireLockerId;

        public Initial(boolean z2, boolean z3) {
            super(null);
            this.requireLockerId = z2;
            this.requireAccessCode = z3;
        }

        public static /* synthetic */ Initial copy$default(Initial initial, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = initial.requireLockerId;
            }
            if ((i2 & 2) != 0) {
                z3 = initial.requireAccessCode;
            }
            return initial.copy(z2, z3);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final boolean getRequireLockerId() {
            return this.requireLockerId;
        }

        /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final boolean getRequireAccessCode() {
            return this.requireAccessCode;
        }

        public final Initial copy(boolean requireLockerId, boolean requireAccessCode) {
            return new Initial(requireLockerId, requireAccessCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Initial)) {
                return false;
            }
            Initial initial = (Initial) other;
            return this.requireLockerId == initial.requireLockerId && this.requireAccessCode == initial.requireAccessCode;
        }

        public final boolean getRequireAccessCode$app_StandaloneDefaultPermProdRelease() {
            return this.requireAccessCode;
        }

        public final boolean getRequireLockerId$app_StandaloneDefaultPermProdRelease() {
            return this.requireLockerId;
        }

        public int hashCode() {
            return Boolean.hashCode(this.requireAccessCode) + (Boolean.hashCode(this.requireLockerId) * 31);
        }

        public String toString() {
            return LMSigParameters$1$$ExternalSyntheticOutline0.m("Initial(requireLockerId=", ", requireAccessCode=", CrashDetailKeys.CLOSED_PARENTHESIS, this.requireLockerId, this.requireAccessCode);
        }
    }

    private EnterDeliveryBoxInfoViewState() {
    }

    public /* synthetic */ EnterDeliveryBoxInfoViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
