package com.amazon.nebulasdk.secureaccess.model;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LhySecureAccessAddressInfo.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/nebulasdk/secureaccess/model/LhySecureAccessAddressInfo;", "", "unitAttributes", "", "Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "buildingAttributes", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getUnitAttributes", "()Ljava/util/List;", "getBuildingAttributes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LhySecureAccessAddressInfo {
    private final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> buildingAttributes;
    private final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> unitAttributes;

    public LhySecureAccessAddressInfo(List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> unitAttributes, List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> buildingAttributes) {
        Intrinsics.checkNotNullParameter(unitAttributes, "unitAttributes");
        Intrinsics.checkNotNullParameter(buildingAttributes, "buildingAttributes");
        this.unitAttributes = unitAttributes;
        this.buildingAttributes = buildingAttributes;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LhySecureAccessAddressInfo copy$default(LhySecureAccessAddressInfo lhySecureAccessAddressInfo, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = lhySecureAccessAddressInfo.unitAttributes;
        }
        if ((i2 & 2) != 0) {
            list2 = lhySecureAccessAddressInfo.buildingAttributes;
        }
        return lhySecureAccessAddressInfo.copy(list, list2);
    }

    public final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> component1() {
        return this.unitAttributes;
    }

    public final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> component2() {
        return this.buildingAttributes;
    }

    public final LhySecureAccessAddressInfo copy(List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> unitAttributes, List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> buildingAttributes) {
        Intrinsics.checkNotNullParameter(unitAttributes, "unitAttributes");
        Intrinsics.checkNotNullParameter(buildingAttributes, "buildingAttributes");
        return new LhySecureAccessAddressInfo(unitAttributes, buildingAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LhySecureAccessAddressInfo)) {
            return false;
        }
        LhySecureAccessAddressInfo lhySecureAccessAddressInfo = (LhySecureAccessAddressInfo) other;
        return Intrinsics.areEqual(this.unitAttributes, lhySecureAccessAddressInfo.unitAttributes) && Intrinsics.areEqual(this.buildingAttributes, lhySecureAccessAddressInfo.buildingAttributes);
    }

    public final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> getBuildingAttributes() {
        return this.buildingAttributes;
    }

    public final List<com.amazon.rabbit.lasthundredyards.models.AccessPointAttributes> getUnitAttributes() {
        return this.unitAttributes;
    }

    public int hashCode() {
        return this.buildingAttributes.hashCode() + (this.unitAttributes.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("LhySecureAccessAddressInfo(unitAttributes=", ", buildingAttributes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unitAttributes, this.buildingAttributes);
    }
}
