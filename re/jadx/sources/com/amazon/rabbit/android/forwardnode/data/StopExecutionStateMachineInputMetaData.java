package com.amazon.rabbit.android.forwardnode.data;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnchorPointStateMachineInput.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/StopExecutionStateMachineInputMetaData;", "", "transporterInfo", "Lcom/amazon/rabbit/android/forwardnode/data/TransporterInfo;", ExecutionEventDaoConstants.COLUMN_SEQUENCE_ID, "", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/data/TransporterInfo;Ljava/lang/String;)V", "getTransporterInfo", "()Lcom/amazon/rabbit/android/forwardnode/data/TransporterInfo;", "getSequenceId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopExecutionStateMachineInputMetaData {
    private final String sequenceId;
    private final TransporterInfo transporterInfo;

    public StopExecutionStateMachineInputMetaData(TransporterInfo transporterInfo, String sequenceId) {
        Intrinsics.checkNotNullParameter(transporterInfo, "transporterInfo");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        this.transporterInfo = transporterInfo;
        this.sequenceId = sequenceId;
    }

    public static /* synthetic */ StopExecutionStateMachineInputMetaData copy$default(StopExecutionStateMachineInputMetaData stopExecutionStateMachineInputMetaData, TransporterInfo transporterInfo, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            transporterInfo = stopExecutionStateMachineInputMetaData.transporterInfo;
        }
        if ((i2 & 2) != 0) {
            str = stopExecutionStateMachineInputMetaData.sequenceId;
        }
        return stopExecutionStateMachineInputMetaData.copy(transporterInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TransporterInfo getTransporterInfo() {
        return this.transporterInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSequenceId() {
        return this.sequenceId;
    }

    public final StopExecutionStateMachineInputMetaData copy(TransporterInfo transporterInfo, String sequenceId) {
        Intrinsics.checkNotNullParameter(transporterInfo, "transporterInfo");
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        return new StopExecutionStateMachineInputMetaData(transporterInfo, sequenceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopExecutionStateMachineInputMetaData)) {
            return false;
        }
        StopExecutionStateMachineInputMetaData stopExecutionStateMachineInputMetaData = (StopExecutionStateMachineInputMetaData) other;
        return Intrinsics.areEqual(this.transporterInfo, stopExecutionStateMachineInputMetaData.transporterInfo) && Intrinsics.areEqual(this.sequenceId, stopExecutionStateMachineInputMetaData.sequenceId);
    }

    public final String getSequenceId() {
        return this.sequenceId;
    }

    public final TransporterInfo getTransporterInfo() {
        return this.transporterInfo;
    }

    public int hashCode() {
        return this.sequenceId.hashCode() + (this.transporterInfo.hashCode() * 31);
    }

    public String toString() {
        return "StopExecutionStateMachineInputMetaData(transporterInfo=" + this.transporterInfo + ", sequenceId=" + this.sequenceId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
