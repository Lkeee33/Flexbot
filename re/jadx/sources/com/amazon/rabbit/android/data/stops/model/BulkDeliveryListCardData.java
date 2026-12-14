package com.amazon.rabbit.android.data.stops.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: StopBulkDeliveryExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/data/stops/model/BulkDeliveryListCardData;", "", "toteCount", "", "loosePackageCount", "percentage", "<init>", "(III)V", "getToteCount", "()I", "getLoosePackageCount", "getPercentage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BulkDeliveryListCardData {
    private final int loosePackageCount;
    private final int percentage;
    private final int toteCount;

    public BulkDeliveryListCardData(int i2, int i3, int i4) {
        this.toteCount = i2;
        this.loosePackageCount = i3;
        this.percentage = i4;
    }

    public static /* synthetic */ BulkDeliveryListCardData copy$default(BulkDeliveryListCardData bulkDeliveryListCardData, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = bulkDeliveryListCardData.toteCount;
        }
        if ((i5 & 2) != 0) {
            i3 = bulkDeliveryListCardData.loosePackageCount;
        }
        if ((i5 & 4) != 0) {
            i4 = bulkDeliveryListCardData.percentage;
        }
        return bulkDeliveryListCardData.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getToteCount() {
        return this.toteCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLoosePackageCount() {
        return this.loosePackageCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    public final BulkDeliveryListCardData copy(int toteCount, int loosePackageCount, int percentage) {
        return new BulkDeliveryListCardData(toteCount, loosePackageCount, percentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BulkDeliveryListCardData)) {
            return false;
        }
        BulkDeliveryListCardData bulkDeliveryListCardData = (BulkDeliveryListCardData) other;
        return this.toteCount == bulkDeliveryListCardData.toteCount && this.loosePackageCount == bulkDeliveryListCardData.loosePackageCount && this.percentage == bulkDeliveryListCardData.percentage;
    }

    public final int getLoosePackageCount() {
        return this.loosePackageCount;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final int getToteCount() {
        return this.toteCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.percentage) + F$$ExternalSyntheticOutline0.m(this.loosePackageCount, Integer.hashCode(this.toteCount) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.percentage, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("BulkDeliveryListCardData(toteCount=", this.toteCount, ", loosePackageCount=", this.loosePackageCount, ", percentage="));
    }
}
