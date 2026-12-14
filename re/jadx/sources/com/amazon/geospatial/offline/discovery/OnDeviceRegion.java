package com.amazon.geospatial.offline.discovery;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/OnDeviceRegion;", "", "regionId", "", "zLevel", "", "cellIds", "", "buildVersion", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getRegionId", "()Ljava/lang/String;", "getZLevel", "()I", "getCellIds", "()Ljava/util/List;", "getBuildVersion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OnDeviceRegion {
    private final String buildVersion;
    private final List<List<Integer>> cellIds;
    private final String regionId;
    private final int zLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public OnDeviceRegion(String regionId, int i2, List<? extends List<Integer>> cellIds, String buildVersion) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        this.regionId = regionId;
        this.zLevel = i2;
        this.cellIds = cellIds;
        this.buildVersion = buildVersion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnDeviceRegion copy$default(OnDeviceRegion onDeviceRegion, String str, int i2, List list, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = onDeviceRegion.regionId;
        }
        if ((i3 & 2) != 0) {
            i2 = onDeviceRegion.zLevel;
        }
        if ((i3 & 4) != 0) {
            list = onDeviceRegion.cellIds;
        }
        if ((i3 & 8) != 0) {
            str2 = onDeviceRegion.buildVersion;
        }
        return onDeviceRegion.copy(str, i2, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getZLevel() {
        return this.zLevel;
    }

    public final List<List<Integer>> component3() {
        return this.cellIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final OnDeviceRegion copy(String regionId, int zLevel, List<? extends List<Integer>> cellIds, String buildVersion) {
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(buildVersion, "buildVersion");
        return new OnDeviceRegion(regionId, zLevel, cellIds, buildVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDeviceRegion)) {
            return false;
        }
        OnDeviceRegion onDeviceRegion = (OnDeviceRegion) other;
        return Intrinsics.areEqual(this.regionId, onDeviceRegion.regionId) && this.zLevel == onDeviceRegion.zLevel && Intrinsics.areEqual(this.cellIds, onDeviceRegion.cellIds) && Intrinsics.areEqual(this.buildVersion, onDeviceRegion.buildVersion);
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final List<List<Integer>> getCellIds() {
        return this.cellIds;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final int getZLevel() {
        return this.zLevel;
    }

    public int hashCode() {
        return this.buildVersion.hashCode() + B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.zLevel, this.regionId.hashCode() * 31, 31), 31, this.cellIds);
    }

    public String toString() {
        String str = this.regionId;
        int i2 = this.zLevel;
        return FloatFloatMap$$ExternalSyntheticOutline0.m(", buildVersion=", this.buildVersion, CrashDetailKeys.CLOSED_PARENTHESIS, AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "OnDeviceRegion(regionId=", str, ", zLevel=", ", cellIds="), this.cellIds);
    }
}
