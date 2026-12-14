package com.amazon.rabbit.android.business.tasks.beginTRExecution;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinishPickupResult.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/business/tasks/beginTRExecution/FinishPickupResult;", "", "executedTrIds", "", "", "isItineraryRefreshNeeded", "", "<init>", "(Ljava/util/List;Z)V", "getExecutedTrIds", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FinishPickupResult {
    private final List<String> executedTrIds;
    private final boolean isItineraryRefreshNeeded;

    public FinishPickupResult(List<String> executedTrIds, boolean z2) {
        Intrinsics.checkNotNullParameter(executedTrIds, "executedTrIds");
        this.executedTrIds = executedTrIds;
        this.isItineraryRefreshNeeded = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinishPickupResult copy$default(FinishPickupResult finishPickupResult, List list, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = finishPickupResult.executedTrIds;
        }
        if ((i2 & 2) != 0) {
            z2 = finishPickupResult.isItineraryRefreshNeeded;
        }
        return finishPickupResult.copy(list, z2);
    }

    public final List<String> component1() {
        return this.executedTrIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsItineraryRefreshNeeded() {
        return this.isItineraryRefreshNeeded;
    }

    public final FinishPickupResult copy(List<String> executedTrIds, boolean isItineraryRefreshNeeded) {
        Intrinsics.checkNotNullParameter(executedTrIds, "executedTrIds");
        return new FinishPickupResult(executedTrIds, isItineraryRefreshNeeded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinishPickupResult)) {
            return false;
        }
        FinishPickupResult finishPickupResult = (FinishPickupResult) other;
        return Intrinsics.areEqual(this.executedTrIds, finishPickupResult.executedTrIds) && this.isItineraryRefreshNeeded == finishPickupResult.isItineraryRefreshNeeded;
    }

    public final List<String> getExecutedTrIds() {
        return this.executedTrIds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isItineraryRefreshNeeded) + (this.executedTrIds.hashCode() * 31);
    }

    public final boolean isItineraryRefreshNeeded() {
        return this.isItineraryRefreshNeeded;
    }

    public String toString() {
        return "FinishPickupResult(executedTrIds=" + this.executedTrIds + ", isItineraryRefreshNeeded=" + this.isItineraryRefreshNeeded + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
