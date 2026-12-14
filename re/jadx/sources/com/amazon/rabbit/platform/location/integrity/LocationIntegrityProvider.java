package com.amazon.rabbit.platform.location.integrity;

import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: LocationIntegrityProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/location/integrity/LocationIntegrityProvider;", "", "integrityState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbit/platform/location/integrity/IntegrityState;", "getIntegrityState", "()Lkotlinx/coroutines/flow/StateFlow;", "currentStateLabel", "", "getCurrentStateLabel", "()Ljava/lang/String;", "currentCauseLabel", "getCurrentCauseLabel", "location-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LocationIntegrityProvider {

    /* JADX INFO: compiled from: LocationIntegrityProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getCurrentCauseLabel(LocationIntegrityProvider locationIntegrityProvider) {
            return LocationIntegrityProvider.super.getCurrentCauseLabel();
        }

        @Deprecated
        public static String getCurrentStateLabel(LocationIntegrityProvider locationIntegrityProvider) {
            return LocationIntegrityProvider.super.getCurrentStateLabel();
        }
    }

    default String getCurrentCauseLabel() {
        IntegrityCause cause = getIntegrityState().getValue().getCause();
        if (cause != null) {
            return cause.name();
        }
        return null;
    }

    default String getCurrentStateLabel() {
        return getIntegrityState().getValue().getLabel();
    }

    StateFlow<IntegrityState> getIntegrityState();
}
