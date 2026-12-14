package com.amazon.lastmile.incidentreport;

import com.amazon.lastmile.incidentreport.models.IncidentReportStopInfo;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IncidentReportStopInfoProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportStopInfoProvider;", "", "getCurrentAndCompletedStops", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportStopInfo;", "getRouteId", "", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportStopInfoProvider {
    List<IncidentReportStopInfo> getCurrentAndCompletedStops();

    String getRouteId();
}
