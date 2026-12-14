package com.amazon.lastmile.incidentreport;

import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: IncidentReportApiResponseHandler.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportApiResponseHandler;", "", DsisMediaUploader.KEY_INCIDENT_ID, "Lkotlinx/coroutines/flow/StateFlow;", "", "getIncidentId", "()Lkotlinx/coroutines/flow/StateFlow;", "setIncidentId", "", "id", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportApiResponseHandler {
    StateFlow<String> getIncidentId();

    void setIncidentId(String id);
}
