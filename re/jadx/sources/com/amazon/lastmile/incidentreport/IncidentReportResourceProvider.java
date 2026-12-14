package com.amazon.lastmile.incidentreport;

import com.amazon.lastmile.incidentreport.models.ActionableContentInput;
import com.amazon.lastmile.incidentreport.models.SelectionQuestionInput;
import com.amazon.rabbit.geostudio.gateway.DsisMediaUploader;
import kotlin.Metadata;

/* JADX INFO: compiled from: IncidentReportResourceProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportResourceProvider;", "", "getEmergencyHelpQuestionResources", "Lcom/amazon/lastmile/incidentreport/models/ActionableContentInput;", "getWhatHappenedQuestionResources", "Lcom/amazon/lastmile/incidentreport/models/SelectionQuestionInput;", "getWereAnyInvolvedQuestionResources", "getDidNeedMedicalAttentionResources", "getWasAnythingDamagedResources", "getThanksForReportingResources", DsisMediaUploader.KEY_INCIDENT_ID, "", "getSorryWeCouldntSaveResources", "getNoNetworkConnectionResources", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportResourceProvider {
    SelectionQuestionInput getDidNeedMedicalAttentionResources();

    ActionableContentInput getEmergencyHelpQuestionResources();

    ActionableContentInput getNoNetworkConnectionResources();

    ActionableContentInput getSorryWeCouldntSaveResources();

    ActionableContentInput getThanksForReportingResources(String incidentId);

    SelectionQuestionInput getWasAnythingDamagedResources();

    SelectionQuestionInput getWereAnyInvolvedQuestionResources();

    SelectionQuestionInput getWhatHappenedQuestionResources();
}
