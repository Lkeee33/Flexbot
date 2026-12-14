package com.amazon.rabbit.android.forwardnode.presentation.routeassignment;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchRouteAssignmentContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JF\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\tHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResult;", "", "success", "", "failureReason", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "rawFailureReason", "", MadsConstants.DURATION_MS, "", "wrongCodeScanned", "<init>", "(ZLcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;Ljava/lang/String;Ljava/lang/Integer;Z)V", "getSuccess", "()Z", "getFailureReason", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "getRawFailureReason", "()Ljava/lang/String;", "getDurationMs", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWrongCodeScanned", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResult;", "equals", "other", "hashCode", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FetchRouteAssignmentResult {
    private final Integer durationMs;
    private final FetchRouteAssignmentFailureReason failureReason;
    private final String rawFailureReason;
    private final boolean success;
    private final boolean wrongCodeScanned;

    public FetchRouteAssignmentResult(boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str, Integer num, boolean z3) {
        this.success = z2;
        this.failureReason = fetchRouteAssignmentFailureReason;
        this.rawFailureReason = str;
        this.durationMs = num;
        this.wrongCodeScanned = z3;
    }

    public /* synthetic */ FetchRouteAssignmentResult(boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str, Integer num, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : fetchRouteAssignmentFailureReason, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? false : z3);
    }

    public static /* synthetic */ FetchRouteAssignmentResult copy$default(FetchRouteAssignmentResult fetchRouteAssignmentResult, boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str, Integer num, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = fetchRouteAssignmentResult.success;
        }
        if ((i2 & 2) != 0) {
            fetchRouteAssignmentFailureReason = fetchRouteAssignmentResult.failureReason;
        }
        if ((i2 & 4) != 0) {
            str = fetchRouteAssignmentResult.rawFailureReason;
        }
        if ((i2 & 8) != 0) {
            num = fetchRouteAssignmentResult.durationMs;
        }
        if ((i2 & 16) != 0) {
            z3 = fetchRouteAssignmentResult.wrongCodeScanned;
        }
        boolean z4 = z3;
        String str2 = str;
        return fetchRouteAssignmentResult.copy(z2, fetchRouteAssignmentFailureReason, str2, num, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FetchRouteAssignmentFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRawFailureReason() {
        return this.rawFailureReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWrongCodeScanned() {
        return this.wrongCodeScanned;
    }

    public final FetchRouteAssignmentResult copy(boolean success, FetchRouteAssignmentFailureReason failureReason, String rawFailureReason, Integer durationMs, boolean wrongCodeScanned) {
        return new FetchRouteAssignmentResult(success, failureReason, rawFailureReason, durationMs, wrongCodeScanned);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchRouteAssignmentResult)) {
            return false;
        }
        FetchRouteAssignmentResult fetchRouteAssignmentResult = (FetchRouteAssignmentResult) other;
        return this.success == fetchRouteAssignmentResult.success && this.failureReason == fetchRouteAssignmentResult.failureReason && Intrinsics.areEqual(this.rawFailureReason, fetchRouteAssignmentResult.rawFailureReason) && Intrinsics.areEqual(this.durationMs, fetchRouteAssignmentResult.durationMs) && this.wrongCodeScanned == fetchRouteAssignmentResult.wrongCodeScanned;
    }

    public final Integer getDurationMs() {
        return this.durationMs;
    }

    public final FetchRouteAssignmentFailureReason getFailureReason() {
        return this.failureReason;
    }

    public final String getRawFailureReason() {
        return this.rawFailureReason;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final boolean getWrongCodeScanned() {
        return this.wrongCodeScanned;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason = this.failureReason;
        int iHashCode2 = (iHashCode + (fetchRouteAssignmentFailureReason == null ? 0 : fetchRouteAssignmentFailureReason.hashCode())) * 31;
        String str = this.rawFailureReason;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.durationMs;
        return Boolean.hashCode(this.wrongCodeScanned) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        boolean z2 = this.success;
        FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason = this.failureReason;
        String str = this.rawFailureReason;
        Integer num = this.durationMs;
        boolean z3 = this.wrongCodeScanned;
        StringBuilder sb = new StringBuilder("FetchRouteAssignmentResult(success=");
        sb.append(z2);
        sb.append(", failureReason=");
        sb.append(fetchRouteAssignmentFailureReason);
        sb.append(", rawFailureReason=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str, ", durationMs=", ", wrongCodeScanned=", sb);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
