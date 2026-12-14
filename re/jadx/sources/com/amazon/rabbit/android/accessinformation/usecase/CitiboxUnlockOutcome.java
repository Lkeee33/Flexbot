package com.amazon.rabbit.android.accessinformation.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxUnlockResult;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CitiboxUnlockOutcome.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome;", "", CommunicationMetricFailedReason.SUCCESS, "PayloadFailure", "BleFailure", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$BleFailure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$PayloadFailure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$Success;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CitiboxUnlockOutcome {

    /* JADX INFO: compiled from: CitiboxUnlockOutcome.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$BleFailure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome;", "result", "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Failure;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Failure;)V", "getResult", "()Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class BleFailure implements CitiboxUnlockOutcome {
        public static final int $stable = 0;
        private final CitiboxUnlockResult.Failure result;

        public BleFailure(CitiboxUnlockResult.Failure result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ BleFailure copy$default(BleFailure bleFailure, CitiboxUnlockResult.Failure failure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                failure = bleFailure.result;
            }
            return bleFailure.copy(failure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CitiboxUnlockResult.Failure getResult() {
            return this.result;
        }

        public final BleFailure copy(CitiboxUnlockResult.Failure result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new BleFailure(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BleFailure) && Intrinsics.areEqual(this.result, ((BleFailure) other).result);
        }

        public final CitiboxUnlockResult.Failure getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "BleFailure(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: CitiboxUnlockOutcome.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$PayloadFailure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PayloadFailure implements CitiboxUnlockOutcome {
        public static final int $stable = 0;
        private final String message;

        public PayloadFailure(String str) {
            this.message = str;
        }

        public static /* synthetic */ PayloadFailure copy$default(PayloadFailure payloadFailure, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = payloadFailure.message;
            }
            return payloadFailure.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final PayloadFailure copy(String message) {
            return new PayloadFailure(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PayloadFailure) && Intrinsics.areEqual(this.message, ((PayloadFailure) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("PayloadFailure(message=", this.message, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CitiboxUnlockOutcome.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome$Success;", "Lcom/amazon/rabbit/android/accessinformation/usecase/CitiboxUnlockOutcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements CitiboxUnlockOutcome {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return 1733129382;
        }

        public String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }
}
