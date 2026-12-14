package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockfailure;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction;", "", "TryAgain", "ViewInstructions", "ContactStoreOwner", "GoBack", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$ContactStoreOwner;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$GoBack;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$TryAgain;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$ViewInstructions;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LockboxUnlockFailureViewAction {

    /* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$ContactStoreOwner;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ContactStoreOwner implements LockboxUnlockFailureViewAction {
        public static final int $stable = 0;
        public static final ContactStoreOwner INSTANCE = new ContactStoreOwner();

        private ContactStoreOwner() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ContactStoreOwner);
        }

        public int hashCode() {
            return 1640969449;
        }

        public String toString() {
            return "ContactStoreOwner";
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$GoBack;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class GoBack implements LockboxUnlockFailureViewAction {
        public static final int $stable = 0;
        public static final GoBack INSTANCE = new GoBack();

        private GoBack() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof GoBack);
        }

        public int hashCode() {
            return -1099238408;
        }

        public String toString() {
            return "GoBack";
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$TryAgain;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TryAgain implements LockboxUnlockFailureViewAction {
        public static final int $stable = 0;
        public static final TryAgain INSTANCE = new TryAgain();

        private TryAgain() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof TryAgain);
        }

        public int hashCode() {
            return 1288249902;
        }

        public String toString() {
            return "TryAgain";
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction$ViewInstructions;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ViewInstructions implements LockboxUnlockFailureViewAction {
        public static final int $stable = 0;
        public static final ViewInstructions INSTANCE = new ViewInstructions();

        private ViewInstructions() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ViewInstructions);
        }

        public int hashCode() {
            return 1071075251;
        }

        public String toString() {
            return "ViewInstructions";
        }
    }
}
