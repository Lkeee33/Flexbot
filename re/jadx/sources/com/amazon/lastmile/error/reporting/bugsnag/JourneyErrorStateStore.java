package com.amazon.lastmile.error.reporting.bugsnag;

import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: JourneyErrorStateStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\u001c\u0010\t\u001a\u00020\u00032\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH&J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/error/reporting/bugsnag/JourneyErrorStateStore;", "", "updateContext", "", "sessionId", "", "screen", "groupId", MetricsConfigurationConstants.SCHEMA_ID, "updateIdentity", "snapshot", "", "recordError", "errorType", "detail", "consumePendingError", "Lcom/amazon/lastmile/error/reporting/bugsnag/PendingJourneyError;", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface JourneyErrorStateStore {
    PendingJourneyError consumePendingError();

    void recordError(String errorType, String detail);

    void updateContext(String sessionId, String screen, String groupId, String schemaId);

    void updateIdentity(Map<String, String> snapshot);
}
