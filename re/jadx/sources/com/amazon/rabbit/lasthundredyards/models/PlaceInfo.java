package com.amazon.rabbit.lasthundredyards.models;

import a.B$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JU\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/PlaceInfo;", "", "id", "", "type", "Lcom/amazon/rabbit/lasthundredyards/models/PlaceType;", "subType", "Lcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;", "accessBuildingPlaceId", "unitAttributes", "", "Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "buildingAttributes", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/lasthundredyards/models/PlaceType;Lcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/amazon/rabbit/lasthundredyards/models/PlaceType;", "getSubType", "()Lcom/amazon/rabbit/lasthundredyards/models/PlaceSubType;", "getAccessBuildingPlaceId", "getUnitAttributes", "()Ljava/util/List;", "getBuildingAttributes", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaceInfo {
    private final String accessBuildingPlaceId;
    private final List<AccessPointAttributes> buildingAttributes;
    private final String id;
    private final PlaceSubType subType;
    private final PlaceType type;
    private final List<AccessPointAttributes> unitAttributes;

    public PlaceInfo(String str, PlaceType type, PlaceSubType subType, String str2, List<AccessPointAttributes> unitAttributes, List<AccessPointAttributes> buildingAttributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(unitAttributes, "unitAttributes");
        Intrinsics.checkNotNullParameter(buildingAttributes, "buildingAttributes");
        this.id = str;
        this.type = type;
        this.subType = subType;
        this.accessBuildingPlaceId = str2;
        this.unitAttributes = unitAttributes;
        this.buildingAttributes = buildingAttributes;
    }

    public /* synthetic */ PlaceInfo(String str, PlaceType placeType, PlaceSubType placeSubType, String str2, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? PlaceType.UNKNOWN : placeType, (i2 & 4) != 0 ? PlaceSubType.UNKNOWN : placeSubType, str2, list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaceInfo copy$default(PlaceInfo placeInfo, String str, PlaceType placeType, PlaceSubType placeSubType, String str2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placeInfo.id;
        }
        if ((i2 & 2) != 0) {
            placeType = placeInfo.type;
        }
        if ((i2 & 4) != 0) {
            placeSubType = placeInfo.subType;
        }
        if ((i2 & 8) != 0) {
            str2 = placeInfo.accessBuildingPlaceId;
        }
        if ((i2 & 16) != 0) {
            list = placeInfo.unitAttributes;
        }
        if ((i2 & 32) != 0) {
            list2 = placeInfo.buildingAttributes;
        }
        List list3 = list;
        List list4 = list2;
        return placeInfo.copy(str, placeType, placeSubType, str2, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlaceType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlaceSubType getSubType() {
        return this.subType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessBuildingPlaceId() {
        return this.accessBuildingPlaceId;
    }

    public final List<AccessPointAttributes> component5() {
        return this.unitAttributes;
    }

    public final List<AccessPointAttributes> component6() {
        return this.buildingAttributes;
    }

    public final PlaceInfo copy(String id, PlaceType type, PlaceSubType subType, String accessBuildingPlaceId, List<AccessPointAttributes> unitAttributes, List<AccessPointAttributes> buildingAttributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(unitAttributes, "unitAttributes");
        Intrinsics.checkNotNullParameter(buildingAttributes, "buildingAttributes");
        return new PlaceInfo(id, type, subType, accessBuildingPlaceId, unitAttributes, buildingAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaceInfo)) {
            return false;
        }
        PlaceInfo placeInfo = (PlaceInfo) other;
        return Intrinsics.areEqual(this.id, placeInfo.id) && this.type == placeInfo.type && this.subType == placeInfo.subType && Intrinsics.areEqual(this.accessBuildingPlaceId, placeInfo.accessBuildingPlaceId) && Intrinsics.areEqual(this.unitAttributes, placeInfo.unitAttributes) && Intrinsics.areEqual(this.buildingAttributes, placeInfo.buildingAttributes);
    }

    public final String getAccessBuildingPlaceId() {
        return this.accessBuildingPlaceId;
    }

    public final List<AccessPointAttributes> getBuildingAttributes() {
        return this.buildingAttributes;
    }

    public final String getId() {
        return this.id;
    }

    public final PlaceSubType getSubType() {
        return this.subType;
    }

    public final PlaceType getType() {
        return this.type;
    }

    public final List<AccessPointAttributes> getUnitAttributes() {
        return this.unitAttributes;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (this.subType.hashCode() + ((this.type.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31;
        String str2 = this.accessBuildingPlaceId;
        return this.buildingAttributes.hashCode() + B$$ExternalSyntheticOutline0.m((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.unitAttributes);
    }

    public String toString() {
        String str = this.id;
        PlaceType placeType = this.type;
        PlaceSubType placeSubType = this.subType;
        String str2 = this.accessBuildingPlaceId;
        List<AccessPointAttributes> list = this.unitAttributes;
        List<AccessPointAttributes> list2 = this.buildingAttributes;
        StringBuilder sb = new StringBuilder("PlaceInfo(id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(placeType);
        sb.append(", subType=");
        sb.append(placeSubType);
        sb.append(", accessBuildingPlaceId=");
        sb.append(str2);
        sb.append(", unitAttributes=");
        return ArraySet$$ExternalSyntheticOutline0.m(sb, list, ", buildingAttributes=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
