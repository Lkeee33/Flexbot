package com.amazon.rabbit.android.data.tcs.model;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FTASCallHistoryRequestParams.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/tcs/model/FTASCallHistoryRequestParams;", "", "pins", "", "relativeStartTimes", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPins", "()Ljava/lang/String;", "setPins", "(Ljava/lang/String;)V", "getRelativeStartTimes", "setRelativeStartTimes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class FTASCallHistoryRequestParams {
    public static final int $stable = 8;
    private String pins;
    private String relativeStartTimes;

    public FTASCallHistoryRequestParams(String pins, String str) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.pins = pins;
        this.relativeStartTimes = str;
    }

    public static /* synthetic */ FTASCallHistoryRequestParams copy$default(FTASCallHistoryRequestParams fTASCallHistoryRequestParams, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = fTASCallHistoryRequestParams.pins;
        }
        if ((i2 & 2) != 0) {
            str2 = fTASCallHistoryRequestParams.relativeStartTimes;
        }
        return fTASCallHistoryRequestParams.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPins() {
        return this.pins;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRelativeStartTimes() {
        return this.relativeStartTimes;
    }

    public final FTASCallHistoryRequestParams copy(String pins, String relativeStartTimes) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        return new FTASCallHistoryRequestParams(pins, relativeStartTimes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FTASCallHistoryRequestParams)) {
            return false;
        }
        FTASCallHistoryRequestParams fTASCallHistoryRequestParams = (FTASCallHistoryRequestParams) other;
        return Intrinsics.areEqual(this.pins, fTASCallHistoryRequestParams.pins) && Intrinsics.areEqual(this.relativeStartTimes, fTASCallHistoryRequestParams.relativeStartTimes);
    }

    public final String getPins() {
        return this.pins;
    }

    public final String getRelativeStartTimes() {
        return this.relativeStartTimes;
    }

    public int hashCode() {
        int iHashCode = this.pins.hashCode() * 31;
        String str = this.relativeStartTimes;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setPins(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pins = str;
    }

    public final void setRelativeStartTimes(String str) {
        this.relativeStartTimes = str;
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("FTASCallHistoryRequestParams(pins=", this.pins, ", relativeStartTimes=", this.relativeStartTimes, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
