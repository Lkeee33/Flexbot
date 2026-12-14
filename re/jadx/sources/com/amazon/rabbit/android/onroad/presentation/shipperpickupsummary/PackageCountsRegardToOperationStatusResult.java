package com.amazon.rabbit.android.onroad.presentation.shipperpickupsummary;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShipperPickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/shipperpickupsummary/PackageCountsRegardToOperationStatusResult;", "", "numOfPackagesScannedForPresent", "", "numOfPackagesScannedForFuture", "numOfPackagesUnpickupable", "<init>", "(III)V", "getNumOfPackagesScannedForPresent", "()I", "getNumOfPackagesScannedForFuture", "getNumOfPackagesUnpickupable", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageCountsRegardToOperationStatusResult {
    private final int numOfPackagesScannedForFuture;
    private final int numOfPackagesScannedForPresent;
    private final int numOfPackagesUnpickupable;

    public PackageCountsRegardToOperationStatusResult(int i2, int i3, int i4) {
        this.numOfPackagesScannedForPresent = i2;
        this.numOfPackagesScannedForFuture = i3;
        this.numOfPackagesUnpickupable = i4;
    }

    public static /* synthetic */ PackageCountsRegardToOperationStatusResult copy$default(PackageCountsRegardToOperationStatusResult packageCountsRegardToOperationStatusResult, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = packageCountsRegardToOperationStatusResult.numOfPackagesScannedForPresent;
        }
        if ((i5 & 2) != 0) {
            i3 = packageCountsRegardToOperationStatusResult.numOfPackagesScannedForFuture;
        }
        if ((i5 & 4) != 0) {
            i4 = packageCountsRegardToOperationStatusResult.numOfPackagesUnpickupable;
        }
        return packageCountsRegardToOperationStatusResult.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumOfPackagesScannedForPresent() {
        return this.numOfPackagesScannedForPresent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumOfPackagesScannedForFuture() {
        return this.numOfPackagesScannedForFuture;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumOfPackagesUnpickupable() {
        return this.numOfPackagesUnpickupable;
    }

    public final PackageCountsRegardToOperationStatusResult copy(int numOfPackagesScannedForPresent, int numOfPackagesScannedForFuture, int numOfPackagesUnpickupable) {
        return new PackageCountsRegardToOperationStatusResult(numOfPackagesScannedForPresent, numOfPackagesScannedForFuture, numOfPackagesUnpickupable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageCountsRegardToOperationStatusResult)) {
            return false;
        }
        PackageCountsRegardToOperationStatusResult packageCountsRegardToOperationStatusResult = (PackageCountsRegardToOperationStatusResult) other;
        return this.numOfPackagesScannedForPresent == packageCountsRegardToOperationStatusResult.numOfPackagesScannedForPresent && this.numOfPackagesScannedForFuture == packageCountsRegardToOperationStatusResult.numOfPackagesScannedForFuture && this.numOfPackagesUnpickupable == packageCountsRegardToOperationStatusResult.numOfPackagesUnpickupable;
    }

    public final int getNumOfPackagesScannedForFuture() {
        return this.numOfPackagesScannedForFuture;
    }

    public final int getNumOfPackagesScannedForPresent() {
        return this.numOfPackagesScannedForPresent;
    }

    public final int getNumOfPackagesUnpickupable() {
        return this.numOfPackagesUnpickupable;
    }

    public int hashCode() {
        return Integer.hashCode(this.numOfPackagesUnpickupable) + F$$ExternalSyntheticOutline0.m(this.numOfPackagesScannedForFuture, Integer.hashCode(this.numOfPackagesScannedForPresent) * 31, 31);
    }

    public String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.numOfPackagesUnpickupable, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("PackageCountsRegardToOperationStatusResult(numOfPackagesScannedForPresent=", this.numOfPackagesScannedForPresent, ", numOfPackagesScannedForFuture=", this.numOfPackagesScannedForFuture, ", numOfPackagesUnpickupable="));
    }
}
