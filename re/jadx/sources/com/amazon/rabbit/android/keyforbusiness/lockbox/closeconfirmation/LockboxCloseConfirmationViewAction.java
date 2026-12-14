package com.amazon.rabbit.android.keyforbusiness.lockbox.closeconfirmation;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockboxCloseConfirmationContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/closeconfirmation/LockboxCloseConfirmationViewAction;", "", "LockboxClosed", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/closeconfirmation/LockboxCloseConfirmationViewAction$LockboxClosed;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LockboxCloseConfirmationViewAction {

    /* JADX INFO: compiled from: LockboxCloseConfirmationContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/closeconfirmation/LockboxCloseConfirmationViewAction$LockboxClosed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/closeconfirmation/LockboxCloseConfirmationViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LockboxClosed implements LockboxCloseConfirmationViewAction {
        public static final int $stable = 0;
        public static final LockboxClosed INSTANCE = new LockboxClosed();

        private LockboxClosed() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LockboxClosed);
        }

        public int hashCode() {
            return 409465411;
        }

        public String toString() {
            return "LockboxClosed";
        }
    }
}
