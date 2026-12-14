package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopSummaryChartData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J'\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/StopSummaryChartData;", "", "borderResId", "", "fillingResId", "value", "<init>", "(III)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StopSummaryChartData {
    public int borderResId;
    public int fillingResId;
    public int value;

    public StopSummaryChartData(int i2, int i3, int i4) {
        this.borderResId = i2;
        this.fillingResId = i3;
        this.value = i4;
    }

    public static /* synthetic */ StopSummaryChartData copy$default(StopSummaryChartData stopSummaryChartData, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = stopSummaryChartData.borderResId;
        }
        if ((i5 & 2) != 0) {
            i3 = stopSummaryChartData.fillingResId;
        }
        if ((i5 & 4) != 0) {
            i4 = stopSummaryChartData.value;
        }
        return stopSummaryChartData.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBorderResId() {
        return this.borderResId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFillingResId() {
        return this.fillingResId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public final StopSummaryChartData copy(int borderResId, int fillingResId, int value) {
        return new StopSummaryChartData(borderResId, fillingResId, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StopSummaryChartData)) {
            return false;
        }
        StopSummaryChartData stopSummaryChartData = (StopSummaryChartData) other;
        return this.borderResId == stopSummaryChartData.borderResId && this.fillingResId == stopSummaryChartData.fillingResId && this.value == stopSummaryChartData.value;
    }

    public int hashCode() {
        return Integer.hashCode(this.value) + F$$ExternalSyntheticOutline0.m(this.fillingResId, Integer.hashCode(this.borderResId) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.value, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("StopSummaryChartData(borderResId=", this.borderResId, ", fillingResId=", this.fillingResId, ", value="));
    }
}
