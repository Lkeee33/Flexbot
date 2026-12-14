package com.amazon.rabbit.android.forwardnode.data.pickup;

import com.amazon.lastmile.itinerary.models.PackageSize;
import com.amazon.lastmile.itinerary.models.PackageType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupItinerarySummary.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\tHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/pickup/MMotPickupPackage;", "", "scannableId", "", "boxType", "Lcom/amazon/lastmile/itinerary/models/PackageType;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/PackageType;", "boxSize", "Lcom/amazon/lastmile/itinerary/models/PackageSize;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/PackageSize;", "<init>", "(Ljava/lang/String;Lcom/amazon/lastmile/itinerary/models/PackageType;Lcom/amazon/lastmile/itinerary/models/PackageSize;)V", "getScannableId", "()Ljava/lang/String;", "getBoxType", "()Lcom/amazon/lastmile/itinerary/models/PackageType;", "getBoxSize", "()Lcom/amazon/lastmile/itinerary/models/PackageSize;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MMotPickupPackage {
    private final PackageSize boxSize;
    private final PackageType boxType;
    private final String scannableId;

    public MMotPickupPackage(String scannableId, PackageType packageType, PackageSize packageSize) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.scannableId = scannableId;
        this.boxType = packageType;
        this.boxSize = packageSize;
    }

    public /* synthetic */ MMotPickupPackage(String str, PackageType packageType, PackageSize packageSize, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : packageType, (i2 & 4) != 0 ? null : packageSize);
    }

    public static /* synthetic */ MMotPickupPackage copy$default(MMotPickupPackage mMotPickupPackage, String str, PackageType packageType, PackageSize packageSize, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mMotPickupPackage.scannableId;
        }
        if ((i2 & 2) != 0) {
            packageType = mMotPickupPackage.boxType;
        }
        if ((i2 & 4) != 0) {
            packageSize = mMotPickupPackage.boxSize;
        }
        return mMotPickupPackage.copy(str, packageType, packageSize);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PackageType getBoxType() {
        return this.boxType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PackageSize getBoxSize() {
        return this.boxSize;
    }

    public final MMotPickupPackage copy(String scannableId, PackageType boxType, PackageSize boxSize) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new MMotPickupPackage(scannableId, boxType, boxSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MMotPickupPackage)) {
            return false;
        }
        MMotPickupPackage mMotPickupPackage = (MMotPickupPackage) other;
        return Intrinsics.areEqual(this.scannableId, mMotPickupPackage.scannableId) && this.boxType == mMotPickupPackage.boxType && this.boxSize == mMotPickupPackage.boxSize;
    }

    public final PackageSize getBoxSize() {
        return this.boxSize;
    }

    public final PackageType getBoxType() {
        return this.boxType;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iHashCode = this.scannableId.hashCode() * 31;
        PackageType packageType = this.boxType;
        int iHashCode2 = (iHashCode + (packageType == null ? 0 : packageType.hashCode())) * 31;
        PackageSize packageSize = this.boxSize;
        return iHashCode2 + (packageSize != null ? packageSize.hashCode() : 0);
    }

    public String toString() {
        return "MMotPickupPackage(scannableId=" + this.scannableId + ", boxType=" + this.boxType + ", boxSize=" + this.boxSize + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
