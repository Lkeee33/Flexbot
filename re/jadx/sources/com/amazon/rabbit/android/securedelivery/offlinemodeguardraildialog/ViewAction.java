package com.amazon.rabbit.android.securedelivery.offlinemodeguardraildialog;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/ViewAction;", "", "<init>", "()V", "GoToSettings", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/ViewAction$GoToSettings;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewAction {

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/ViewAction$GoToSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/ViewAction;", "isAirplaneModeOn", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GoToSettings extends ViewAction {
        private final boolean isAirplaneModeOn;

        public GoToSettings(boolean z2) {
            super(null);
            this.isAirplaneModeOn = z2;
        }

        public static /* synthetic */ GoToSettings copy$default(GoToSettings goToSettings, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = goToSettings.isAirplaneModeOn;
            }
            return goToSettings.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsAirplaneModeOn() {
            return this.isAirplaneModeOn;
        }

        public final GoToSettings copy(boolean isAirplaneModeOn) {
            return new GoToSettings(isAirplaneModeOn);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoToSettings) && this.isAirplaneModeOn == ((GoToSettings) other).isAirplaneModeOn;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAirplaneModeOn);
        }

        public final boolean isAirplaneModeOn() {
            return this.isAirplaneModeOn;
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("GoToSettings(isAirplaneModeOn=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAirplaneModeOn);
        }
    }

    private ViewAction() {
    }

    public /* synthetic */ ViewAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
