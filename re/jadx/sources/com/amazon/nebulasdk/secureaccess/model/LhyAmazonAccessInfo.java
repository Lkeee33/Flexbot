package com.amazon.nebulasdk.secureaccess.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.PlaceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LhyAmazonAccessInfo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/amazon/nebulasdk/secureaccess/model/LhyAmazonAccessInfo;", "", "isRemoteUnlockAvailable", "", "placeInfo", "Lcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;", "<init>", "(ZLcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;)V", "()Z", "getPlaceInfo", "()Lcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LhyAmazonAccessInfo {
    private final boolean isRemoteUnlockAvailable;
    private final PlaceInfo placeInfo;

    public LhyAmazonAccessInfo(boolean z2, PlaceInfo placeInfo) {
        this.isRemoteUnlockAvailable = z2;
        this.placeInfo = placeInfo;
    }

    public static /* synthetic */ LhyAmazonAccessInfo copy$default(LhyAmazonAccessInfo lhyAmazonAccessInfo, boolean z2, PlaceInfo placeInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = lhyAmazonAccessInfo.isRemoteUnlockAvailable;
        }
        if ((i2 & 2) != 0) {
            placeInfo = lhyAmazonAccessInfo.placeInfo;
        }
        return lhyAmazonAccessInfo.copy(z2, placeInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRemoteUnlockAvailable() {
        return this.isRemoteUnlockAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlaceInfo getPlaceInfo() {
        return this.placeInfo;
    }

    public final LhyAmazonAccessInfo copy(boolean isRemoteUnlockAvailable, PlaceInfo placeInfo) {
        return new LhyAmazonAccessInfo(isRemoteUnlockAvailable, placeInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LhyAmazonAccessInfo)) {
            return false;
        }
        LhyAmazonAccessInfo lhyAmazonAccessInfo = (LhyAmazonAccessInfo) other;
        return this.isRemoteUnlockAvailable == lhyAmazonAccessInfo.isRemoteUnlockAvailable && Intrinsics.areEqual(this.placeInfo, lhyAmazonAccessInfo.placeInfo);
    }

    public final PlaceInfo getPlaceInfo() {
        return this.placeInfo;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isRemoteUnlockAvailable) * 31;
        PlaceInfo placeInfo = this.placeInfo;
        return iHashCode + (placeInfo == null ? 0 : placeInfo.hashCode());
    }

    public final boolean isRemoteUnlockAvailable() {
        return this.isRemoteUnlockAvailable;
    }

    public String toString() {
        return "LhyAmazonAccessInfo(isRemoteUnlockAvailable=" + this.isRemoteUnlockAvailable + ", placeInfo=" + this.placeInfo + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
