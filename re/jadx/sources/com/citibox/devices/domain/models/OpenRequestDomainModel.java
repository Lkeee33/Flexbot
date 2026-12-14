package com.citibox.devices.domain.models;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenRequestDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/citibox/devices/domain/models/OpenRequestDomainModel;", "", "operationPath", "", MadsConstants.JSON_DEVICE_TOKEN, "(Ljava/lang/String;Ljava/lang/String;)V", "getDeviceToken", "()Ljava/lang/String;", "getOperationPath", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class OpenRequestDomainModel {
    public final String deviceToken;
    public final String operationPath;

    public OpenRequestDomainModel(String operationPath, String deviceToken) {
        Intrinsics.checkNotNullParameter(operationPath, "operationPath");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        this.operationPath = operationPath;
        this.deviceToken = deviceToken;
    }

    public static /* synthetic */ OpenRequestDomainModel copy$default(OpenRequestDomainModel openRequestDomainModel, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = openRequestDomainModel.operationPath;
        }
        if ((i2 & 2) != 0) {
            str2 = openRequestDomainModel.deviceToken;
        }
        return openRequestDomainModel.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperationPath() {
        return this.operationPath;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final OpenRequestDomainModel copy(String operationPath, String deviceToken) {
        Intrinsics.checkNotNullParameter(operationPath, "operationPath");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        return new OpenRequestDomainModel(operationPath, deviceToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenRequestDomainModel)) {
            return false;
        }
        OpenRequestDomainModel openRequestDomainModel = (OpenRequestDomainModel) other;
        return Intrinsics.areEqual(this.operationPath, openRequestDomainModel.operationPath) && Intrinsics.areEqual(this.deviceToken, openRequestDomainModel.deviceToken);
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getOperationPath() {
        return this.operationPath;
    }

    public int hashCode() {
        return this.deviceToken.hashCode() + (this.operationPath.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("OpenRequestDomainModel(operationPath=", this.operationPath, ", deviceToken=", this.deviceToken, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
