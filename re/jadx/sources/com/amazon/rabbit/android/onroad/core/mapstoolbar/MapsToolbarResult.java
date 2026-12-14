package com.amazon.rabbit.android.onroad.core.mapstoolbar;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsToolbarContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarResult;", "", "action", "Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarAction;", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarAction;)V", "getAction$RabbitAndroidOnRoadCore_release", "()Lcom/amazon/rabbit/android/onroad/core/mapstoolbar/MapsToolbarAction;", "component1", "component1$RabbitAndroidOnRoadCore_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapsToolbarResult {
    private final MapsToolbarAction action;

    public MapsToolbarResult(MapsToolbarAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.action = action;
    }

    public static /* synthetic */ MapsToolbarResult copy$default(MapsToolbarResult mapsToolbarResult, MapsToolbarAction mapsToolbarAction, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mapsToolbarAction = mapsToolbarResult.action;
        }
        return mapsToolbarResult.copy(mapsToolbarAction);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoadCore_release, reason: from getter */
    public final MapsToolbarAction getAction() {
        return this.action;
    }

    public final MapsToolbarResult copy(MapsToolbarAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return new MapsToolbarResult(action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MapsToolbarResult) && this.action == ((MapsToolbarResult) other).action;
    }

    public final MapsToolbarAction getAction$RabbitAndroidOnRoadCore_release() {
        return this.action;
    }

    public int hashCode() {
        return this.action.hashCode();
    }

    public String toString() {
        return "MapsToolbarResult(action=" + this.action + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
