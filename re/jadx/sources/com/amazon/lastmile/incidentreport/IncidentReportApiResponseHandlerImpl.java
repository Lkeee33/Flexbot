package com.amazon.lastmile.incidentreport;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: IncidentReportApiResponseHandler.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportApiResponseHandlerImpl;", "Lcom/amazon/lastmile/incidentreport/IncidentReportApiResponseHandler;", "<init>", "()V", "_incidentId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", DsisMediaUploader.KEY_INCIDENT_ID, "Lkotlinx/coroutines/flow/StateFlow;", "getIncidentId", "()Lkotlinx/coroutines/flow/StateFlow;", "setIncidentId", "", "id", "incident-report-impl-rabbit.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IncidentReportApiResponseHandlerImpl implements IncidentReportApiResponseHandler {
    public static final int $stable = 8;
    private final MutableStateFlow<String> _incidentId;
    private final StateFlow<String> incidentId;

    public IncidentReportApiResponseHandlerImpl() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._incidentId = MutableStateFlow;
        this.incidentId = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.amazon.lastmile.incidentreport.IncidentReportApiResponseHandler
    public StateFlow<String> getIncidentId() {
        return this.incidentId;
    }

    @Override // com.amazon.lastmile.incidentreport.IncidentReportApiResponseHandler
    public void setIncidentId(String id) {
        this._incidentId.setValue(id);
    }
}
