package com.amazon.flex.rabbit.sentinel.model;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.rabbit.sentinel.statemachine.tools.SentinelSMStatusType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceTaskStatus.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0013J\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u0015J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/model/DeviceTaskStatus;", "", "verificationTaskId", "", "verificationTaskStatus", "Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "deviceVerificationTaskStatus", "", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;Ljava/util/Map;)V", "getVerificationTaskId$RabbitSentinelAndroid_release", "()Ljava/lang/String;", "getVerificationTaskStatus$RabbitSentinelAndroid_release", "()Lcom/amazon/flex/rabbit/sentinel/statemachine/tools/SentinelSMStatusType$InstructionStatus;", "getDeviceVerificationTaskStatus$RabbitSentinelAndroid_release", "()Ljava/util/Map;", "component1", "component1$RabbitSentinelAndroid_release", "component2", "component2$RabbitSentinelAndroid_release", "component3", "component3$RabbitSentinelAndroid_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeviceTaskStatus {
    public static final int $stable = 8;
    private final Map<String, SentinelSMStatusType.InstructionStatus> deviceVerificationTaskStatus;
    private final String verificationTaskId;
    private final SentinelSMStatusType.InstructionStatus verificationTaskStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceTaskStatus(String verificationTaskId, SentinelSMStatusType.InstructionStatus verificationTaskStatus, Map<String, ? extends SentinelSMStatusType.InstructionStatus> map) {
        Intrinsics.checkNotNullParameter(verificationTaskId, "verificationTaskId");
        Intrinsics.checkNotNullParameter(verificationTaskStatus, "verificationTaskStatus");
        this.verificationTaskId = verificationTaskId;
        this.verificationTaskStatus = verificationTaskStatus;
        this.deviceVerificationTaskStatus = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeviceTaskStatus copy$default(DeviceTaskStatus deviceTaskStatus, String str, SentinelSMStatusType.InstructionStatus instructionStatus, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deviceTaskStatus.verificationTaskId;
        }
        if ((i2 & 2) != 0) {
            instructionStatus = deviceTaskStatus.verificationTaskStatus;
        }
        if ((i2 & 4) != 0) {
            map = deviceTaskStatus.deviceVerificationTaskStatus;
        }
        return deviceTaskStatus.copy(str, instructionStatus, map);
    }

    /* JADX INFO: renamed from: component1$RabbitSentinelAndroid_release, reason: from getter */
    public final String getVerificationTaskId() {
        return this.verificationTaskId;
    }

    /* JADX INFO: renamed from: component2$RabbitSentinelAndroid_release, reason: from getter */
    public final SentinelSMStatusType.InstructionStatus getVerificationTaskStatus() {
        return this.verificationTaskStatus;
    }

    public final Map<String, SentinelSMStatusType.InstructionStatus> component3$RabbitSentinelAndroid_release() {
        return this.deviceVerificationTaskStatus;
    }

    public final DeviceTaskStatus copy(String verificationTaskId, SentinelSMStatusType.InstructionStatus verificationTaskStatus, Map<String, ? extends SentinelSMStatusType.InstructionStatus> deviceVerificationTaskStatus) {
        Intrinsics.checkNotNullParameter(verificationTaskId, "verificationTaskId");
        Intrinsics.checkNotNullParameter(verificationTaskStatus, "verificationTaskStatus");
        return new DeviceTaskStatus(verificationTaskId, verificationTaskStatus, deviceVerificationTaskStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceTaskStatus)) {
            return false;
        }
        DeviceTaskStatus deviceTaskStatus = (DeviceTaskStatus) other;
        return Intrinsics.areEqual(this.verificationTaskId, deviceTaskStatus.verificationTaskId) && this.verificationTaskStatus == deviceTaskStatus.verificationTaskStatus && Intrinsics.areEqual(this.deviceVerificationTaskStatus, deviceTaskStatus.deviceVerificationTaskStatus);
    }

    public final Map<String, SentinelSMStatusType.InstructionStatus> getDeviceVerificationTaskStatus$RabbitSentinelAndroid_release() {
        return this.deviceVerificationTaskStatus;
    }

    public final String getVerificationTaskId$RabbitSentinelAndroid_release() {
        return this.verificationTaskId;
    }

    public final SentinelSMStatusType.InstructionStatus getVerificationTaskStatus$RabbitSentinelAndroid_release() {
        return this.verificationTaskStatus;
    }

    public int hashCode() {
        int iHashCode = (this.verificationTaskStatus.hashCode() + (this.verificationTaskId.hashCode() * 31)) * 31;
        Map<String, SentinelSMStatusType.InstructionStatus> map = this.deviceVerificationTaskStatus;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        String str = this.verificationTaskId;
        SentinelSMStatusType.InstructionStatus instructionStatus = this.verificationTaskStatus;
        Map<String, SentinelSMStatusType.InstructionStatus> map = this.deviceVerificationTaskStatus;
        StringBuilder sb = new StringBuilder("DeviceTaskStatus(verificationTaskId=");
        sb.append(str);
        sb.append(", verificationTaskStatus=");
        sb.append(instructionStatus);
        sb.append(", deviceVerificationTaskStatus=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map, sb);
    }
}
