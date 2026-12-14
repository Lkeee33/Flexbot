package com.amazon.rabbit.android.onroad.presentation.scanpackages.helper;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanFulfillmentPackagesContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÀ\u0003¢\u0006\u0002\b\u000eJ)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/scanpackages/helper/ScanFulfillmentPackagesResult;", "", "extraScannedValue", "", "", "scannedFulfillmentIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getExtraScannedValue$RabbitAndroidOnRoad_release", "()Ljava/util/List;", "getScannedFulfillmentIds$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanFulfillmentPackagesResult {
    private final List<String> extraScannedValue;
    private final List<String> scannedFulfillmentIds;

    public ScanFulfillmentPackagesResult(List<String> extraScannedValue, List<String> scannedFulfillmentIds) {
        Intrinsics.checkNotNullParameter(extraScannedValue, "extraScannedValue");
        Intrinsics.checkNotNullParameter(scannedFulfillmentIds, "scannedFulfillmentIds");
        this.extraScannedValue = extraScannedValue;
        this.scannedFulfillmentIds = scannedFulfillmentIds;
    }

    public /* synthetic */ ScanFulfillmentPackagesResult(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanFulfillmentPackagesResult copy$default(ScanFulfillmentPackagesResult scanFulfillmentPackagesResult, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = scanFulfillmentPackagesResult.extraScannedValue;
        }
        if ((i2 & 2) != 0) {
            list2 = scanFulfillmentPackagesResult.scannedFulfillmentIds;
        }
        return scanFulfillmentPackagesResult.copy(list, list2);
    }

    public final List<String> component1$RabbitAndroidOnRoad_release() {
        return this.extraScannedValue;
    }

    public final List<String> component2$RabbitAndroidOnRoad_release() {
        return this.scannedFulfillmentIds;
    }

    public final ScanFulfillmentPackagesResult copy(List<String> extraScannedValue, List<String> scannedFulfillmentIds) {
        Intrinsics.checkNotNullParameter(extraScannedValue, "extraScannedValue");
        Intrinsics.checkNotNullParameter(scannedFulfillmentIds, "scannedFulfillmentIds");
        return new ScanFulfillmentPackagesResult(extraScannedValue, scannedFulfillmentIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanFulfillmentPackagesResult)) {
            return false;
        }
        ScanFulfillmentPackagesResult scanFulfillmentPackagesResult = (ScanFulfillmentPackagesResult) other;
        return Intrinsics.areEqual(this.extraScannedValue, scanFulfillmentPackagesResult.extraScannedValue) && Intrinsics.areEqual(this.scannedFulfillmentIds, scanFulfillmentPackagesResult.scannedFulfillmentIds);
    }

    public final List<String> getExtraScannedValue$RabbitAndroidOnRoad_release() {
        return this.extraScannedValue;
    }

    public final List<String> getScannedFulfillmentIds$RabbitAndroidOnRoad_release() {
        return this.scannedFulfillmentIds;
    }

    public int hashCode() {
        return this.scannedFulfillmentIds.hashCode() + (this.extraScannedValue.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("ScanFulfillmentPackagesResult(extraScannedValue=", ", scannedFulfillmentIds=", CrashDetailKeys.CLOSED_PARENTHESIS, this.extraScannedValue, this.scannedFulfillmentIds);
    }
}
