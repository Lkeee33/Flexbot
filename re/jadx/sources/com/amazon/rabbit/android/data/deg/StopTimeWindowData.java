package com.amazon.rabbit.android.data.deg;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: StopTimeWindowData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/data/deg/StopTimeWindowData;", "", "shouldHideTimeWindow", "", EnrichmentsDaoConstants.COL_DUESOONOFFSET, "", "<init>", "(ZI)V", "getShouldHideTimeWindow", "()Z", "getDueSoonOffsetInSec", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class StopTimeWindowData {
    private final int dueSoonOffsetInSec;
    private final boolean shouldHideTimeWindow;

    public StopTimeWindowData(boolean z2, int i2) {
        this.shouldHideTimeWindow = z2;
        this.dueSoonOffsetInSec = i2;
    }

    public static /* synthetic */ StopTimeWindowData copy$default(StopTimeWindowData stopTimeWindowData, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = stopTimeWindowData.shouldHideTimeWindow;
        }
        if ((i3 & 2) != 0) {
            i2 = stopTimeWindowData.dueSoonOffsetInSec;
        }
        return stopTimeWindowData.copy(z2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShouldHideTimeWindow() {
        return this.shouldHideTimeWindow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDueSoonOffsetInSec() {
        return this.dueSoonOffsetInSec;
    }

    public final StopTimeWindowData copy(boolean shouldHideTimeWindow, int dueSoonOffsetInSec) {
        return new StopTimeWindowData(shouldHideTimeWindow, dueSoonOffsetInSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopTimeWindowData)) {
            return false;
        }
        StopTimeWindowData stopTimeWindowData = (StopTimeWindowData) other;
        return this.shouldHideTimeWindow == stopTimeWindowData.shouldHideTimeWindow && this.dueSoonOffsetInSec == stopTimeWindowData.dueSoonOffsetInSec;
    }

    public final int getDueSoonOffsetInSec() {
        return this.dueSoonOffsetInSec;
    }

    public final boolean getShouldHideTimeWindow() {
        return this.shouldHideTimeWindow;
    }

    public int hashCode() {
        return Integer.hashCode(this.dueSoonOffsetInSec) + (Boolean.hashCode(this.shouldHideTimeWindow) * 31);
    }

    public String toString() {
        return "StopTimeWindowData(shouldHideTimeWindow=" + this.shouldHideTimeWindow + ", dueSoonOffsetInSec=" + this.dueSoonOffsetInSec + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
