package com.amazon.helperdomainservice.messagebus;

import kotlin.Metadata;

/* JADX INFO: compiled from: RobotDeliveryOperationFailureReason.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationFailureReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "INVALID_INPUT", "SYSTEM_ERROR", "MISSION_NOT_FOUND", "MISSION_ALREADY_COMPLETED", "MISSION_ALREADY_ABORTED", "ROBOT_NOT_HEALTHY", "PACKAGE_NOT_ELIGIBLE", "DEPENDENCY_ERROR", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public enum RobotDeliveryOperationFailureReason {
    INVALID_INPUT("invalid_input"),
    SYSTEM_ERROR("system_error"),
    MISSION_NOT_FOUND("mission_not_found"),
    MISSION_ALREADY_COMPLETED("mission_already_completed"),
    MISSION_ALREADY_ABORTED("mission_already_aborted"),
    ROBOT_NOT_HEALTHY("robot_not_healthy"),
    PACKAGE_NOT_ELIGIBLE("package_not_eligible"),
    DEPENDENCY_ERROR("dependency_error");

    private final String value;

    RobotDeliveryOperationFailureReason(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
