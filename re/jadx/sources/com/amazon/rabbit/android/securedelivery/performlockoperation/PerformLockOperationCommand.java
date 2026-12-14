package com.amazon.rabbit.android.securedelivery.performlockoperation;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand;", "", "<init>", "()V", "Execute", CommunicationMetricFailedReason.SUCCESS, "Fail", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Execute;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Fail;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Success;", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PerformLockOperationCommand {

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Execute;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Execute extends PerformLockOperationCommand {
        public static final Execute INSTANCE = new Execute();

        private Execute() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Fail;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand;", "fallbackReasonCode", "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "isRetriable", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Z)V", "getFallbackReasonCode", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Fail extends PerformLockOperationCommand {
        private final FallbackReasonCode fallbackReasonCode;
        private final boolean isRetriable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fail(FallbackReasonCode fallbackReasonCode, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(fallbackReasonCode, "fallbackReasonCode");
            this.fallbackReasonCode = fallbackReasonCode;
            this.isRetriable = z2;
        }

        public static /* synthetic */ Fail copy$default(Fail fail, FallbackReasonCode fallbackReasonCode, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fallbackReasonCode = fail.fallbackReasonCode;
            }
            if ((i2 & 2) != 0) {
                z2 = fail.isRetriable;
            }
            return fail.copy(fallbackReasonCode, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FallbackReasonCode getFallbackReasonCode() {
            return this.fallbackReasonCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsRetriable() {
            return this.isRetriable;
        }

        public final Fail copy(FallbackReasonCode fallbackReasonCode, boolean isRetriable) {
            Intrinsics.checkNotNullParameter(fallbackReasonCode, "fallbackReasonCode");
            return new Fail(fallbackReasonCode, isRetriable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fail)) {
                return false;
            }
            Fail fail = (Fail) other;
            return this.fallbackReasonCode == fail.fallbackReasonCode && this.isRetriable == fail.isRetriable;
        }

        public final FallbackReasonCode getFallbackReasonCode() {
            return this.fallbackReasonCode;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isRetriable) + (this.fallbackReasonCode.hashCode() * 31);
        }

        public final boolean isRetriable() {
            return this.isRetriable;
        }

        public String toString() {
            return "Fail(fallbackReasonCode=" + this.fallbackReasonCode + ", isRetriable=" + this.isRetriable + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PerformLockOperationInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand$Success;", "Lcom/amazon/rabbit/android/securedelivery/performlockoperation/PerformLockOperationCommand;", "<init>", "()V", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Success extends PerformLockOperationCommand {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    private PerformLockOperationCommand() {
    }

    public /* synthetic */ PerformLockOperationCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
