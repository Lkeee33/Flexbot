package com.amazon.lastmile.incidentreport;

import com.amazon.lastmile.incidentreport.models.AlertLocation;
import com.amazon.lastmile.incidentreport.models.TransporterType;
import kotlin.Metadata;

/* JADX INFO: compiled from: IncidentReportTransporterAttributeProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/incidentreport/IncidentReportTransporterAttributeProvider;", "", "getTransporterId", "", "getTransporterName", "getTransporterType", "Lcom/amazon/lastmile/incidentreport/models/TransporterType;", "getTransporterVin", "getTransporterServiceArea", "getTransporterCountryCode", "getReporterPhoneNumber", "getPlatform", "getTransporterLocation", "Lcom/amazon/lastmile/incidentreport/models/AlertLocation;", "incident-report-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IncidentReportTransporterAttributeProvider {

    /* JADX INFO: compiled from: IncidentReportTransporterAttributeProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getPlatform(IncidentReportTransporterAttributeProvider incidentReportTransporterAttributeProvider) {
            return IncidentReportTransporterAttributeProvider.super.getPlatform();
        }

        @Deprecated
        public static String getReporterPhoneNumber(IncidentReportTransporterAttributeProvider incidentReportTransporterAttributeProvider) {
            return IncidentReportTransporterAttributeProvider.super.getReporterPhoneNumber();
        }
    }

    default String getPlatform() {
        return null;
    }

    default String getReporterPhoneNumber() {
        return null;
    }

    String getTransporterCountryCode();

    String getTransporterId();

    AlertLocation getTransporterLocation();

    String getTransporterName();

    String getTransporterServiceArea();

    TransporterType getTransporterType();

    String getTransporterVin();
}
