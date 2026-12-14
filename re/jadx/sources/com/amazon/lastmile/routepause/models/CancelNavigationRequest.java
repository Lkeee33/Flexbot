package com.amazon.lastmile.routepause.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: CancelNavigationRequest.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/lastmile/routepause/models/CancelNavigationRequest;", "", "reason", "Lcom/amazon/lastmile/routepause/models/NavigationCancellationReason;", "<init>", "(Lcom/amazon/lastmile/routepause/models/NavigationCancellationReason;)V", "getReason", "()Lcom/amazon/lastmile/routepause/models/NavigationCancellationReason;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "route-pause-business-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CancelNavigationRequest {
    public static final int $stable = 0;
    private final NavigationCancellationReason reason;

    public CancelNavigationRequest(NavigationCancellationReason navigationCancellationReason) {
        this.reason = navigationCancellationReason;
    }

    public static /* synthetic */ CancelNavigationRequest copy$default(CancelNavigationRequest cancelNavigationRequest, NavigationCancellationReason navigationCancellationReason, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            navigationCancellationReason = cancelNavigationRequest.reason;
        }
        return cancelNavigationRequest.copy(navigationCancellationReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NavigationCancellationReason getReason() {
        return this.reason;
    }

    public final CancelNavigationRequest copy(NavigationCancellationReason reason) {
        return new CancelNavigationRequest(reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CancelNavigationRequest) && this.reason == ((CancelNavigationRequest) other).reason;
    }

    public final NavigationCancellationReason getReason() {
        return this.reason;
    }

    public int hashCode() {
        NavigationCancellationReason navigationCancellationReason = this.reason;
        if (navigationCancellationReason == null) {
            return 0;
        }
        return navigationCancellationReason.hashCode();
    }

    public String toString() {
        return "CancelNavigationRequest(reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
