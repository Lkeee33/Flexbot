package com.amazon.rabbit.android.forwardnode.presentation.loadingscreen;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.loadingscreen.LoadingScreenContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForItineraryRefreshContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/loadingscreen/WaitForItineraryRefreshContract;", "", "forwardNodeId", "", "loadingScreenContract", "Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenContract;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenContract;)V", "getForwardNodeId", "()Ljava/lang/String;", "getLoadingScreenContract", "()Lcom/amazon/rabbit/android/presentation/loadingscreen/LoadingScreenContract;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitForItineraryRefreshContract {
    private final String forwardNodeId;
    private final LoadingScreenContract loadingScreenContract;

    public WaitForItineraryRefreshContract(String forwardNodeId, LoadingScreenContract loadingScreenContract) {
        Intrinsics.checkNotNullParameter(forwardNodeId, "forwardNodeId");
        Intrinsics.checkNotNullParameter(loadingScreenContract, "loadingScreenContract");
        this.forwardNodeId = forwardNodeId;
        this.loadingScreenContract = loadingScreenContract;
    }

    public /* synthetic */ WaitForItineraryRefreshContract(String str, LoadingScreenContract loadingScreenContract, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? new LoadingScreenContract(0, 0, null, null, 15, null) : loadingScreenContract);
    }

    public static /* synthetic */ WaitForItineraryRefreshContract copy$default(WaitForItineraryRefreshContract waitForItineraryRefreshContract, String str, LoadingScreenContract loadingScreenContract, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = waitForItineraryRefreshContract.forwardNodeId;
        }
        if ((i2 & 2) != 0) {
            loadingScreenContract = waitForItineraryRefreshContract.loadingScreenContract;
        }
        return waitForItineraryRefreshContract.copy(str, loadingScreenContract);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getForwardNodeId() {
        return this.forwardNodeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LoadingScreenContract getLoadingScreenContract() {
        return this.loadingScreenContract;
    }

    public final WaitForItineraryRefreshContract copy(String forwardNodeId, LoadingScreenContract loadingScreenContract) {
        Intrinsics.checkNotNullParameter(forwardNodeId, "forwardNodeId");
        Intrinsics.checkNotNullParameter(loadingScreenContract, "loadingScreenContract");
        return new WaitForItineraryRefreshContract(forwardNodeId, loadingScreenContract);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitForItineraryRefreshContract)) {
            return false;
        }
        WaitForItineraryRefreshContract waitForItineraryRefreshContract = (WaitForItineraryRefreshContract) other;
        return Intrinsics.areEqual(this.forwardNodeId, waitForItineraryRefreshContract.forwardNodeId) && Intrinsics.areEqual(this.loadingScreenContract, waitForItineraryRefreshContract.loadingScreenContract);
    }

    public final String getForwardNodeId() {
        return this.forwardNodeId;
    }

    public final LoadingScreenContract getLoadingScreenContract() {
        return this.loadingScreenContract;
    }

    public int hashCode() {
        return this.loadingScreenContract.hashCode() + (this.forwardNodeId.hashCode() * 31);
    }

    public String toString() {
        return "WaitForItineraryRefreshContract(forwardNodeId=" + this.forwardNodeId + ", loadingScreenContract=" + this.loadingScreenContract + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
