package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockprompt.overlay;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction;", "", "UnlockSucceeded", "UnlockFailed", "NfcDisabled", "InitialisationFailed", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$InitialisationFailed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$NfcDisabled;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$UnlockFailed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$UnlockSucceeded;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LockboxUnlockPromptOverlayViewAction {

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$InitialisationFailed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InitialisationFailed implements LockboxUnlockPromptOverlayViewAction {
        public static final int $stable = 0;
        private final String reason;

        public InitialisationFailed(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public static /* synthetic */ InitialisationFailed copy$default(InitialisationFailed initialisationFailed, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = initialisationFailed.reason;
            }
            return initialisationFailed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final InitialisationFailed copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new InitialisationFailed(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InitialisationFailed) && Intrinsics.areEqual(this.reason, ((InitialisationFailed) other).reason);
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("InitialisationFailed(reason=", this.reason, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$NfcDisabled;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NfcDisabled implements LockboxUnlockPromptOverlayViewAction {
        public static final int $stable = 0;
        public static final NfcDisabled INSTANCE = new NfcDisabled();

        private NfcDisabled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof NfcDisabled);
        }

        public int hashCode() {
            return 1950466660;
        }

        public String toString() {
            return "NfcDisabled";
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$UnlockFailed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction;", "recoverable", "", "<init>", "(Z)V", "getRecoverable", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UnlockFailed implements LockboxUnlockPromptOverlayViewAction {
        public static final int $stable = 0;
        private final boolean recoverable;

        public UnlockFailed(boolean z2) {
            this.recoverable = z2;
        }

        public static /* synthetic */ UnlockFailed copy$default(UnlockFailed unlockFailed, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = unlockFailed.recoverable;
            }
            return unlockFailed.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public final UnlockFailed copy(boolean recoverable) {
            return new UnlockFailed(recoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnlockFailed) && this.recoverable == ((UnlockFailed) other).recoverable;
        }

        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.recoverable);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("UnlockFailed(recoverable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.recoverable);
        }
    }

    /* JADX INFO: compiled from: LockboxUnlockPromptOverlayContract.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction$UnlockSucceeded;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockprompt/overlay/LockboxUnlockPromptOverlayViewAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UnlockSucceeded implements LockboxUnlockPromptOverlayViewAction {
        public static final int $stable = 0;
        public static final UnlockSucceeded INSTANCE = new UnlockSucceeded();

        private UnlockSucceeded() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof UnlockSucceeded);
        }

        public int hashCode() {
            return -344035814;
        }

        public String toString() {
            return "UnlockSucceeded";
        }
    }
}
