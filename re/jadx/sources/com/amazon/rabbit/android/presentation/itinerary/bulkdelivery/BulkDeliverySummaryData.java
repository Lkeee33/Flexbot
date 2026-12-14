package com.amazon.rabbit.android.presentation.itinerary.bulkdelivery;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: BulkDeliverySummaryData.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/bulkdelivery/BulkDeliverySummaryData;", "", "stopCount", "", "toteCount", "overflowCount", "percentage", "packageCount", "totalPackageCount", "<init>", "(IIIIII)V", "getStopCount", "()I", "getToteCount", "getOverflowCount", "getPercentage", "getPackageCount", "getTotalPackageCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BulkDeliverySummaryData {
    private final int overflowCount;
    private final int packageCount;
    private final int percentage;
    private final int stopCount;
    private final int totalPackageCount;
    private final int toteCount;

    public BulkDeliverySummaryData(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.stopCount = i2;
        this.toteCount = i3;
        this.overflowCount = i4;
        this.percentage = i5;
        this.packageCount = i6;
        this.totalPackageCount = i7;
    }

    public static /* synthetic */ BulkDeliverySummaryData copy$default(BulkDeliverySummaryData bulkDeliverySummaryData, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = bulkDeliverySummaryData.stopCount;
        }
        if ((i8 & 2) != 0) {
            i3 = bulkDeliverySummaryData.toteCount;
        }
        if ((i8 & 4) != 0) {
            i4 = bulkDeliverySummaryData.overflowCount;
        }
        if ((i8 & 8) != 0) {
            i5 = bulkDeliverySummaryData.percentage;
        }
        if ((i8 & 16) != 0) {
            i6 = bulkDeliverySummaryData.packageCount;
        }
        if ((i8 & 32) != 0) {
            i7 = bulkDeliverySummaryData.totalPackageCount;
        }
        int i9 = i6;
        int i10 = i7;
        return bulkDeliverySummaryData.copy(i2, i3, i4, i5, i9, i10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStopCount() {
        return this.stopCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getToteCount() {
        return this.toteCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOverflowCount() {
        return this.overflowCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPackageCount() {
        return this.packageCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalPackageCount() {
        return this.totalPackageCount;
    }

    public final BulkDeliverySummaryData copy(int stopCount, int toteCount, int overflowCount, int percentage, int packageCount, int totalPackageCount) {
        return new BulkDeliverySummaryData(stopCount, toteCount, overflowCount, percentage, packageCount, totalPackageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BulkDeliverySummaryData)) {
            return false;
        }
        BulkDeliverySummaryData bulkDeliverySummaryData = (BulkDeliverySummaryData) other;
        return this.stopCount == bulkDeliverySummaryData.stopCount && this.toteCount == bulkDeliverySummaryData.toteCount && this.overflowCount == bulkDeliverySummaryData.overflowCount && this.percentage == bulkDeliverySummaryData.percentage && this.packageCount == bulkDeliverySummaryData.packageCount && this.totalPackageCount == bulkDeliverySummaryData.totalPackageCount;
    }

    public final int getOverflowCount() {
        return this.overflowCount;
    }

    public final int getPackageCount() {
        return this.packageCount;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final int getStopCount() {
        return this.stopCount;
    }

    public final int getTotalPackageCount() {
        return this.totalPackageCount;
    }

    public final int getToteCount() {
        return this.toteCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalPackageCount) + F$$ExternalSyntheticOutline0.m(this.packageCount, F$$ExternalSyntheticOutline0.m(this.percentage, F$$ExternalSyntheticOutline0.m(this.overflowCount, F$$ExternalSyntheticOutline0.m(this.toteCount, Integer.hashCode(this.stopCount) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.stopCount;
        int i3 = this.toteCount;
        int i4 = this.overflowCount;
        int i5 = this.percentage;
        int i6 = this.packageCount;
        int i7 = this.totalPackageCount;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("BulkDeliverySummaryData(stopCount=", i2, ", toteCount=", i3, ", overflowCount=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", percentage=", ", packageCount=", sbM);
        return BackEventCompat$$ExternalSyntheticOutline3.m(i6, i7, ", totalPackageCount=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
