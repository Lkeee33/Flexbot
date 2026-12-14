package com.amazon.driversafety.enforcement.service;

import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnforcementAtStopGateway.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/service/EnforcementAtStopGateway;", "", "retrieveAtStopEnforcements", "Lcom/amazon/driversafety/enforcement/service/EnforcementAtStopResult;", "enforcementAtStopRequest", "Lcom/amazon/driversafety/enforcement/service/EnforcementAtStopRequest;", "updateRequestTimeout", "", "requestTimeoutInSeconds", "", "enableNewAtStopAPI", "isEnabled", "", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EnforcementAtStopGateway {

    /* JADX INFO: compiled from: EnforcementAtStopGateway.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void updateRequestTimeout(EnforcementAtStopGateway enforcementAtStopGateway, int i2) {
            EnforcementAtStopGateway.super.updateRequestTimeout(i2);
        }
    }

    void enableNewAtStopAPI(boolean isEnabled);

    EnforcementAtStopResult retrieveAtStopEnforcements(EnforcementAtStopRequest enforcementAtStopRequest) throws NetworkFailureException, GatewayException;

    default void updateRequestTimeout(int requestTimeoutInSeconds) {
    }
}
