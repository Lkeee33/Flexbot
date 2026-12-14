package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastereturntostation;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteReturnToStationContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastereturntostation/WADMGetMinimalContainerResponse;", "", "containerId", "", "containerVersion", "", "wasteProfileId", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "getContainerId", "()Ljava/lang/String;", "getContainerVersion", "()J", "getWasteProfileId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WADMGetMinimalContainerResponse {
    private final String containerId;
    private final long containerVersion;
    private final String wasteProfileId;

    public WADMGetMinimalContainerResponse(String containerId, long j2, String wasteProfileId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(wasteProfileId, "wasteProfileId");
        this.containerId = containerId;
        this.containerVersion = j2;
        this.wasteProfileId = wasteProfileId;
    }

    public static /* synthetic */ WADMGetMinimalContainerResponse copy$default(WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse, String str, long j2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wADMGetMinimalContainerResponse.containerId;
        }
        if ((i2 & 2) != 0) {
            j2 = wADMGetMinimalContainerResponse.containerVersion;
        }
        if ((i2 & 4) != 0) {
            str2 = wADMGetMinimalContainerResponse.wasteProfileId;
        }
        return wADMGetMinimalContainerResponse.copy(str, j2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContainerId() {
        return this.containerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getContainerVersion() {
        return this.containerVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWasteProfileId() {
        return this.wasteProfileId;
    }

    public final WADMGetMinimalContainerResponse copy(String containerId, long containerVersion, String wasteProfileId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(wasteProfileId, "wasteProfileId");
        return new WADMGetMinimalContainerResponse(containerId, containerVersion, wasteProfileId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WADMGetMinimalContainerResponse)) {
            return false;
        }
        WADMGetMinimalContainerResponse wADMGetMinimalContainerResponse = (WADMGetMinimalContainerResponse) other;
        return Intrinsics.areEqual(this.containerId, wADMGetMinimalContainerResponse.containerId) && this.containerVersion == wADMGetMinimalContainerResponse.containerVersion && Intrinsics.areEqual(this.wasteProfileId, wADMGetMinimalContainerResponse.wasteProfileId);
    }

    public final String getContainerId() {
        return this.containerId;
    }

    public final long getContainerVersion() {
        return this.containerVersion;
    }

    public final String getWasteProfileId() {
        return this.wasteProfileId;
    }

    public int hashCode() {
        return this.wasteProfileId.hashCode() + F$$ExternalSyntheticOutline1.m(this.containerId.hashCode() * 31, 31, this.containerVersion);
    }

    public String toString() {
        String str = this.containerId;
        long j2 = this.containerVersion;
        return MetricSchema$$ExternalSyntheticOutline1.m(DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "WADMGetMinimalContainerResponse(containerId=", str, ", containerVersion="), ", wasteProfileId=", this.wasteProfileId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
