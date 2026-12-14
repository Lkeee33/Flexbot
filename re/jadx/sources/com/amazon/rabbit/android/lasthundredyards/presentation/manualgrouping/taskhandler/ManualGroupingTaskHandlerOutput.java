package com.amazon.rabbit.android.lasthundredyards.presentation.manualgrouping.taskhandler;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualGroupingTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/presentation/manualgrouping/taskhandler/ManualGroupingTaskHandlerOutput;", "", "lastHundredYardsManuallyGroupedFulfillmentIds", "", "", "lastHundredYardsManuallyUngroupedFulfillmentIds", "isUpdated", "", "<init>", "(Ljava/util/Set;Ljava/util/Set;Z)V", "getLastHundredYardsManuallyGroupedFulfillmentIds", "()Ljava/util/Set;", "getLastHundredYardsManuallyUngroupedFulfillmentIds", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManualGroupingTaskHandlerOutput {
    private final boolean isUpdated;
    private final Set<String> lastHundredYardsManuallyGroupedFulfillmentIds;
    private final Set<String> lastHundredYardsManuallyUngroupedFulfillmentIds;

    public ManualGroupingTaskHandlerOutput(Set<String> lastHundredYardsManuallyGroupedFulfillmentIds, Set<String> lastHundredYardsManuallyUngroupedFulfillmentIds, boolean z2) {
        Intrinsics.checkNotNullParameter(lastHundredYardsManuallyGroupedFulfillmentIds, "lastHundredYardsManuallyGroupedFulfillmentIds");
        Intrinsics.checkNotNullParameter(lastHundredYardsManuallyUngroupedFulfillmentIds, "lastHundredYardsManuallyUngroupedFulfillmentIds");
        this.lastHundredYardsManuallyGroupedFulfillmentIds = lastHundredYardsManuallyGroupedFulfillmentIds;
        this.lastHundredYardsManuallyUngroupedFulfillmentIds = lastHundredYardsManuallyUngroupedFulfillmentIds;
        this.isUpdated = z2;
    }

    public /* synthetic */ ManualGroupingTaskHandlerOutput(Set set, Set set2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? SetsKt__SetsKt.emptySet() : set, (i2 & 2) != 0 ? SetsKt__SetsKt.emptySet() : set2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManualGroupingTaskHandlerOutput copy$default(ManualGroupingTaskHandlerOutput manualGroupingTaskHandlerOutput, Set set, Set set2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            set = manualGroupingTaskHandlerOutput.lastHundredYardsManuallyGroupedFulfillmentIds;
        }
        if ((i2 & 2) != 0) {
            set2 = manualGroupingTaskHandlerOutput.lastHundredYardsManuallyUngroupedFulfillmentIds;
        }
        if ((i2 & 4) != 0) {
            z2 = manualGroupingTaskHandlerOutput.isUpdated;
        }
        return manualGroupingTaskHandlerOutput.copy(set, set2, z2);
    }

    public final Set<String> component1() {
        return this.lastHundredYardsManuallyGroupedFulfillmentIds;
    }

    public final Set<String> component2() {
        return this.lastHundredYardsManuallyUngroupedFulfillmentIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsUpdated() {
        return this.isUpdated;
    }

    public final ManualGroupingTaskHandlerOutput copy(Set<String> lastHundredYardsManuallyGroupedFulfillmentIds, Set<String> lastHundredYardsManuallyUngroupedFulfillmentIds, boolean isUpdated) {
        Intrinsics.checkNotNullParameter(lastHundredYardsManuallyGroupedFulfillmentIds, "lastHundredYardsManuallyGroupedFulfillmentIds");
        Intrinsics.checkNotNullParameter(lastHundredYardsManuallyUngroupedFulfillmentIds, "lastHundredYardsManuallyUngroupedFulfillmentIds");
        return new ManualGroupingTaskHandlerOutput(lastHundredYardsManuallyGroupedFulfillmentIds, lastHundredYardsManuallyUngroupedFulfillmentIds, isUpdated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualGroupingTaskHandlerOutput)) {
            return false;
        }
        ManualGroupingTaskHandlerOutput manualGroupingTaskHandlerOutput = (ManualGroupingTaskHandlerOutput) other;
        return Intrinsics.areEqual(this.lastHundredYardsManuallyGroupedFulfillmentIds, manualGroupingTaskHandlerOutput.lastHundredYardsManuallyGroupedFulfillmentIds) && Intrinsics.areEqual(this.lastHundredYardsManuallyUngroupedFulfillmentIds, manualGroupingTaskHandlerOutput.lastHundredYardsManuallyUngroupedFulfillmentIds) && this.isUpdated == manualGroupingTaskHandlerOutput.isUpdated;
    }

    public final Set<String> getLastHundredYardsManuallyGroupedFulfillmentIds() {
        return this.lastHundredYardsManuallyGroupedFulfillmentIds;
    }

    public final Set<String> getLastHundredYardsManuallyUngroupedFulfillmentIds() {
        return this.lastHundredYardsManuallyUngroupedFulfillmentIds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isUpdated) + FtsTableInfo$$ExternalSyntheticOutline0.m(this.lastHundredYardsManuallyUngroupedFulfillmentIds, this.lastHundredYardsManuallyGroupedFulfillmentIds.hashCode() * 31, 31);
    }

    public final boolean isUpdated() {
        return this.isUpdated;
    }

    public String toString() {
        Set<String> set = this.lastHundredYardsManuallyGroupedFulfillmentIds;
        Set<String> set2 = this.lastHundredYardsManuallyUngroupedFulfillmentIds;
        boolean z2 = this.isUpdated;
        StringBuilder sb = new StringBuilder("ManualGroupingTaskHandlerOutput(lastHundredYardsManuallyGroupedFulfillmentIds=");
        sb.append(set);
        sb.append(", lastHundredYardsManuallyUngroupedFulfillmentIds=");
        sb.append(set2);
        sb.append(", isUpdated=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
