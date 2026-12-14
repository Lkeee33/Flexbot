package com.amazon.rabbit.android.accessinformation.api.model;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccessPointInfos.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/model/UnitAndBuildingAccessPointInfos;", "", "unitAccessPointInfoList", "", "Lcom/amazon/rabbit/android/accessinformation/api/model/AccessPointInfo;", "buildingAccessPointInfoList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getUnitAccessPointInfoList", "()Ljava/util/List;", "getBuildingAccessPointInfoList", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UnitAndBuildingAccessPointInfos {
    private final List<AccessPointInfo> buildingAccessPointInfoList;
    private final List<AccessPointInfo> unitAccessPointInfoList;

    public UnitAndBuildingAccessPointInfos(List<AccessPointInfo> unitAccessPointInfoList, List<AccessPointInfo> buildingAccessPointInfoList) {
        Intrinsics.checkNotNullParameter(unitAccessPointInfoList, "unitAccessPointInfoList");
        Intrinsics.checkNotNullParameter(buildingAccessPointInfoList, "buildingAccessPointInfoList");
        this.unitAccessPointInfoList = unitAccessPointInfoList;
        this.buildingAccessPointInfoList = buildingAccessPointInfoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnitAndBuildingAccessPointInfos copy$default(UnitAndBuildingAccessPointInfos unitAndBuildingAccessPointInfos, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = unitAndBuildingAccessPointInfos.unitAccessPointInfoList;
        }
        if ((i2 & 2) != 0) {
            list2 = unitAndBuildingAccessPointInfos.buildingAccessPointInfoList;
        }
        return unitAndBuildingAccessPointInfos.copy(list, list2);
    }

    public final List<AccessPointInfo> component1() {
        return this.unitAccessPointInfoList;
    }

    public final List<AccessPointInfo> component2() {
        return this.buildingAccessPointInfoList;
    }

    public final UnitAndBuildingAccessPointInfos copy(List<AccessPointInfo> unitAccessPointInfoList, List<AccessPointInfo> buildingAccessPointInfoList) {
        Intrinsics.checkNotNullParameter(unitAccessPointInfoList, "unitAccessPointInfoList");
        Intrinsics.checkNotNullParameter(buildingAccessPointInfoList, "buildingAccessPointInfoList");
        return new UnitAndBuildingAccessPointInfos(unitAccessPointInfoList, buildingAccessPointInfoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitAndBuildingAccessPointInfos)) {
            return false;
        }
        UnitAndBuildingAccessPointInfos unitAndBuildingAccessPointInfos = (UnitAndBuildingAccessPointInfos) other;
        return Intrinsics.areEqual(this.unitAccessPointInfoList, unitAndBuildingAccessPointInfos.unitAccessPointInfoList) && Intrinsics.areEqual(this.buildingAccessPointInfoList, unitAndBuildingAccessPointInfos.buildingAccessPointInfoList);
    }

    public final List<AccessPointInfo> getBuildingAccessPointInfoList() {
        return this.buildingAccessPointInfoList;
    }

    public final List<AccessPointInfo> getUnitAccessPointInfoList() {
        return this.unitAccessPointInfoList;
    }

    public int hashCode() {
        return this.buildingAccessPointInfoList.hashCode() + (this.unitAccessPointInfoList.hashCode() * 31);
    }

    public String toString() {
        return CascadingMenuPopup$$ExternalSyntheticOutline0.m("UnitAndBuildingAccessPointInfos(unitAccessPointInfoList=", ", buildingAccessPointInfoList=", CrashDetailKeys.CLOSED_PARENTHESIS, this.unitAccessPointInfoList, this.buildingAccessPointInfoList);
    }
}
