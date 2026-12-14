package com.amazon.rabbit.android.securedelivery.performconsentcheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState;", "", "<init>", "()V", "Empty", "Setup", "UpdatePrimaryButtonEnableStatus", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$Setup;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$UpdatePrimaryButtonEnableStatus;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformConsentCheckViewState {

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$Empty;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Empty extends PerformConsentCheckViewState {
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$Setup;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState;", "contract", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckContract;", "primaryButton", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;", "banner", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckContract;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;)V", "getContract", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckContract;", "getPrimaryButton", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;", "getBanner", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Setup extends PerformConsentCheckViewState {
        private final PerformConsentCheckNotification banner;
        private final PerformConsentCheckContract contract;
        private final PrimaryButtonState primaryButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Setup(PerformConsentCheckContract contract, PrimaryButtonState primaryButton, PerformConsentCheckNotification performConsentCheckNotification) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
            this.contract = contract;
            this.primaryButton = primaryButton;
            this.banner = performConsentCheckNotification;
        }

        public static /* synthetic */ Setup copy$default(Setup setup, PerformConsentCheckContract performConsentCheckContract, PrimaryButtonState primaryButtonState, PerformConsentCheckNotification performConsentCheckNotification, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                performConsentCheckContract = setup.contract;
            }
            if ((i2 & 2) != 0) {
                primaryButtonState = setup.primaryButton;
            }
            if ((i2 & 4) != 0) {
                performConsentCheckNotification = setup.banner;
            }
            return setup.copy(performConsentCheckContract, primaryButtonState, performConsentCheckNotification);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PerformConsentCheckContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PrimaryButtonState getPrimaryButton() {
            return this.primaryButton;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PerformConsentCheckNotification getBanner() {
            return this.banner;
        }

        public final Setup copy(PerformConsentCheckContract contract, PrimaryButtonState primaryButton, PerformConsentCheckNotification banner) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
            return new Setup(contract, primaryButton, banner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Setup)) {
                return false;
            }
            Setup setup = (Setup) other;
            return Intrinsics.areEqual(this.contract, setup.contract) && Intrinsics.areEqual(this.primaryButton, setup.primaryButton) && Intrinsics.areEqual(this.banner, setup.banner);
        }

        public final PerformConsentCheckNotification getBanner() {
            return this.banner;
        }

        public final PerformConsentCheckContract getContract() {
            return this.contract;
        }

        public final PrimaryButtonState getPrimaryButton() {
            return this.primaryButton;
        }

        public int hashCode() {
            int iHashCode = (this.primaryButton.hashCode() + (this.contract.hashCode() * 31)) * 31;
            PerformConsentCheckNotification performConsentCheckNotification = this.banner;
            return iHashCode + (performConsentCheckNotification == null ? 0 : performConsentCheckNotification.hashCode());
        }

        public String toString() {
            return "Setup(contract=" + this.contract + ", primaryButton=" + this.primaryButton + ", banner=" + this.banner + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState$UpdatePrimaryButtonEnableStatus;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckViewState;", "type", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckActionType;", "primaryButton", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;", "banner", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", "<init>", "(Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckActionType;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;)V", "getType", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckActionType;", "getPrimaryButton", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PrimaryButtonState;", "getBanner", "()Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckNotification;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdatePrimaryButtonEnableStatus extends PerformConsentCheckViewState {
        private final PerformConsentCheckNotification banner;
        private final PrimaryButtonState primaryButton;
        private final PerformConsentCheckActionType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdatePrimaryButtonEnableStatus(PerformConsentCheckActionType type, PrimaryButtonState primaryButton, PerformConsentCheckNotification performConsentCheckNotification) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
            this.type = type;
            this.primaryButton = primaryButton;
            this.banner = performConsentCheckNotification;
        }

        public static /* synthetic */ UpdatePrimaryButtonEnableStatus copy$default(UpdatePrimaryButtonEnableStatus updatePrimaryButtonEnableStatus, PerformConsentCheckActionType performConsentCheckActionType, PrimaryButtonState primaryButtonState, PerformConsentCheckNotification performConsentCheckNotification, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                performConsentCheckActionType = updatePrimaryButtonEnableStatus.type;
            }
            if ((i2 & 2) != 0) {
                primaryButtonState = updatePrimaryButtonEnableStatus.primaryButton;
            }
            if ((i2 & 4) != 0) {
                performConsentCheckNotification = updatePrimaryButtonEnableStatus.banner;
            }
            return updatePrimaryButtonEnableStatus.copy(performConsentCheckActionType, primaryButtonState, performConsentCheckNotification);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PerformConsentCheckActionType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PrimaryButtonState getPrimaryButton() {
            return this.primaryButton;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final PerformConsentCheckNotification getBanner() {
            return this.banner;
        }

        public final UpdatePrimaryButtonEnableStatus copy(PerformConsentCheckActionType type, PrimaryButtonState primaryButton, PerformConsentCheckNotification banner) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(primaryButton, "primaryButton");
            return new UpdatePrimaryButtonEnableStatus(type, primaryButton, banner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatePrimaryButtonEnableStatus)) {
                return false;
            }
            UpdatePrimaryButtonEnableStatus updatePrimaryButtonEnableStatus = (UpdatePrimaryButtonEnableStatus) other;
            return this.type == updatePrimaryButtonEnableStatus.type && Intrinsics.areEqual(this.primaryButton, updatePrimaryButtonEnableStatus.primaryButton) && Intrinsics.areEqual(this.banner, updatePrimaryButtonEnableStatus.banner);
        }

        public final PerformConsentCheckNotification getBanner() {
            return this.banner;
        }

        public final PrimaryButtonState getPrimaryButton() {
            return this.primaryButton;
        }

        public final PerformConsentCheckActionType getType() {
            return this.type;
        }

        public int hashCode() {
            int iHashCode = (this.primaryButton.hashCode() + (this.type.hashCode() * 31)) * 31;
            PerformConsentCheckNotification performConsentCheckNotification = this.banner;
            return iHashCode + (performConsentCheckNotification == null ? 0 : performConsentCheckNotification.hashCode());
        }

        public String toString() {
            return "UpdatePrimaryButtonEnableStatus(type=" + this.type + ", primaryButton=" + this.primaryButton + ", banner=" + this.banner + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PerformConsentCheckViewState() {
    }

    public /* synthetic */ PerformConsentCheckViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
