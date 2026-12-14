package com.amazon.helperdomainservice.messagebus;

import com.amazon.transportstops.model.TransportVectorObjectState;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotMissionStatus.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RobotMissionStatus;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "OFF_VAN", "ON_WAY_TO_CUSTOMER", TransportVectorObjectState.DELIVERED, "RETURNING", "MISSION_COMPLETE", "FAILURE_DETECTED", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public enum RobotMissionStatus {
    OFF_VAN("off_van"),
    ON_WAY_TO_CUSTOMER("on_way_to_customer"),
    DELIVERED("delivered"),
    RETURNING("returning"),
    MISSION_COMPLETE("mission_complete"),
    FAILURE_DETECTED("failure_detected");

    private final String value;

    RobotMissionStatus(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
