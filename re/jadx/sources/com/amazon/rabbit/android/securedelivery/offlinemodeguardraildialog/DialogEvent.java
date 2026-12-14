package com.amazon.rabbit.android.securedelivery.offlinemodeguardraildialog;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "", "<init>", "()V", "DialogDisplayed", "DialogGoToSettingsButtonClicked", "DialogDismissedButtonClicked", "NavigatedToDeviceSettings", "NavigatedToWirelessSettings", "NavigatedToConnectivitySettings", "NavigatedToAirplaneModeSettings", "DialogDismissed", "ReactiveParametersNotReceived", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDismissed;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDismissedButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDisplayed;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogGoToSettingsButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToAirplaneModeSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToConnectivitySettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToDeviceSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToWirelessSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$ReactiveParametersNotReceived;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DialogEvent {

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDismissed;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DialogDismissed extends DialogEvent {
        public static final DialogDismissed INSTANCE = new DialogDismissed();

        private DialogDismissed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DialogDismissed);
        }

        public int hashCode() {
            return -1575688867;
        }

        public String toString() {
            return "DialogDismissed";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDismissedButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DialogDismissedButtonClicked extends DialogEvent {
        public static final DialogDismissedButtonClicked INSTANCE = new DialogDismissedButtonClicked();

        private DialogDismissedButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DialogDismissedButtonClicked);
        }

        public int hashCode() {
            return 2133495352;
        }

        public String toString() {
            return "DialogDismissedButtonClicked";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogDisplayed;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DialogDisplayed extends DialogEvent {
        public static final DialogDisplayed INSTANCE = new DialogDisplayed();

        private DialogDisplayed() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DialogDisplayed);
        }

        public int hashCode() {
            return -1487561323;
        }

        public String toString() {
            return "DialogDisplayed";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$DialogGoToSettingsButtonClicked;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class DialogGoToSettingsButtonClicked extends DialogEvent {
        public static final DialogGoToSettingsButtonClicked INSTANCE = new DialogGoToSettingsButtonClicked();

        private DialogGoToSettingsButtonClicked() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DialogGoToSettingsButtonClicked);
        }

        public int hashCode() {
            return 519410723;
        }

        public String toString() {
            return "DialogGoToSettingsButtonClicked";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToAirplaneModeSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigatedToAirplaneModeSettings extends DialogEvent {
        public static final NavigatedToAirplaneModeSettings INSTANCE = new NavigatedToAirplaneModeSettings();

        private NavigatedToAirplaneModeSettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigatedToAirplaneModeSettings);
        }

        public int hashCode() {
            return 1772064898;
        }

        public String toString() {
            return "NavigatedToAirplaneModeSettings";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToConnectivitySettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigatedToConnectivitySettings extends DialogEvent {
        public static final NavigatedToConnectivitySettings INSTANCE = new NavigatedToConnectivitySettings();

        private NavigatedToConnectivitySettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigatedToConnectivitySettings);
        }

        public int hashCode() {
            return 2101732388;
        }

        public String toString() {
            return "NavigatedToConnectivitySettings";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToDeviceSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigatedToDeviceSettings extends DialogEvent {
        public static final NavigatedToDeviceSettings INSTANCE = new NavigatedToDeviceSettings();

        private NavigatedToDeviceSettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigatedToDeviceSettings);
        }

        public int hashCode() {
            return -829083325;
        }

        public String toString() {
            return "NavigatedToDeviceSettings";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$NavigatedToWirelessSettings;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NavigatedToWirelessSettings extends DialogEvent {
        public static final NavigatedToWirelessSettings INSTANCE = new NavigatedToWirelessSettings();

        private NavigatedToWirelessSettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NavigatedToWirelessSettings);
        }

        public int hashCode() {
            return -510832629;
        }

        public String toString() {
            return "NavigatedToWirelessSettings";
        }
    }

    /* JADX INFO: compiled from: OfflineModeGuardrailDialogInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent$ReactiveParametersNotReceived;", "Lcom/amazon/rabbit/android/securedelivery/offlinemodeguardraildialog/DialogEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReactiveParametersNotReceived extends DialogEvent {
        public static final ReactiveParametersNotReceived INSTANCE = new ReactiveParametersNotReceived();

        private ReactiveParametersNotReceived() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ReactiveParametersNotReceived);
        }

        public int hashCode() {
            return 1520897069;
        }

        public String toString() {
            return "ReactiveParametersNotReceived";
        }
    }

    private DialogEvent() {
    }

    public /* synthetic */ DialogEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
