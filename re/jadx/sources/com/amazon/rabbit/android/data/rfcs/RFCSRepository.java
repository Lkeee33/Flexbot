package com.amazon.rabbit.android.data.rfcs;

import com.amazon.client.metrics.thirdparty.MetricEvent;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;

/* JADX INFO: compiled from: RFCSRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/rfcs/RFCSRepository;", "", "getAndStoreConfiguration", "", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "transporterId", "metricEvent", "Lcom/amazon/client/metrics/thirdparty/MetricEvent;", "isDASEEnabled", "", "clearRFCSData", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RFCSRepository {

    /* JADX INFO: compiled from: RFCSRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void getAndStoreConfiguration$default(RFCSRepository rFCSRepository, String str, String str2, MetricEvent metricEvent, int i2, Object obj) throws NetworkFailureException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndStoreConfiguration");
        }
        if ((i2 & 2) != 0) {
            str2 = "*";
        }
        rFCSRepository.getAndStoreConfiguration(str, str2, metricEvent);
    }

    void clearRFCSData();

    void getAndStoreConfiguration(String serviceAreaId, String transporterId, MetricEvent metricEvent) throws NetworkFailureException;

    boolean isDASEEnabled();
}
