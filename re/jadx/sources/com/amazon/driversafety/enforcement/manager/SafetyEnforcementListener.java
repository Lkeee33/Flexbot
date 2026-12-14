package com.amazon.driversafety.enforcement.manager;

import com.amazon.driversafety.enforcement.models.EnforcementSeverity;
import com.amazon.driversafety.telematics.event.SafetyEventType;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: EnforcementManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/enforcement/manager/SafetyEnforcementListener;", "", "safetyEventDetected", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/driversafety/telematics/event/SafetyEventType;", "severity", "Lcom/amazon/driversafety/enforcement/models/EnforcementSeverity;", "safetyEventEnded", "RabbitEnforcementAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SafetyEnforcementListener {
    void safetyEventDetected(SafetyEventType eventType, EnforcementSeverity severity);

    void safetyEventEnded(SafetyEventType eventType);
}
