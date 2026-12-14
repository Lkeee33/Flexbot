package com.amazon.rabbit.vision.model.upload;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline1;
import a.Z$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import com.amazon.majixplatform.texmex.BaseTexMexInfoProvider;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.vision.model.WorkflowType;
import com.amazon.switchyard.sdk.core.device.DeviceInformationInspector;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoMetadata.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\tHÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u000eHÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J·\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0014\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020BHÖ\u0081\u0004J\n\u0010C\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019¨\u0006D"}, d2 = {"Lcom/amazon/rabbit/vision/model/upload/VideoMetadata;", "", "requestId", "", "requestorId", "taskId", "stopId", "transporterId", "requestSubmittedTimestamp", "", "requestNotifiedTimestamp", "recordStartTimestamp", "recordEndTimestamp", "workflowType", "Lcom/amazon/rabbit/vision/model/WorkflowType;", "deviceId", "deviceModel", DeviceInformationInspector.OS_VERSION, "routeId", ShipperContainerMessagePayload.SERVICE_AREA_ID, BaseTexMexInfoProvider.TRANSPORTER_TYPE, "transporterCountryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJJLcom/amazon/rabbit/vision/model/WorkflowType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getRequestorId", "getTaskId", "getStopId", "getTransporterId", "getRequestSubmittedTimestamp", "()J", "getRequestNotifiedTimestamp", "getRecordStartTimestamp", "getRecordEndTimestamp", "getWorkflowType", "()Lcom/amazon/rabbit/vision/model/WorkflowType;", "getDeviceId", "getDeviceModel", "getOsVersion", "getRouteId", "getServiceAreaId", "getTransporterType", "getTransporterCountryCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidVision_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VideoMetadata {
    private final String deviceId;
    private final String deviceModel;
    private final String osVersion;
    private final long recordEndTimestamp;
    private final long recordStartTimestamp;
    private final String requestId;
    private final long requestNotifiedTimestamp;
    private final long requestSubmittedTimestamp;
    private final String requestorId;
    private final String routeId;
    private final String serviceAreaId;
    private final String stopId;
    private final String taskId;
    private final String transporterCountryCode;
    private final String transporterId;
    private final String transporterType;
    private final WorkflowType workflowType;

    public VideoMetadata(String requestId, String requestorId, String taskId, String str, String transporterId, long j2, long j3, long j4, long j5, WorkflowType workflowType, String deviceId, String deviceModel, String osVersion, String str2, String serviceAreaId, String transporterType, String transporterCountryCode) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(requestorId, "requestorId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterCountryCode, "transporterCountryCode");
        this.requestId = requestId;
        this.requestorId = requestorId;
        this.taskId = taskId;
        this.stopId = str;
        this.transporterId = transporterId;
        this.requestSubmittedTimestamp = j2;
        this.requestNotifiedTimestamp = j3;
        this.recordStartTimestamp = j4;
        this.recordEndTimestamp = j5;
        this.workflowType = workflowType;
        this.deviceId = deviceId;
        this.deviceModel = deviceModel;
        this.osVersion = osVersion;
        this.routeId = str2;
        this.serviceAreaId = serviceAreaId;
        this.transporterType = transporterType;
        this.transporterCountryCode = transporterCountryCode;
    }

    public static /* synthetic */ VideoMetadata copy$default(VideoMetadata videoMetadata, String str, String str2, String str3, String str4, String str5, long j2, long j3, long j4, long j5, WorkflowType workflowType, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i2, Object obj) {
        String str13;
        String str14;
        String str15 = (i2 & 1) != 0 ? videoMetadata.requestId : str;
        String str16 = (i2 & 2) != 0 ? videoMetadata.requestorId : str2;
        String str17 = (i2 & 4) != 0 ? videoMetadata.taskId : str3;
        String str18 = (i2 & 8) != 0 ? videoMetadata.stopId : str4;
        String str19 = (i2 & 16) != 0 ? videoMetadata.transporterId : str5;
        long j6 = (i2 & 32) != 0 ? videoMetadata.requestSubmittedTimestamp : j2;
        long j7 = (i2 & 64) != 0 ? videoMetadata.requestNotifiedTimestamp : j3;
        long j8 = (i2 & 128) != 0 ? videoMetadata.recordStartTimestamp : j4;
        long j9 = (i2 & 256) != 0 ? videoMetadata.recordEndTimestamp : j5;
        WorkflowType workflowType2 = (i2 & 512) != 0 ? videoMetadata.workflowType : workflowType;
        String str20 = str15;
        String str21 = (i2 & 1024) != 0 ? videoMetadata.deviceId : str6;
        String str22 = (i2 & 2048) != 0 ? videoMetadata.deviceModel : str7;
        String str23 = (i2 & 4096) != 0 ? videoMetadata.osVersion : str8;
        String str24 = (i2 & 8192) != 0 ? videoMetadata.routeId : str9;
        String str25 = (i2 & 16384) != 0 ? videoMetadata.serviceAreaId : str10;
        String str26 = (i2 & 32768) != 0 ? videoMetadata.transporterType : str11;
        if ((i2 & 65536) != 0) {
            str14 = str26;
            str13 = videoMetadata.transporterCountryCode;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return videoMetadata.copy(str20, str16, str17, str18, str19, j6, j7, j8, j9, workflowType2, str21, str22, str23, str24, str25, str14, str13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTransporterType() {
        return this.transporterType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getTransporterCountryCode() {
        return this.transporterCountryCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestorId() {
        return this.requestorId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRequestSubmittedTimestamp() {
        return this.requestSubmittedTimestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getRequestNotifiedTimestamp() {
        return this.requestNotifiedTimestamp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getRecordStartTimestamp() {
        return this.recordStartTimestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getRecordEndTimestamp() {
        return this.recordEndTimestamp;
    }

    public final VideoMetadata copy(String requestId, String requestorId, String taskId, String stopId, String transporterId, long requestSubmittedTimestamp, long requestNotifiedTimestamp, long recordStartTimestamp, long recordEndTimestamp, WorkflowType workflowType, String deviceId, String deviceModel, String osVersion, String routeId, String serviceAreaId, String transporterType, String transporterCountryCode) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(requestorId, "requestorId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(serviceAreaId, "serviceAreaId");
        Intrinsics.checkNotNullParameter(transporterType, "transporterType");
        Intrinsics.checkNotNullParameter(transporterCountryCode, "transporterCountryCode");
        return new VideoMetadata(requestId, requestorId, taskId, stopId, transporterId, requestSubmittedTimestamp, requestNotifiedTimestamp, recordStartTimestamp, recordEndTimestamp, workflowType, deviceId, deviceModel, osVersion, routeId, serviceAreaId, transporterType, transporterCountryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoMetadata)) {
            return false;
        }
        VideoMetadata videoMetadata = (VideoMetadata) other;
        return Intrinsics.areEqual(this.requestId, videoMetadata.requestId) && Intrinsics.areEqual(this.requestorId, videoMetadata.requestorId) && Intrinsics.areEqual(this.taskId, videoMetadata.taskId) && Intrinsics.areEqual(this.stopId, videoMetadata.stopId) && Intrinsics.areEqual(this.transporterId, videoMetadata.transporterId) && this.requestSubmittedTimestamp == videoMetadata.requestSubmittedTimestamp && this.requestNotifiedTimestamp == videoMetadata.requestNotifiedTimestamp && this.recordStartTimestamp == videoMetadata.recordStartTimestamp && this.recordEndTimestamp == videoMetadata.recordEndTimestamp && this.workflowType == videoMetadata.workflowType && Intrinsics.areEqual(this.deviceId, videoMetadata.deviceId) && Intrinsics.areEqual(this.deviceModel, videoMetadata.deviceModel) && Intrinsics.areEqual(this.osVersion, videoMetadata.osVersion) && Intrinsics.areEqual(this.routeId, videoMetadata.routeId) && Intrinsics.areEqual(this.serviceAreaId, videoMetadata.serviceAreaId) && Intrinsics.areEqual(this.transporterType, videoMetadata.transporterType) && Intrinsics.areEqual(this.transporterCountryCode, videoMetadata.transporterCountryCode);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final long getRecordEndTimestamp() {
        return this.recordEndTimestamp;
    }

    public final long getRecordStartTimestamp() {
        return this.recordStartTimestamp;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final long getRequestNotifiedTimestamp() {
        return this.requestNotifiedTimestamp;
    }

    public final long getRequestSubmittedTimestamp() {
        return this.requestSubmittedTimestamp;
    }

    public final String getRequestorId() {
        return this.requestorId;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTransporterCountryCode() {
        return this.transporterCountryCode;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public final String getTransporterType() {
        return this.transporterType;
    }

    public final WorkflowType getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.requestorId), 31, this.taskId);
        String str = this.stopId;
        int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((this.workflowType.hashCode() + F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.transporterId), 31, this.requestSubmittedTimestamp), 31, this.requestNotifiedTimestamp), 31, this.recordStartTimestamp), 31, this.recordEndTimestamp)) * 31, 31, this.deviceId), 31, this.deviceModel), 31, this.osVersion);
        String str2 = this.routeId;
        return this.transporterCountryCode.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.serviceAreaId), 31, this.transporterType);
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.requestorId;
        String str3 = this.taskId;
        String str4 = this.stopId;
        String str5 = this.transporterId;
        long j2 = this.requestSubmittedTimestamp;
        long j3 = this.requestNotifiedTimestamp;
        long j4 = this.recordStartTimestamp;
        long j5 = this.recordEndTimestamp;
        WorkflowType workflowType = this.workflowType;
        String str6 = this.deviceId;
        String str7 = this.deviceModel;
        String str8 = this.osVersion;
        String str9 = this.routeId;
        String str10 = this.serviceAreaId;
        String str11 = this.transporterType;
        String str12 = this.transporterCountryCode;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("VideoMetadata(requestId=", str, ", requestorId=", str2, ", taskId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", stopId=", str4, ", transporterId=");
        Z$$ExternalSyntheticOutline0.m(j2, str5, ", requestSubmittedTimestamp=", sbM);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", requestNotifiedTimestamp=", ", recordStartTimestamp=", sbM);
        sbM.append(j4);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j5, ", recordEndTimestamp=", ", workflowType=", sbM);
        sbM.append(workflowType);
        sbM.append(", deviceId=");
        sbM.append(str6);
        sbM.append(", deviceModel=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", osVersion=", str8, ", routeId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str9, ", serviceAreaId=", str10, ", transporterType=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str11, ", transporterCountryCode=", str12, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
