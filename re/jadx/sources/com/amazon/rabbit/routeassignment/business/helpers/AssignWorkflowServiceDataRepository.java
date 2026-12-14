package com.amazon.rabbit.routeassignment.business.helpers;

import com.amazon.rabbit.routeassignment.business.models.AssignWorkflowServiceAssignmentConfigurations;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: AssignWorkflowServiceDataRepository.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\tH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H&J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0012H&J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0012H&J\b\u0010\u001a\u001a\u00020\u0005H&J\b\u0010\u001b\u001a\u00020\tH&J\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0005H&J\b\u0010\u001e\u001a\u00020\tH&J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0005H&J\u0010\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u0005H&J\b\u0010\u001f\u001a\u00020 H&¨\u0006\"À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/routeassignment/business/helpers/AssignWorkflowServiceDataRepository;", "", "getConfigurationForSchedule", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem;", "scheduleId", "", "getAllConfigurations", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations;", "setConfigurations", "", "config", "setConfiguration", "configItem", "Lcom/amazon/rabbit/routeassignment/business/models/AssignWorkflowServiceAssignmentConfigurations$AssignWorkflowServiceConfigItem$V1;", "setDefaultConfigurationForCurrentSchedule", "getConfigurationForCurrentSchedule", "saveWaitingTimeoutTimestamp", KirchhoffDaoConstants.COLUMN_TIMESTAMP, "", "scheduledAssignmentId", "getWaitingTimeoutTimestamp", "saveStartWaitingTimestamp", "currentTimestamp", "saveReservationId", "reservationId", "readSavedStartWaitingTimestamp", "readSavedReservationId", "clear", "saveRouteConfirmed", "routeId", "saveSessionId", "readRouteConfirmed", "", "readRouteConfirmedWithSessionId", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AssignWorkflowServiceDataRepository {
    void clear();

    AssignWorkflowServiceAssignmentConfigurations getAllConfigurations();

    AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem getConfigurationForCurrentSchedule();

    AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem getConfigurationForSchedule(String scheduleId);

    long getWaitingTimeoutTimestamp();

    long getWaitingTimeoutTimestamp(String scheduledAssignmentId);

    boolean readRouteConfirmed();

    boolean readRouteConfirmed(String routeId);

    boolean readRouteConfirmedWithSessionId(String routeId);

    String readSavedReservationId();

    long readSavedStartWaitingTimestamp();

    void saveReservationId(String reservationId);

    void saveRouteConfirmed(String routeId);

    void saveSessionId();

    void saveStartWaitingTimestamp(long currentTimestamp);

    void saveWaitingTimeoutTimestamp(long timestamp);

    void saveWaitingTimeoutTimestamp(String scheduledAssignmentId, long timestamp);

    void setConfiguration(AssignWorkflowServiceAssignmentConfigurations.AssignWorkflowServiceConfigItem.V1 configItem);

    void setConfigurations(AssignWorkflowServiceAssignmentConfigurations config);

    void setDefaultConfigurationForCurrentSchedule();
}
