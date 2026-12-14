package com.amazon.rabbit.android.stopdetail.uitree;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopHierarchyComponentManagerImpl.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/ComponentTreeData;", "", "substopId", "", HandleDeliveryExceptionTask.KEY_BUILDING_ID, "floorId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubstopId", "()Ljava/lang/String;", "getBuildingId", "getFloorId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class ComponentTreeData {
    private final String buildingId;
    private final String floorId;
    private final String substopId;

    public ComponentTreeData(String str, String str2, String str3) {
        this.substopId = str;
        this.buildingId = str2;
        this.floorId = str3;
    }

    public static /* synthetic */ ComponentTreeData copy$default(ComponentTreeData componentTreeData, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = componentTreeData.substopId;
        }
        if ((i2 & 2) != 0) {
            str2 = componentTreeData.buildingId;
        }
        if ((i2 & 4) != 0) {
            str3 = componentTreeData.floorId;
        }
        return componentTreeData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopId() {
        return this.substopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildingId() {
        return this.buildingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFloorId() {
        return this.floorId;
    }

    public final ComponentTreeData copy(String substopId, String buildingId, String floorId) {
        return new ComponentTreeData(substopId, buildingId, floorId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentTreeData)) {
            return false;
        }
        ComponentTreeData componentTreeData = (ComponentTreeData) other;
        return Intrinsics.areEqual(this.substopId, componentTreeData.substopId) && Intrinsics.areEqual(this.buildingId, componentTreeData.buildingId) && Intrinsics.areEqual(this.floorId, componentTreeData.floorId);
    }

    public final String getBuildingId() {
        return this.buildingId;
    }

    public final String getFloorId() {
        return this.floorId;
    }

    public final String getSubstopId() {
        return this.substopId;
    }

    public int hashCode() {
        String str = this.substopId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buildingId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.floorId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.substopId;
        String str2 = this.buildingId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("ComponentTreeData(substopId=", str, ", buildingId=", str2, ", floorId="), this.floorId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
