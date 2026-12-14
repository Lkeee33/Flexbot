package com.amazon.rabbit.android.itinerary.acknowledgement;

import kotlin.Metadata;

/* JADX INFO: compiled from: DuomoDpsRouteResequencingMetricsHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J \u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J0\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/acknowledgement/DuomoDpsRouteResequencingMetricsHelper;", "", "recordCorrelationIdsReceived", "", "correlationId", "", "pendingCorrelationIdCount", "", "actionType", "requesterType", "recordAcknowledgementDialogDisplayed", "pendingAcknowledgmentCount", "recordGotItButtonTapped", "acknowledgedCount", "routeId", "recordTransporterAcknowledged", "recordAcknowledgementError", "errorType", "errorMessage", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DuomoDpsRouteResequencingMetricsHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String ERROR_TYPE_MISSING_ROUTE_ID = "MISSING_ROUTE_ID";
    public static final String ERROR_TYPE_SYNC_FAILURE = "SYNC_FAILURE";

    /* JADX INFO: compiled from: DuomoDpsRouteResequencingMetricsHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/itinerary/acknowledgement/DuomoDpsRouteResequencingMetricsHelper$Companion;", "", "<init>", "()V", "ERROR_TYPE_MISSING_ROUTE_ID", "", "ERROR_TYPE_SYNC_FAILURE", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ERROR_TYPE_MISSING_ROUTE_ID = "MISSING_ROUTE_ID";
        public static final String ERROR_TYPE_SYNC_FAILURE = "SYNC_FAILURE";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DuomoDpsRouteResequencingMetricsHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordAcknowledgementError$default(DuomoDpsRouteResequencingMetricsHelper duomoDpsRouteResequencingMetricsHelper, String str, String str2, String str3, String str4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAcknowledgementError");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        duomoDpsRouteResequencingMetricsHelper.recordAcknowledgementError(str, str2, str3, str4);
    }

    void recordAcknowledgementDialogDisplayed(int pendingAcknowledgmentCount, String correlationId);

    void recordAcknowledgementError(String errorType, String errorMessage, String correlationId, String routeId);

    void recordCorrelationIdsReceived(String correlationId, int pendingCorrelationIdCount, String actionType, String requesterType);

    void recordGotItButtonTapped(int acknowledgedCount, String correlationId, String routeId);

    void recordTransporterAcknowledged(int acknowledgedCount, String correlationId, String routeId);
}
