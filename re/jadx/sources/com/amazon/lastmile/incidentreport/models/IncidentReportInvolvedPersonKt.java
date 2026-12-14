package com.amazon.lastmile.incidentreport.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IncidentReportInvolvedPerson.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isEmpty", "", "Lcom/amazon/lastmile/incidentreport/models/IncidentReportInvolvedPerson;", "incident-report-public.release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class IncidentReportInvolvedPersonKt {
    public static final boolean isEmpty(IncidentReportInvolvedPerson incidentReportInvolvedPerson) {
        Intrinsics.checkNotNullParameter(incidentReportInvolvedPerson, "<this>");
        String name = incidentReportInvolvedPerson.getName();
        if (name != null && name.length() != 0) {
            return false;
        }
        String phoneNumber = incidentReportInvolvedPerson.getPhoneNumber();
        if (phoneNumber != null && phoneNumber.length() != 0) {
            return false;
        }
        String otherInfo = incidentReportInvolvedPerson.getOtherInfo();
        return otherInfo == null || otherInfo.length() == 0;
    }
}
