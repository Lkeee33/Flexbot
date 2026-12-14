package com.amazon.rabbit.android.securedelivery.performconsentcheck;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent;", "", "<init>", "()V", "InitView", "CheckBoxChecked", "GarageUnlockChanged", "PrimaryButtonClicked", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$CheckBoxChecked;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$GarageUnlockChanged;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$InitView;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$PrimaryButtonClicked;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformConsentCheckEvent {

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$CheckBoxChecked;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent;", "isChecked", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class CheckBoxChecked extends PerformConsentCheckEvent {
        private final boolean isChecked;

        public CheckBoxChecked(boolean z2) {
            super(null);
            this.isChecked = z2;
        }

        public static /* synthetic */ CheckBoxChecked copy$default(CheckBoxChecked checkBoxChecked, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = checkBoxChecked.isChecked;
            }
            return checkBoxChecked.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public final CheckBoxChecked copy(boolean isChecked) {
            return new CheckBoxChecked(isChecked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckBoxChecked) && this.isChecked == ((CheckBoxChecked) other).isChecked;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isChecked);
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("CheckBoxChecked(isChecked=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isChecked);
        }
    }

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$GarageUnlockChanged;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent;", "unlockInProgress", "", "<init>", "(Z)V", "getUnlockInProgress", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GarageUnlockChanged extends PerformConsentCheckEvent {
        private final boolean unlockInProgress;

        public GarageUnlockChanged(boolean z2) {
            super(null);
            this.unlockInProgress = z2;
        }

        public static /* synthetic */ GarageUnlockChanged copy$default(GarageUnlockChanged garageUnlockChanged, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = garageUnlockChanged.unlockInProgress;
            }
            return garageUnlockChanged.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getUnlockInProgress() {
            return this.unlockInProgress;
        }

        public final GarageUnlockChanged copy(boolean unlockInProgress) {
            return new GarageUnlockChanged(unlockInProgress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GarageUnlockChanged) && this.unlockInProgress == ((GarageUnlockChanged) other).unlockInProgress;
        }

        public final boolean getUnlockInProgress() {
            return this.unlockInProgress;
        }

        public int hashCode() {
            return Boolean.hashCode(this.unlockInProgress);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("GarageUnlockChanged(unlockInProgress=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unlockInProgress);
        }
    }

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$InitView;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class InitView extends PerformConsentCheckEvent {
        public static final InitView INSTANCE = new InitView();

        private InitView() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformConsentCheckInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/performconsentcheck/PerformConsentCheckEvent;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PrimaryButtonClicked extends PerformConsentCheckEvent {
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
            super(null);
        }
    }

    private PerformConsentCheckEvent() {
    }

    public /* synthetic */ PerformConsentCheckEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
