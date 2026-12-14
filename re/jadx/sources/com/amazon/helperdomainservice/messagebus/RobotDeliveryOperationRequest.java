package com.amazon.helperdomainservice.messagebus;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RobotDeliveryOperationRequest.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006'"}, d2 = {"Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationRequest;", "", "messageMetadata", "Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "operationType", "Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationType;", "robotTransporterId", "", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "", "Lcom/amazon/helperdomainservice/messagebus/PackageEntity;", "vehicleGNSSLocation", "Lcom/amazon/helperdomainservice/messagebus/VehicleGNSSLocation;", "vehicleIdentificationNumber", "(Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationType;Ljava/lang/String;Ljava/util/List;Lcom/amazon/helperdomainservice/messagebus/VehicleGNSSLocation;Ljava/lang/String;)V", "getMessageMetadata", "()Lcom/amazon/helperdomainservice/messagebus/MessageMetadata;", "getOperationType", "()Lcom/amazon/helperdomainservice/messagebus/RobotDeliveryOperationType;", "getPackages", "()Ljava/util/List;", "getRobotTransporterId", "()Ljava/lang/String;", "getVehicleGNSSLocation", "()Lcom/amazon/helperdomainservice/messagebus/VehicleGNSSLocation;", "getVehicleIdentificationNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "HelperDomainServiceMessageBusModel-Android"}, k = 1, mv = {1, 1, 16})
public final /* data */ class RobotDeliveryOperationRequest {
    private final MessageMetadata messageMetadata;
    private final RobotDeliveryOperationType operationType;
    private final List<PackageEntity> packages;
    private final String robotTransporterId;
    private final VehicleGNSSLocation vehicleGNSSLocation;
    private final String vehicleIdentificationNumber;

    public RobotDeliveryOperationRequest(MessageMetadata messageMetadata, RobotDeliveryOperationType robotDeliveryOperationType, String str) {
        this(messageMetadata, robotDeliveryOperationType, str, null, null, null, 56, null);
    }

    public RobotDeliveryOperationRequest(MessageMetadata messageMetadata, RobotDeliveryOperationType robotDeliveryOperationType, String str, List<PackageEntity> list) {
        this(messageMetadata, robotDeliveryOperationType, str, list, null, null, 48, null);
    }

    public RobotDeliveryOperationRequest(MessageMetadata messageMetadata, RobotDeliveryOperationType robotDeliveryOperationType, String str, List<PackageEntity> list, VehicleGNSSLocation vehicleGNSSLocation) {
        this(messageMetadata, robotDeliveryOperationType, str, list, vehicleGNSSLocation, null, 32, null);
    }

    public RobotDeliveryOperationRequest(MessageMetadata messageMetadata, RobotDeliveryOperationType operationType, String robotTransporterId, List<PackageEntity> list, VehicleGNSSLocation vehicleGNSSLocation, String str) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(operationType, "operationType");
        Intrinsics.checkParameterIsNotNull(robotTransporterId, "robotTransporterId");
        this.messageMetadata = messageMetadata;
        this.operationType = operationType;
        this.robotTransporterId = robotTransporterId;
        this.packages = list;
        this.vehicleGNSSLocation = vehicleGNSSLocation;
        this.vehicleIdentificationNumber = str;
    }

    public /* synthetic */ RobotDeliveryOperationRequest(MessageMetadata messageMetadata, RobotDeliveryOperationType robotDeliveryOperationType, String str, List list, VehicleGNSSLocation vehicleGNSSLocation, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageMetadata, robotDeliveryOperationType, str, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : vehicleGNSSLocation, (i2 & 32) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotDeliveryOperationRequest copy$default(RobotDeliveryOperationRequest robotDeliveryOperationRequest, MessageMetadata messageMetadata, RobotDeliveryOperationType robotDeliveryOperationType, String str, List list, VehicleGNSSLocation vehicleGNSSLocation, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            messageMetadata = robotDeliveryOperationRequest.messageMetadata;
        }
        if ((i2 & 2) != 0) {
            robotDeliveryOperationType = robotDeliveryOperationRequest.operationType;
        }
        if ((i2 & 4) != 0) {
            str = robotDeliveryOperationRequest.robotTransporterId;
        }
        if ((i2 & 8) != 0) {
            list = robotDeliveryOperationRequest.packages;
        }
        if ((i2 & 16) != 0) {
            vehicleGNSSLocation = robotDeliveryOperationRequest.vehicleGNSSLocation;
        }
        if ((i2 & 32) != 0) {
            str2 = robotDeliveryOperationRequest.vehicleIdentificationNumber;
        }
        VehicleGNSSLocation vehicleGNSSLocation2 = vehicleGNSSLocation;
        String str3 = str2;
        return robotDeliveryOperationRequest.copy(messageMetadata, robotDeliveryOperationType, str, list, vehicleGNSSLocation2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RobotDeliveryOperationType getOperationType() {
        return this.operationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    public final List<PackageEntity> component4() {
        return this.packages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VehicleGNSSLocation getVehicleGNSSLocation() {
        return this.vehicleGNSSLocation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVehicleIdentificationNumber() {
        return this.vehicleIdentificationNumber;
    }

    public final RobotDeliveryOperationRequest copy(MessageMetadata messageMetadata, RobotDeliveryOperationType operationType, String robotTransporterId, List<PackageEntity> packages, VehicleGNSSLocation vehicleGNSSLocation, String vehicleIdentificationNumber) {
        Intrinsics.checkParameterIsNotNull(messageMetadata, "messageMetadata");
        Intrinsics.checkParameterIsNotNull(operationType, "operationType");
        Intrinsics.checkParameterIsNotNull(robotTransporterId, "robotTransporterId");
        return new RobotDeliveryOperationRequest(messageMetadata, operationType, robotTransporterId, packages, vehicleGNSSLocation, vehicleIdentificationNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotDeliveryOperationRequest)) {
            return false;
        }
        RobotDeliveryOperationRequest robotDeliveryOperationRequest = (RobotDeliveryOperationRequest) other;
        return Intrinsics.areEqual(this.messageMetadata, robotDeliveryOperationRequest.messageMetadata) && Intrinsics.areEqual(this.operationType, robotDeliveryOperationRequest.operationType) && Intrinsics.areEqual(this.robotTransporterId, robotDeliveryOperationRequest.robotTransporterId) && Intrinsics.areEqual(this.packages, robotDeliveryOperationRequest.packages) && Intrinsics.areEqual(this.vehicleGNSSLocation, robotDeliveryOperationRequest.vehicleGNSSLocation) && Intrinsics.areEqual(this.vehicleIdentificationNumber, robotDeliveryOperationRequest.vehicleIdentificationNumber);
    }

    public final MessageMetadata getMessageMetadata() {
        return this.messageMetadata;
    }

    public final RobotDeliveryOperationType getOperationType() {
        return this.operationType;
    }

    public final List<PackageEntity> getPackages() {
        return this.packages;
    }

    public final String getRobotTransporterId() {
        return this.robotTransporterId;
    }

    public final VehicleGNSSLocation getVehicleGNSSLocation() {
        return this.vehicleGNSSLocation;
    }

    public final String getVehicleIdentificationNumber() {
        return this.vehicleIdentificationNumber;
    }

    public int hashCode() {
        MessageMetadata messageMetadata = this.messageMetadata;
        int iHashCode = (messageMetadata != null ? messageMetadata.hashCode() : 0) * 31;
        RobotDeliveryOperationType robotDeliveryOperationType = this.operationType;
        int iHashCode2 = (iHashCode + (robotDeliveryOperationType != null ? robotDeliveryOperationType.hashCode() : 0)) * 31;
        String str = this.robotTransporterId;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        List<PackageEntity> list = this.packages;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        VehicleGNSSLocation vehicleGNSSLocation = this.vehicleGNSSLocation;
        int iHashCode5 = (iHashCode4 + (vehicleGNSSLocation != null ? vehicleGNSSLocation.hashCode() : 0)) * 31;
        String str2 = this.vehicleIdentificationNumber;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RobotDeliveryOperationRequest(messageMetadata=");
        sb.append(this.messageMetadata);
        sb.append(", operationType=");
        sb.append(this.operationType);
        sb.append(", robotTransporterId=");
        sb.append(this.robotTransporterId);
        sb.append(", packages=");
        sb.append(this.packages);
        sb.append(", vehicleGNSSLocation=");
        sb.append(this.vehicleGNSSLocation);
        sb.append(", vehicleIdentificationNumber=");
        return G$$ExternalSyntheticOutline0.m(sb, this.vehicleIdentificationNumber, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
