package com.amazon.rabbit.pickup.pickupsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryExtensionContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J%\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032$\b\u0002\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR-\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/StagingArea;", "", "stagingLocation", "", "carts", "Ljava/util/HashMap;", "Lcom/amazon/rabbit/pickup/pickupsummary/Cart;", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getStagingLocation", "()Ljava/lang/String;", "getCarts", "()Ljava/util/HashMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StagingArea {
    private final HashMap<String, Cart> carts;
    private final String stagingLocation;

    public StagingArea(String stagingLocation, HashMap<String, Cart> carts) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(carts, "carts");
        this.stagingLocation = stagingLocation;
        this.carts = carts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StagingArea copy$default(StagingArea stagingArea, String str, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = stagingArea.stagingLocation;
        }
        if ((i2 & 2) != 0) {
            map = stagingArea.carts;
        }
        return stagingArea.copy(str, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public final HashMap<String, Cart> component2() {
        return this.carts;
    }

    public final StagingArea copy(String stagingLocation, HashMap<String, Cart> carts) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(carts, "carts");
        return new StagingArea(stagingLocation, carts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StagingArea)) {
            return false;
        }
        StagingArea stagingArea = (StagingArea) other;
        return Intrinsics.areEqual(this.stagingLocation, stagingArea.stagingLocation) && Intrinsics.areEqual(this.carts, stagingArea.carts);
    }

    public final HashMap<String, Cart> getCarts() {
        return this.carts;
    }

    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public int hashCode() {
        return this.carts.hashCode() + (this.stagingLocation.hashCode() * 31);
    }

    public String toString() {
        return "StagingArea(stagingLocation=" + this.stagingLocation + ", carts=" + this.carts + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
