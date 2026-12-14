package com.citibox.devices.domain.models;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationRequestDomainModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/citibox/devices/domain/models/OperationRequestDomainModel;", "", LocationCadenceMessageParser.KEY_COMMAND, "", "operationPath", "", MadsConstants.JSON_DEVICE_TOKEN, "([BLjava/lang/String;Ljava/lang/String;)V", "getCommand", "()[B", "getDeviceToken", "()Ljava/lang/String;", "getOperationPath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "android-lib-devices-domain"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class OperationRequestDomainModel {
    public final byte[] command;
    public final String deviceToken;
    public final String operationPath;

    public OperationRequestDomainModel(byte[] command, String operationPath, String deviceToken) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(operationPath, "operationPath");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        this.command = command;
        this.operationPath = operationPath;
        this.deviceToken = deviceToken;
    }

    public static /* synthetic */ OperationRequestDomainModel copy$default(OperationRequestDomainModel operationRequestDomainModel, byte[] bArr, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bArr = operationRequestDomainModel.command;
        }
        if ((i2 & 2) != 0) {
            str = operationRequestDomainModel.operationPath;
        }
        if ((i2 & 4) != 0) {
            str2 = operationRequestDomainModel.deviceToken;
        }
        return operationRequestDomainModel.copy(bArr, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOperationPath() {
        return this.operationPath;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final OperationRequestDomainModel copy(byte[] command, String operationPath, String deviceToken) {
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(operationPath, "operationPath");
        Intrinsics.checkNotNullParameter(deviceToken, "deviceToken");
        return new OperationRequestDomainModel(command, operationPath, deviceToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(OperationRequestDomainModel.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.citibox.devices.domain.models.OperationRequestDomainModel");
        OperationRequestDomainModel operationRequestDomainModel = (OperationRequestDomainModel) other;
        return Arrays.equals(this.command, operationRequestDomainModel.command) && Intrinsics.areEqual(this.operationPath, operationRequestDomainModel.operationPath);
    }

    public final byte[] getCommand() {
        return this.command;
    }

    public final String getDeviceToken() {
        return this.deviceToken;
    }

    public final String getOperationPath() {
        return this.operationPath;
    }

    public int hashCode() {
        return this.operationPath.hashCode() + (Arrays.hashCode(this.command) * 31);
    }

    public String toString() {
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("OperationRequestDomainModel(command=", Arrays.toString(this.command), ", operationPath=", this.operationPath, ", deviceToken="), this.deviceToken, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
