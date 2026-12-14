package com.amazon.rabbit.android.keyforbusiness.lockbox.unlockfailure;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureOutput;", "", "action", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureOutput$Action;", "ownerInfo", "", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureOutput$Action;Ljava/lang/String;)V", "getAction", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureOutput$Action;", "getOwnerInfo", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", JsonDocumentFields.ACTION, "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxUnlockFailureOutput {
    public static final int $stable = 0;
    private final Action action;
    private final String ownerInfo;

    /* JADX INFO: compiled from: LockboxUnlockFailureContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/unlockfailure/LockboxUnlockFailureOutput$Action;", "", "<init>", "(Ljava/lang/String;I)V", "TRY_AGAIN", "CONTACT_STORE_OWNER", "VIEW_INSTRUCTIONS", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Action {
        TRY_AGAIN,
        CONTACT_STORE_OWNER,
        VIEW_INSTRUCTIONS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    public LockboxUnlockFailureOutput(Action action, String ownerInfo) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(ownerInfo, "ownerInfo");
        this.action = action;
        this.ownerInfo = ownerInfo;
    }

    public /* synthetic */ LockboxUnlockFailureOutput(Action action, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(action, (i2 & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ LockboxUnlockFailureOutput copy$default(LockboxUnlockFailureOutput lockboxUnlockFailureOutput, Action action, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            action = lockboxUnlockFailureOutput.action;
        }
        if ((i2 & 2) != 0) {
            str = lockboxUnlockFailureOutput.ownerInfo;
        }
        return lockboxUnlockFailureOutput.copy(action, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwnerInfo() {
        return this.ownerInfo;
    }

    public final LockboxUnlockFailureOutput copy(Action action, String ownerInfo) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(ownerInfo, "ownerInfo");
        return new LockboxUnlockFailureOutput(action, ownerInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxUnlockFailureOutput)) {
            return false;
        }
        LockboxUnlockFailureOutput lockboxUnlockFailureOutput = (LockboxUnlockFailureOutput) other;
        return this.action == lockboxUnlockFailureOutput.action && Intrinsics.areEqual(this.ownerInfo, lockboxUnlockFailureOutput.ownerInfo);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getOwnerInfo() {
        return this.ownerInfo;
    }

    public int hashCode() {
        return this.ownerInfo.hashCode() + (this.action.hashCode() * 31);
    }

    public String toString() {
        return "LockboxUnlockFailureOutput(action=" + this.action + ", ownerInfo=" + this.ownerInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
