package com.amazon.rabbit.android.keyforbusiness.lockbox.genericdialog;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.geofence.statemachineutil.GeofenceMetricsUtility;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import kotlin.Metadata;

/* JADX INFO: compiled from: GenericDialogContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction;", "", GeofenceMetricsUtility.STATUS_DISPLAYED, "PrimaryButtonClicked", "SecondaryButtonClicked", GuidanceActions.DISMISSED, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$Dismissed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$Displayed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$SecondaryButtonClicked;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GenericDialogViewAction {

    /* JADX INFO: compiled from: GenericDialogContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$Dismissed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Dismissed implements GenericDialogViewAction {
        public static final int $stable = 0;
        public static final Dismissed INSTANCE = new Dismissed();

        private Dismissed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Dismissed);
        }

        public int hashCode() {
            return 1289599498;
        }

        public String toString() {
            return GuidanceActions.DISMISSED;
        }
    }

    /* JADX INFO: compiled from: GenericDialogContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$Displayed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Displayed implements GenericDialogViewAction {
        public static final int $stable = 0;
        public static final Displayed INSTANCE = new Displayed();

        private Displayed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Displayed);
        }

        public int hashCode() {
            return 1377727042;
        }

        public String toString() {
            return GeofenceMetricsUtility.STATUS_DISPLAYED;
        }
    }

    /* JADX INFO: compiled from: GenericDialogContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$PrimaryButtonClicked;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryButtonClicked implements GenericDialogViewAction {
        public static final int $stable = 0;
        public static final PrimaryButtonClicked INSTANCE = new PrimaryButtonClicked();

        private PrimaryButtonClicked() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof PrimaryButtonClicked);
        }

        public int hashCode() {
            return 914255282;
        }

        public String toString() {
            return "PrimaryButtonClicked";
        }
    }

    /* JADX INFO: compiled from: GenericDialogContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction$SecondaryButtonClicked;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/genericdialog/GenericDialogViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SecondaryButtonClicked implements GenericDialogViewAction {
        public static final int $stable = 0;
        public static final SecondaryButtonClicked INSTANCE = new SecondaryButtonClicked();

        private SecondaryButtonClicked() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SecondaryButtonClicked);
        }

        public int hashCode() {
            return 266252224;
        }

        public String toString() {
            return "SecondaryButtonClicked";
        }
    }
}
