package com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation;

import a.F$$ExternalSyntheticOutline2;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nebulasdk.operationmanagers.IloqAccessPointConfiguration;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IloqInitialisationResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0004\u0005J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016\u0082\u0001\u0002\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult;", "", "responseOrNull", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult$Error;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult$Success;", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IloqInitialisationResult {

    /* JADX INFO: compiled from: IloqInitialisationResult.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IloqAccessPointConfiguration responseOrNull(IloqInitialisationResult iloqInitialisationResult) {
            return IloqInitialisationResult.super.responseOrNull();
        }
    }

    /* JADX INFO: compiled from: IloqInitialisationResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult$Error;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error implements IloqInitialisationResult {
        public static final int $stable = 8;
        private final Throwable error;

        public Error(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                th = error.error;
            }
            return error.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final Error copy(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation.IloqInitialisationResult
        public /* bridge */ IloqAccessPointConfiguration responseOrNull() {
            return super.responseOrNull();
        }

        public String toString() {
            return F$$ExternalSyntheticOutline2.m("Error(error=", this.error, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: IloqInitialisationResult.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult$Success;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult;", "response", "Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "<init>", "(Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;)V", "getResponse", "()Lcom/amazon/nebulasdk/operationmanagers/IloqAccessPointConfiguration;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements IloqInitialisationResult {
        public static final int $stable = 8;
        private final IloqAccessPointConfiguration response;

        public Success(IloqAccessPointConfiguration response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.response = response;
        }

        public static /* synthetic */ Success copy$default(Success success, IloqAccessPointConfiguration iloqAccessPointConfiguration, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iloqAccessPointConfiguration = success.response;
            }
            return success.copy(iloqAccessPointConfiguration);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IloqAccessPointConfiguration getResponse() {
            return this.response;
        }

        public final Success copy(IloqAccessPointConfiguration response) {
            Intrinsics.checkNotNullParameter(response, "response");
            return new Success(response);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.response, ((Success) other).response);
        }

        public final IloqAccessPointConfiguration getResponse() {
            return this.response;
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        @Override // com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation.IloqInitialisationResult
        public /* bridge */ IloqAccessPointConfiguration responseOrNull() {
            return super.responseOrNull();
        }

        public String toString() {
            return "Success(response=" + this.response + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    default IloqAccessPointConfiguration responseOrNull() {
        Success success = this instanceof Success ? (Success) this : null;
        if (success != null) {
            return success.getResponse();
        }
        return null;
    }
}
