package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessSyncErrorClassifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureAccessSyncErrorClassifier;", "", "<init>", "()V", "handleSyncError", "Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureAccessSyncErrorClassifier$ErrorHandlingResult;", "exception", "", "ErrorHandlingResult", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureAccessSyncErrorClassifier {

    /* JADX INFO: compiled from: SecureAccessSyncErrorClassifier.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureAccessSyncErrorClassifier$ErrorHandlingResult;", "", "shouldCache", "", "<init>", "(Z)V", "getShouldCache", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorHandlingResult {
        private final boolean shouldCache;

        public ErrorHandlingResult(boolean z2) {
            this.shouldCache = z2;
        }

        public static /* synthetic */ ErrorHandlingResult copy$default(ErrorHandlingResult errorHandlingResult, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = errorHandlingResult.shouldCache;
            }
            return errorHandlingResult.copy(z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShouldCache() {
            return this.shouldCache;
        }

        public final ErrorHandlingResult copy(boolean shouldCache) {
            return new ErrorHandlingResult(shouldCache);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorHandlingResult) && this.shouldCache == ((ErrorHandlingResult) other).shouldCache;
        }

        public final boolean getShouldCache() {
            return this.shouldCache;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldCache);
        }

        public String toString() {
            return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("ErrorHandlingResult(shouldCache=", CrashDetailKeys.CLOSED_PARENTHESIS, this.shouldCache);
        }
    }

    @Inject
    public SecureAccessSyncErrorClassifier() {
    }

    public final ErrorHandlingResult handleSyncError(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof GatewayException) {
            return new ErrorHandlingResult(!((GatewayException) exception).isRetriable());
        }
        return exception instanceof NetworkFailureException ? new ErrorHandlingResult(false) : new ErrorHandlingResult(false);
    }
}
