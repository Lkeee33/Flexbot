package com.amazon.rabbit.unifiedautoassign.displayuserprogress;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayProgressContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/DisplayProgressContract;", "", "progressType", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ProgressType;", "executionType", "Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ExecutionType;", "firstDeliveryAddress", "", "<init>", "(Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ProgressType;Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ExecutionType;Ljava/lang/String;)V", "getProgressType", "()Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ProgressType;", "getExecutionType", "()Lcom/amazon/rabbit/unifiedautoassign/displayuserprogress/ExecutionType;", "getFirstDeliveryAddress", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayProgressContract {
    public static final int $stable = 0;
    private final ExecutionType executionType;
    private final String firstDeliveryAddress;
    private final ProgressType progressType;

    public DisplayProgressContract(ProgressType progressType, ExecutionType executionType, String str) {
        Intrinsics.checkNotNullParameter(progressType, "progressType");
        this.progressType = progressType;
        this.executionType = executionType;
        this.firstDeliveryAddress = str;
    }

    public /* synthetic */ DisplayProgressContract(ProgressType progressType, ExecutionType executionType, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(progressType, (i2 & 2) != 0 ? ExecutionType.MULTI_TURN : executionType, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ DisplayProgressContract copy$default(DisplayProgressContract displayProgressContract, ProgressType progressType, ExecutionType executionType, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            progressType = displayProgressContract.progressType;
        }
        if ((i2 & 2) != 0) {
            executionType = displayProgressContract.executionType;
        }
        if ((i2 & 4) != 0) {
            str = displayProgressContract.firstDeliveryAddress;
        }
        return displayProgressContract.copy(progressType, executionType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProgressType getProgressType() {
        return this.progressType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ExecutionType getExecutionType() {
        return this.executionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstDeliveryAddress() {
        return this.firstDeliveryAddress;
    }

    public final DisplayProgressContract copy(ProgressType progressType, ExecutionType executionType, String firstDeliveryAddress) {
        Intrinsics.checkNotNullParameter(progressType, "progressType");
        return new DisplayProgressContract(progressType, executionType, firstDeliveryAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayProgressContract)) {
            return false;
        }
        DisplayProgressContract displayProgressContract = (DisplayProgressContract) other;
        return this.progressType == displayProgressContract.progressType && this.executionType == displayProgressContract.executionType && Intrinsics.areEqual(this.firstDeliveryAddress, displayProgressContract.firstDeliveryAddress);
    }

    public final ExecutionType getExecutionType() {
        return this.executionType;
    }

    public final String getFirstDeliveryAddress() {
        return this.firstDeliveryAddress;
    }

    public final ProgressType getProgressType() {
        return this.progressType;
    }

    public int hashCode() {
        int iHashCode = this.progressType.hashCode() * 31;
        ExecutionType executionType = this.executionType;
        int iHashCode2 = (iHashCode + (executionType == null ? 0 : executionType.hashCode())) * 31;
        String str = this.firstDeliveryAddress;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        ProgressType progressType = this.progressType;
        ExecutionType executionType = this.executionType;
        String str = this.firstDeliveryAddress;
        StringBuilder sb = new StringBuilder("DisplayProgressContract(progressType=");
        sb.append(progressType);
        sb.append(", executionType=");
        sb.append(executionType);
        sb.append(", firstDeliveryAddress=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
