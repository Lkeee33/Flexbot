package com.amazon.nebulasdk.core.services.devicesecrets.helpers;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.lastmile.logger.LogExtensionsKt;
import com.amazon.lastmile.logger.LogLevel;
import com.amazon.lastmile.logger.Logger;
import com.amazon.nebulasdk.gateways.model.FallbackReason;
import com.amazon.nebulasdk.gateways.model.Location;
import com.amazon.nebulasdk.utils.FallbackReasonCodeHelperKt;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureDeliverySyncErrorClassifier.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u001e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u001e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¨\u0006\u0011"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureDeliverySyncErrorClassifier;", "", "<init>", "()V", "handleSyncError", "Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureDeliverySyncErrorClassifier$ErrorHandlingResult;", "exception", "", "locations", "", "Lcom/amazon/nebulasdk/gateways/model/Location;", "handleGatewayException", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "handleNetworkFailureException", "Lcom/amazon/rabbit/android/data/gateway/NetworkFailureException;", "handleGenericException", "ErrorHandlingResult", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureDeliverySyncErrorClassifier {

    /* JADX INFO: compiled from: SecureDeliverySyncErrorClassifier.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/core/services/devicesecrets/helpers/SecureDeliverySyncErrorClassifier$ErrorHandlingResult;", "", "fallbackReasons", "", "Lcom/amazon/nebulasdk/gateways/model/FallbackReason;", "shouldCache", "", "<init>", "(Ljava/util/List;Z)V", "getFallbackReasons", "()Ljava/util/List;", "getShouldCache", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorHandlingResult {
        private final List<FallbackReason> fallbackReasons;
        private final boolean shouldCache;

        public ErrorHandlingResult(List<FallbackReason> fallbackReasons, boolean z2) {
            Intrinsics.checkNotNullParameter(fallbackReasons, "fallbackReasons");
            this.fallbackReasons = fallbackReasons;
            this.shouldCache = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ErrorHandlingResult copy$default(ErrorHandlingResult errorHandlingResult, List list, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = errorHandlingResult.fallbackReasons;
            }
            if ((i2 & 2) != 0) {
                z2 = errorHandlingResult.shouldCache;
            }
            return errorHandlingResult.copy(list, z2);
        }

        public final List<FallbackReason> component1() {
            return this.fallbackReasons;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getShouldCache() {
            return this.shouldCache;
        }

        public final ErrorHandlingResult copy(List<FallbackReason> fallbackReasons, boolean shouldCache) {
            Intrinsics.checkNotNullParameter(fallbackReasons, "fallbackReasons");
            return new ErrorHandlingResult(fallbackReasons, shouldCache);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorHandlingResult)) {
                return false;
            }
            ErrorHandlingResult errorHandlingResult = (ErrorHandlingResult) other;
            return Intrinsics.areEqual(this.fallbackReasons, errorHandlingResult.fallbackReasons) && this.shouldCache == errorHandlingResult.shouldCache;
        }

        public final List<FallbackReason> getFallbackReasons() {
            return this.fallbackReasons;
        }

        public final boolean getShouldCache() {
            return this.shouldCache;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldCache) + (this.fallbackReasons.hashCode() * 31);
        }

        public String toString() {
            return "ErrorHandlingResult(fallbackReasons=" + this.fallbackReasons + ", shouldCache=" + this.shouldCache + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Inject
    public SecureDeliverySyncErrorClassifier() {
    }

    private final ErrorHandlingResult handleGatewayException(GatewayException exception, Set<Location> locations) {
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.ERROR;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, logger, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("syncSecretsBatch encountered GatewayException: ", exception.getServerErrorString()), null);
        }
        String logger2 = LogExtensionsKt.getLogger(this);
        if (logLevel.getLevel() >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, logger2, "syncSecretsBatch encountered GatewayException for locations: " + locations, null);
        }
        com.amazon.nebulasdk.utils.FallbackReason fallbackReasonDetermineFallbackReason = FallbackReasonCodeHelperKt.determineFallbackReason(exception, FallbackReasonCode.UNABLE_TO_GET_SECRETS);
        Set<Location> set = locations;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new FallbackReason((Location) it.next(), fallbackReasonDetermineFallbackReason.getCode(), fallbackReasonDetermineFallbackReason.getFailureReason()));
        }
        return new ErrorHandlingResult(arrayList, !exception.isRetriable());
    }

    private final ErrorHandlingResult handleGenericException(Throwable exception, Set<Location> locations) {
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.ERROR;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, logger, "syncSecretsBatch encountered unknown error for locations: " + locations + " - " + exception.getLocalizedMessage(), null);
        }
        com.amazon.nebulasdk.utils.FallbackReason fallbackReason = new com.amazon.nebulasdk.utils.FallbackReason(FallbackReasonCode.CLIENT_ERROR, exception.toString());
        Set<Location> set = locations;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new FallbackReason((Location) it.next(), fallbackReason.getCode(), fallbackReason.getFailureReason()));
        }
        return new ErrorHandlingResult(arrayList, false);
    }

    private final ErrorHandlingResult handleNetworkFailureException(NetworkFailureException exception, Set<Location> locations) {
        String logger = LogExtensionsKt.getLogger(this);
        LogLevel logLevel = LogLevel.ERROR;
        int level = logLevel.getLevel();
        Logger.Companion companion = Logger.INSTANCE;
        if (level >= companion.getMinLevel().getLevel()) {
            companion.getLoggingStrategy().logMessage(logLevel, logger, "syncSecretsBatch encountered NetworkFailureException for locations: " + locations, null);
        }
        com.amazon.nebulasdk.utils.FallbackReason fallbackReason = new com.amazon.nebulasdk.utils.FallbackReason(FallbackReasonCode.CLIENT_NETWORK_ERROR, exception.toString());
        Set<Location> set = locations;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new FallbackReason((Location) it.next(), fallbackReason.getCode(), fallbackReason.getFailureReason()));
        }
        return new ErrorHandlingResult(arrayList, false);
    }

    public final ErrorHandlingResult handleSyncError(Throwable exception, Set<Location> locations) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(locations, "locations");
        if (exception instanceof GatewayException) {
            return handleGatewayException((GatewayException) exception, locations);
        }
        return exception instanceof NetworkFailureException ? handleNetworkFailureException((NetworkFailureException) exception, locations) : handleGenericException(exception, locations);
    }
}
