package com.amazon.kirchhoff.nodes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.ReactNativeHost$$ExternalSyntheticLambda0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataConsumerOptions.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/kirchhoff/nodes/DataConsumerOptions;", "", "dataOutputRateMs", "", "flowName", "", "<init>", "(ILjava/lang/String;)V", "getDataOutputRateMs", "()I", "getFlowName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DataConsumerOptions {
    private final int dataOutputRateMs;
    private final String flowName;

    public DataConsumerOptions(int i2, String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        this.dataOutputRateMs = i2;
        this.flowName = flowName;
    }

    public /* synthetic */ DataConsumerOptions(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ DataConsumerOptions copy$default(DataConsumerOptions dataConsumerOptions, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = dataConsumerOptions.dataOutputRateMs;
        }
        if ((i3 & 2) != 0) {
            str = dataConsumerOptions.flowName;
        }
        return dataConsumerOptions.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDataOutputRateMs() {
        return this.dataOutputRateMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    public final DataConsumerOptions copy(int dataOutputRateMs, String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return new DataConsumerOptions(dataOutputRateMs, flowName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataConsumerOptions)) {
            return false;
        }
        DataConsumerOptions dataConsumerOptions = (DataConsumerOptions) other;
        return this.dataOutputRateMs == dataConsumerOptions.dataOutputRateMs && Intrinsics.areEqual(this.flowName, dataConsumerOptions.flowName);
    }

    public final int getDataOutputRateMs() {
        return this.dataOutputRateMs;
    }

    public final String getFlowName() {
        return this.flowName;
    }

    public int hashCode() {
        return this.flowName.hashCode() + (Integer.hashCode(this.dataOutputRateMs) * 31);
    }

    public String toString() {
        return ReactNativeHost$$ExternalSyntheticLambda0.m(this.dataOutputRateMs, "DataConsumerOptions(dataOutputRateMs=", ", flowName=", this.flowName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
