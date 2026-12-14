package com.amazon.lastmile.incidentreport.models;

import kotlin.Metadata;

/* JADX INFO: compiled from: IncidentReportModels.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/incidentreport/models/ReportingSource;", "", "<init>", "()V", ReportingSource.RABBIT_NATIVE_KMP, "", ReportingSource.GEOSTUDIO_WEB_SDK, "incident-service-client-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportingSource {
    public static final String GEOSTUDIO_WEB_SDK = "GEOSTUDIO_WEB_SDK";
    public static final ReportingSource INSTANCE = new ReportingSource();
    public static final String RABBIT_NATIVE_KMP = "RABBIT_NATIVE_KMP";

    private ReportingSource() {
    }
}
