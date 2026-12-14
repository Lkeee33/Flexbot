package com.amazon.rabbit.android.data.packagescan;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageScanningDataHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/data/packagescan/PackageScanCommonMetricsAttributes;", "", "businessType", "", "pickupInstruction", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBusinessType", "()Ljava/lang/String;", "getPickupInstruction", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageScanCommonMetricsAttributes {
    public static final int $stable = 0;
    private final String businessType;
    private final String pickupInstruction;

    public PackageScanCommonMetricsAttributes(String businessType, String pickupInstruction) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(pickupInstruction, "pickupInstruction");
        this.businessType = businessType;
        this.pickupInstruction = pickupInstruction;
    }

    public static /* synthetic */ PackageScanCommonMetricsAttributes copy$default(PackageScanCommonMetricsAttributes packageScanCommonMetricsAttributes, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = packageScanCommonMetricsAttributes.businessType;
        }
        if ((i2 & 2) != 0) {
            str2 = packageScanCommonMetricsAttributes.pickupInstruction;
        }
        return packageScanCommonMetricsAttributes.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBusinessType() {
        return this.businessType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPickupInstruction() {
        return this.pickupInstruction;
    }

    public final PackageScanCommonMetricsAttributes copy(String businessType, String pickupInstruction) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(pickupInstruction, "pickupInstruction");
        return new PackageScanCommonMetricsAttributes(businessType, pickupInstruction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageScanCommonMetricsAttributes)) {
            return false;
        }
        PackageScanCommonMetricsAttributes packageScanCommonMetricsAttributes = (PackageScanCommonMetricsAttributes) other;
        return Intrinsics.areEqual(this.businessType, packageScanCommonMetricsAttributes.businessType) && Intrinsics.areEqual(this.pickupInstruction, packageScanCommonMetricsAttributes.pickupInstruction);
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getPickupInstruction() {
        return this.pickupInstruction;
    }

    public int hashCode() {
        return this.pickupInstruction.hashCode() + (this.businessType.hashCode() * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("PackageScanCommonMetricsAttributes(businessType=", this.businessType, ", pickupInstruction=", this.pickupInstruction, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
