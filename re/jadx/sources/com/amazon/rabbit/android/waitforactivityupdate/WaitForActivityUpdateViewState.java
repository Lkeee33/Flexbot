package com.amazon.rabbit.android.waitforactivityupdate;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WaitForActivityUpdateInteractor.kt */
/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateViewState;", "", "encounteredNetworkError", "", "errorCode", "", "<init>", "(ZLjava/lang/Integer;)V", "getEncounteredNetworkError", "()Z", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/amazon/rabbit/android/waitforactivityupdate/WaitForActivityUpdateViewState;", "equals", "other", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WaitForActivityUpdateViewState {
    public static final int $stable = 0;
    private final boolean encounteredNetworkError;
    private final Integer errorCode;

    public WaitForActivityUpdateViewState(boolean z2, Integer num) {
        this.encounteredNetworkError = z2;
        this.errorCode = num;
    }

    public static /* synthetic */ WaitForActivityUpdateViewState copy$default(WaitForActivityUpdateViewState waitForActivityUpdateViewState, boolean z2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = waitForActivityUpdateViewState.encounteredNetworkError;
        }
        if ((i2 & 2) != 0) {
            num = waitForActivityUpdateViewState.errorCode;
        }
        return waitForActivityUpdateViewState.copy(z2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEncounteredNetworkError() {
        return this.encounteredNetworkError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final WaitForActivityUpdateViewState copy(boolean encounteredNetworkError, Integer errorCode) {
        return new WaitForActivityUpdateViewState(encounteredNetworkError, errorCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitForActivityUpdateViewState)) {
            return false;
        }
        WaitForActivityUpdateViewState waitForActivityUpdateViewState = (WaitForActivityUpdateViewState) other;
        return this.encounteredNetworkError == waitForActivityUpdateViewState.encounteredNetworkError && Intrinsics.areEqual(this.errorCode, waitForActivityUpdateViewState.errorCode);
    }

    public final boolean getEncounteredNetworkError() {
        return this.encounteredNetworkError;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.encounteredNetworkError) * 31;
        Integer num = this.errorCode;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "WaitForActivityUpdateViewState(encounteredNetworkError=" + this.encounteredNetworkError + ", errorCode=" + this.errorCode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
