package com.amazon.rabbit.android.presentation.stops;

import a.D$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CanceledStopViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JH\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/CanceledStopViewState;", "", "numberOfPackages", "", "returnToStation", "", "isHubRescheduledErrorToBeShown", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "trs", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "<init>", "(IZLjava/lang/Boolean;Lcom/amazon/rabbit/android/data/stops/model/Stop;Ljava/util/List;)V", "getNumberOfPackages", "()I", "getReturnToStation", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStop", "()Lcom/amazon/rabbit/android/data/stops/model/Stop;", "getTrs", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(IZLjava/lang/Boolean;Lcom/amazon/rabbit/android/data/stops/model/Stop;Ljava/util/List;)Lcom/amazon/rabbit/android/presentation/stops/CanceledStopViewState;", "equals", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CanceledStopViewState {
    public static final int $stable = 8;
    private final Boolean isHubRescheduledErrorToBeShown;
    private final int numberOfPackages;
    private final boolean returnToStation;
    private final Stop stop;
    private final List<TransportRequest> trs;

    public CanceledStopViewState(int i2, boolean z2, Boolean bool, Stop stop, List<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(trs, "trs");
        this.numberOfPackages = i2;
        this.returnToStation = z2;
        this.isHubRescheduledErrorToBeShown = bool;
        this.stop = stop;
        this.trs = trs;
    }

    public /* synthetic */ CanceledStopViewState(int i2, boolean z2, Boolean bool, Stop stop, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, z2, (i3 & 4) != 0 ? Boolean.FALSE : bool, stop, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CanceledStopViewState copy$default(CanceledStopViewState canceledStopViewState, int i2, boolean z2, Boolean bool, Stop stop, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = canceledStopViewState.numberOfPackages;
        }
        if ((i3 & 2) != 0) {
            z2 = canceledStopViewState.returnToStation;
        }
        if ((i3 & 4) != 0) {
            bool = canceledStopViewState.isHubRescheduledErrorToBeShown;
        }
        if ((i3 & 8) != 0) {
            stop = canceledStopViewState.stop;
        }
        if ((i3 & 16) != 0) {
            list = canceledStopViewState.trs;
        }
        List list2 = list;
        Boolean bool2 = bool;
        return canceledStopViewState.copy(i2, z2, bool2, stop, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumberOfPackages() {
        return this.numberOfPackages;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getReturnToStation() {
        return this.returnToStation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getIsHubRescheduledErrorToBeShown() {
        return this.isHubRescheduledErrorToBeShown;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Stop getStop() {
        return this.stop;
    }

    public final List<TransportRequest> component5() {
        return this.trs;
    }

    public final CanceledStopViewState copy(int numberOfPackages, boolean returnToStation, Boolean isHubRescheduledErrorToBeShown, Stop stop, List<TransportRequest> trs) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(trs, "trs");
        return new CanceledStopViewState(numberOfPackages, returnToStation, isHubRescheduledErrorToBeShown, stop, trs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CanceledStopViewState)) {
            return false;
        }
        CanceledStopViewState canceledStopViewState = (CanceledStopViewState) other;
        return this.numberOfPackages == canceledStopViewState.numberOfPackages && this.returnToStation == canceledStopViewState.returnToStation && Intrinsics.areEqual(this.isHubRescheduledErrorToBeShown, canceledStopViewState.isHubRescheduledErrorToBeShown) && Intrinsics.areEqual(this.stop, canceledStopViewState.stop) && Intrinsics.areEqual(this.trs, canceledStopViewState.trs);
    }

    public final int getNumberOfPackages() {
        return this.numberOfPackages;
    }

    public final boolean getReturnToStation() {
        return this.returnToStation;
    }

    public final Stop getStop() {
        return this.stop;
    }

    public final List<TransportRequest> getTrs() {
        return this.trs;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(Integer.hashCode(this.numberOfPackages) * 31, 31, this.returnToStation);
        Boolean bool = this.isHubRescheduledErrorToBeShown;
        return this.trs.hashCode() + ((this.stop.hashCode() + ((iM + (bool == null ? 0 : bool.hashCode())) * 31)) * 31);
    }

    public final Boolean isHubRescheduledErrorToBeShown() {
        return this.isHubRescheduledErrorToBeShown;
    }

    public String toString() {
        int i2 = this.numberOfPackages;
        boolean z2 = this.returnToStation;
        Boolean bool = this.isHubRescheduledErrorToBeShown;
        Stop stop = this.stop;
        List<TransportRequest> list = this.trs;
        StringBuilder sb = new StringBuilder("CanceledStopViewState(numberOfPackages=");
        sb.append(i2);
        sb.append(", returnToStation=");
        sb.append(z2);
        sb.append(", isHubRescheduledErrorToBeShown=");
        sb.append(bool);
        sb.append(", stop=");
        sb.append(stop);
        sb.append(", trs=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
