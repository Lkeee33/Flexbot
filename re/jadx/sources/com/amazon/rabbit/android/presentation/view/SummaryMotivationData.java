package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SummaryMotivationData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/SummaryMotivationData;", "", "totalStopCount", "", "remainingStopCount", "stopCompletionCountThreshold", "<init>", "(III)V", "getTotalStopCount", "()I", "setTotalStopCount", "(I)V", "getRemainingStopCount", "setRemainingStopCount", "getStopCompletionCountThreshold", "setStopCompletionCountThreshold", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SummaryMotivationData {
    private int remainingStopCount;
    private int stopCompletionCountThreshold;
    private int totalStopCount;

    public SummaryMotivationData() {
        this(0, 0, 0, 7, null);
    }

    public SummaryMotivationData(int i2) {
        this(i2, 0, 0, 6, null);
    }

    public SummaryMotivationData(int i2, int i3) {
        this(i2, i3, 0, 4, null);
    }

    public SummaryMotivationData(int i2, int i3, int i4) {
        this.totalStopCount = i2;
        this.remainingStopCount = i3;
        this.stopCompletionCountThreshold = i4;
    }

    public /* synthetic */ SummaryMotivationData(int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 2 : i4);
    }

    public static /* synthetic */ SummaryMotivationData copy$default(SummaryMotivationData summaryMotivationData, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = summaryMotivationData.totalStopCount;
        }
        if ((i5 & 2) != 0) {
            i3 = summaryMotivationData.remainingStopCount;
        }
        if ((i5 & 4) != 0) {
            i4 = summaryMotivationData.stopCompletionCountThreshold;
        }
        return summaryMotivationData.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalStopCount() {
        return this.totalStopCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemainingStopCount() {
        return this.remainingStopCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStopCompletionCountThreshold() {
        return this.stopCompletionCountThreshold;
    }

    public final SummaryMotivationData copy(int totalStopCount, int remainingStopCount, int stopCompletionCountThreshold) {
        return new SummaryMotivationData(totalStopCount, remainingStopCount, stopCompletionCountThreshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SummaryMotivationData)) {
            return false;
        }
        SummaryMotivationData summaryMotivationData = (SummaryMotivationData) other;
        return this.totalStopCount == summaryMotivationData.totalStopCount && this.remainingStopCount == summaryMotivationData.remainingStopCount && this.stopCompletionCountThreshold == summaryMotivationData.stopCompletionCountThreshold;
    }

    public final int getRemainingStopCount() {
        return this.remainingStopCount;
    }

    public final int getStopCompletionCountThreshold() {
        return this.stopCompletionCountThreshold;
    }

    public final int getTotalStopCount() {
        return this.totalStopCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.stopCompletionCountThreshold) + F$$ExternalSyntheticOutline0.m(this.remainingStopCount, Integer.hashCode(this.totalStopCount) * 31, 31);
    }

    public final void setRemainingStopCount(int i2) {
        this.remainingStopCount = i2;
    }

    public final void setStopCompletionCountThreshold(int i2) {
        this.stopCompletionCountThreshold = i2;
    }

    public final void setTotalStopCount(int i2) {
        this.totalStopCount = i2;
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.stopCompletionCountThreshold, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("SummaryMotivationData(totalStopCount=", this.totalStopCount, ", remainingStopCount=", this.remainingStopCount, ", stopCompletionCountThreshold="));
    }
}
