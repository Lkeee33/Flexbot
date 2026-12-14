package com.amazon.rabbit.android.keyforbusiness.lockbox.keyreturn;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxKeyReturnContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnOutput;", "", "keyReturnResult", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnOutput$KeyReturnResult;", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnOutput$KeyReturnResult;)V", "getKeyReturnResult", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnOutput$KeyReturnResult;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KeyReturnResult", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxKeyReturnOutput {
    public static final int $stable = 0;
    private final KeyReturnResult keyReturnResult;

    /* JADX INFO: compiled from: LockboxKeyReturnContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/keyreturn/LockboxKeyReturnOutput$KeyReturnResult;", "", "<init>", "(Ljava/lang/String;I)V", "RETURN_KEY", "UNLOCK", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum KeyReturnResult {
        RETURN_KEY,
        UNLOCK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<KeyReturnResult> getEntries() {
            return $ENTRIES;
        }
    }

    public LockboxKeyReturnOutput(KeyReturnResult keyReturnResult) {
        Intrinsics.checkNotNullParameter(keyReturnResult, "keyReturnResult");
        this.keyReturnResult = keyReturnResult;
    }

    public static /* synthetic */ LockboxKeyReturnOutput copy$default(LockboxKeyReturnOutput lockboxKeyReturnOutput, KeyReturnResult keyReturnResult, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            keyReturnResult = lockboxKeyReturnOutput.keyReturnResult;
        }
        return lockboxKeyReturnOutput.copy(keyReturnResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KeyReturnResult getKeyReturnResult() {
        return this.keyReturnResult;
    }

    public final LockboxKeyReturnOutput copy(KeyReturnResult keyReturnResult) {
        Intrinsics.checkNotNullParameter(keyReturnResult, "keyReturnResult");
        return new LockboxKeyReturnOutput(keyReturnResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LockboxKeyReturnOutput) && this.keyReturnResult == ((LockboxKeyReturnOutput) other).keyReturnResult;
    }

    public final KeyReturnResult getKeyReturnResult() {
        return this.keyReturnResult;
    }

    public int hashCode() {
        return this.keyReturnResult.hashCode();
    }

    public String toString() {
        return "LockboxKeyReturnOutput(keyReturnResult=" + this.keyReturnResult + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
