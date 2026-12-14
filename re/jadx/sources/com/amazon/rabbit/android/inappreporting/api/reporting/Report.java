package com.amazon.rabbit.android.inappreporting.api.reporting;

import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.inappreporting.api.TransporterType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportingRemoteDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u0015\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/api/reporting/Report;", "", "reportId", "", "incidentType", "transporterId", BaseTexMexInfoProvider.TRANSPORTER_TYPE, "Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;", "stationId", "countryCode", "initiatedFrom", "incidentStatus", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/IncidentStatus;", "workflowStep", "auditInfo", "Lcom/amazon/rabbit/android/inappreporting/api/reporting/AuditInfo;", MadsConstants.JSON_CUSTOM_ATTRIBUTES, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/reporting/IncidentStatus;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/reporting/AuditInfo;Ljava/util/Map;)V", "getReportId", "()Ljava/lang/String;", "getIncidentType", "getTransporterId", "getTransporterType", "()Lcom/amazon/rabbit/android/inappreporting/api/TransporterType;", "getStationId", "getCountryCode", "getInitiatedFrom", "getIncidentStatus", "()Lcom/amazon/rabbit/android/inappreporting/api/reporting/IncidentStatus;", "getWorkflowStep", "getAuditInfo", "()Lcom/amazon/rabbit/android/inappreporting/api/reporting/AuditInfo;", "getCustomAttributes", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Report {
    private final AuditInfo auditInfo;
    private final String countryCode;
    private final Map<String, String> customAttributes;
    private final IncidentStatus incidentStatus;
    private final String incidentType;
    private final String initiatedFrom;
    private final String reportId;
    private final String stationId;
    private final String transporterId;
    private final TransporterType transporterType;
    private final String workflowStep;

    public Report(String reportId, String incidentType, String transporterId, TransporterType transporterType, String stationId, String str, String initiatedFrom, IncidentStatus incidentStatus, String workflowStep, AuditInfo auditInfo, Map<String, String> customAttributes) {
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        Intrinsics.checkNotNullParameter(incidentType, "incidentType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(initiatedFrom, "initiatedFrom");
        Intrinsics.checkNotNullParameter(incidentStatus, "incidentStatus");
        Intrinsics.checkNotNullParameter(workflowStep, "workflowStep");
        Intrinsics.checkNotNullParameter(auditInfo, "auditInfo");
        Intrinsics.checkNotNullParameter(customAttributes, "customAttributes");
        this.reportId = reportId;
        this.incidentType = incidentType;
        this.transporterId = transporterId;
        this.transporterType = transporterType;
        this.stationId = stationId;
        this.countryCode = str;
        this.initiatedFrom = initiatedFrom;
        this.incidentStatus = incidentStatus;
        this.workflowStep = workflowStep;
        this.auditInfo = auditInfo;
        this.customAttributes = customAttributes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Report copy$default(Report report, String str, String str2, String str3, TransporterType transporterType, String str4, String str5, String str6, IncidentStatus incidentStatus, String str7, AuditInfo auditInfo, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = report.reportId;
        }
        if ((i2 & 2) != 0) {
            str2 = report.incidentType;
        }
        if ((i2 & 4) != 0) {
            str3 = report.transporterId;
        }
        if ((i2 & 8) != 0) {
            transporterType = report.transporterType;
        }
        if ((i2 & 16) != 0) {
            str4 = report.stationId;
        }
        if ((i2 & 32) != 0) {
            str5 = report.countryCode;
        }
        if ((i2 & 64) != 0) {
            str6 = report.initiatedFrom;
        }
        if ((i2 & 128) != 0) {
            incidentStatus = report.incidentStatus;
        }
        if ((i2 & 256) != 0) {
            str7 = report.workflowStep;
        }
        if ((i2 & 512) != 0) {
            auditInfo = report.auditInfo;
        }
        if ((i2 & 1024) != 0) {
            map = report.customAttributes;
        }
        AuditInfo auditInfo2 = auditInfo;
        Map map2 = map;
        IncidentStatus incidentStatus2 = incidentStatus;
        String str8 = str7;
        String str9 = str5;
        String str10 = str6;
        String str11 = str4;
        String str12 = str3;
        return report.copy(str, str2, str12, transporterType, str11, str9, str10, incidentStatus2, str8, auditInfo2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReportId() {
        return this.reportId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public final Map<String, String> component11() {
        return this.customAttributes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIncidentType() {
        return this.incidentType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TransporterType getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStationId() {
        return this.stationId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInitiatedFrom() {
        return this.initiatedFrom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final IncidentStatus getIncidentStatus() {
        return this.incidentStatus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWorkflowStep() {
        return this.workflowStep;
    }

    public final Report copy(String reportId, String incidentType, String transporterId, TransporterType transporterType, String stationId, String countryCode, String initiatedFrom, IncidentStatus incidentStatus, String workflowStep, AuditInfo auditInfo, Map<String, String> customAttributes) {
        Intrinsics.checkNotNullParameter(reportId, "reportId");
        Intrinsics.checkNotNullParameter(incidentType, "incidentType");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(stationId, "stationId");
        Intrinsics.checkNotNullParameter(initiatedFrom, "initiatedFrom");
        Intrinsics.checkNotNullParameter(incidentStatus, "incidentStatus");
        Intrinsics.checkNotNullParameter(workflowStep, "workflowStep");
        Intrinsics.checkNotNullParameter(auditInfo, "auditInfo");
        Intrinsics.checkNotNullParameter(customAttributes, "customAttributes");
        return new Report(reportId, incidentType, transporterId, transporterType, stationId, countryCode, initiatedFrom, incidentStatus, workflowStep, auditInfo, customAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Report)) {
            return false;
        }
        Report report = (Report) other;
        return Intrinsics.areEqual(this.reportId, report.reportId) && Intrinsics.areEqual(this.incidentType, report.incidentType) && Intrinsics.areEqual(this.transporterId, report.transporterId) && this.transporterType == report.transporterType && Intrinsics.areEqual(this.stationId, report.stationId) && Intrinsics.areEqual(this.countryCode, report.countryCode) && Intrinsics.areEqual(this.initiatedFrom, report.initiatedFrom) && this.incidentStatus == report.incidentStatus && Intrinsics.areEqual(this.workflowStep, report.workflowStep) && Intrinsics.areEqual(this.auditInfo, report.auditInfo) && Intrinsics.areEqual(this.customAttributes, report.customAttributes);
    }

    public final AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Map<String, String> getCustomAttributes() {
        return this.customAttributes;
    }

    public final IncidentStatus getIncidentStatus() {
        return this.incidentStatus;
    }

    public final String getIncidentType() {
        return this.incidentType;
    }

    public final String getInitiatedFrom() {
        return this.initiatedFrom;
    }

    public final String getReportId() {
        return this.reportId;
    }

    public final String getStationId() {
        return this.stationId;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final TransporterType getTransporterType() {
        return this.transporterType;
    }

    public final String getWorkflowStep() {
        return this.workflowStep;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.transporterType.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.reportId.hashCode() * 31, 31, this.incidentType), 31, this.transporterId)) * 31, 31, this.stationId);
        String str = this.countryCode;
        return this.customAttributes.hashCode() + ((this.auditInfo.hashCode() + c$$ExternalSyntheticOutline0.m((this.incidentStatus.hashCode() + c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.initiatedFrom)) * 31, 31, this.workflowStep)) * 31);
    }

    public String toString() {
        String str = this.reportId;
        String str2 = this.incidentType;
        String str3 = this.transporterId;
        TransporterType transporterType = this.transporterType;
        String str4 = this.stationId;
        String str5 = this.countryCode;
        String str6 = this.initiatedFrom;
        IncidentStatus incidentStatus = this.incidentStatus;
        String str7 = this.workflowStep;
        AuditInfo auditInfo = this.auditInfo;
        Map<String, String> map = this.customAttributes;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Report(reportId=", str, ", incidentType=", str2, ", transporterId=");
        sbM.append(str3);
        sbM.append(", transporterType=");
        sbM.append(transporterType);
        sbM.append(", stationId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", countryCode=", str5, ", initiatedFrom=");
        sbM.append(str6);
        sbM.append(", incidentStatus=");
        sbM.append(incidentStatus);
        sbM.append(", workflowStep=");
        sbM.append(str7);
        sbM.append(", auditInfo=");
        sbM.append(auditInfo);
        sbM.append(", customAttributes=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sbM);
    }
}
