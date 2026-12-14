package com.amazon.rabbit.android.keyforbusiness.lockbox.sdk;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IloqSdkWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\nR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "", "isTerminalResult", "", "()Z", "InProgress", "Cancelled", "Successful", "SuccessfulRequiresConfirmation", "Failed", "FailedInternal", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Cancelled;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Failed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$FailedInternal;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$InProgress;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Successful;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$SuccessfulRequiresConfirmation;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqLockOpenResult {

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Cancelled;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Cancelled implements IloqLockOpenResult {
        public static final int $stable = 0;
        public static final Cancelled INSTANCE = new Cancelled();

        private Cancelled() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Cancelled);
        }

        public int hashCode() {
            return 17942474;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public /* bridge */ boolean isTerminalResult() {
            return super.isTerminalResult();
        }

        public String toString() {
            return "Cancelled";
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isTerminalResult(IloqLockOpenResult iloqLockOpenResult) {
            return IloqLockOpenResult.super.isTerminalResult();
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Failed;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "reason", "", "recoverable", "", "<init>", "(Ljava/lang/String;Z)V", "getReason", "()Ljava/lang/String;", "getRecoverable", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed implements IloqLockOpenResult {
        public static final int $stable = 0;
        private final String reason;
        private final boolean recoverable;

        public Failed(String reason, boolean z2) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.recoverable = z2;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = failed.reason;
            }
            if ((i2 & 2) != 0) {
                z2 = failed.recoverable;
            }
            return failed.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public final Failed copy(String reason, boolean recoverable) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failed(reason, recoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.reason, failed.reason) && this.recoverable == failed.recoverable;
        }

        public final String getReason() {
            return this.reason;
        }

        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.recoverable) + (this.reason.hashCode() * 31);
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public /* bridge */ boolean isTerminalResult() {
            return super.isTerminalResult();
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("Failed(reason=", this.reason, ", recoverable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.recoverable);
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$FailedInternal;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "reason", "", "recoverable", "", "<init>", "(Ljava/lang/String;Z)V", "getReason", "()Ljava/lang/String;", "getRecoverable", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FailedInternal implements IloqLockOpenResult {
        public static final int $stable = 0;
        private final String reason;
        private final boolean recoverable;

        public FailedInternal(String reason, boolean z2) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.recoverable = z2;
        }

        public /* synthetic */ FailedInternal(String str, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? false : z2);
        }

        public static /* synthetic */ FailedInternal copy$default(FailedInternal failedInternal, String str, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = failedInternal.reason;
            }
            if ((i2 & 2) != 0) {
                z2 = failedInternal.recoverable;
            }
            return failedInternal.copy(str, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public final FailedInternal copy(String reason, boolean recoverable) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new FailedInternal(reason, recoverable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FailedInternal)) {
                return false;
            }
            FailedInternal failedInternal = (FailedInternal) other;
            return Intrinsics.areEqual(this.reason, failedInternal.reason) && this.recoverable == failedInternal.recoverable;
        }

        public final String getReason() {
            return this.reason;
        }

        public final boolean getRecoverable() {
            return this.recoverable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.recoverable) + (this.reason.hashCode() * 31);
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public /* bridge */ boolean isTerminalResult() {
            return super.isTerminalResult();
        }

        public String toString() {
            return FloatFloatMap$$ExternalSyntheticOutline1.m("FailedInternal(reason=", this.reason, ", recoverable=", CrashDetailKeys.CLOSED_PARENTHESIS, this.recoverable);
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0083\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$InProgress;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "<init>", "()V", "isTerminalResult", "", "()Z", "equals", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InProgress implements IloqLockOpenResult {
        public static final int $stable = 0;
        public static final InProgress INSTANCE = new InProgress();
        private static final boolean isTerminalResult = false;

        private InProgress() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof InProgress);
        }

        public int hashCode() {
            return 1614835481;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public boolean isTerminalResult() {
            return isTerminalResult;
        }

        public String toString() {
            return "InProgress";
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$Successful;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Successful implements IloqLockOpenResult {
        public static final int $stable = 0;
        public static final Successful INSTANCE = new Successful();

        private Successful() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Successful);
        }

        public int hashCode() {
            return -2066752703;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public /* bridge */ boolean isTerminalResult() {
            return super.isTerminalResult();
        }

        public String toString() {
            return "Successful";
        }
    }

    /* JADX INFO: compiled from: IloqSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult$SuccessfulRequiresConfirmation;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqLockOpenResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SuccessfulRequiresConfirmation implements IloqLockOpenResult {
        public static final int $stable = 0;
        public static final SuccessfulRequiresConfirmation INSTANCE = new SuccessfulRequiresConfirmation();

        private SuccessfulRequiresConfirmation() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof SuccessfulRequiresConfirmation);
        }

        public int hashCode() {
            return 1561385956;
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqLockOpenResult
        public /* bridge */ boolean isTerminalResult() {
            return super.isTerminalResult();
        }

        public String toString() {
            return "SuccessfulRequiresConfirmation";
        }
    }

    default boolean isTerminalResult() {
        return true;
    }
}
