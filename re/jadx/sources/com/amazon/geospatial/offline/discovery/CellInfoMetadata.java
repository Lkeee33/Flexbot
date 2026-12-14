package com.amazon.geospatial.offline.discovery;

import a.B$$ExternalSyntheticOutline0;
import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/CellInfoMetadata;", "", "zLevel", "", "cellIds", "", "action", "", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "getZLevel", "()I", "getCellIds", "()Ljava/util/List;", "getAction", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CellInfoMetadata {
    private final String action;
    private final List<List<Integer>> cellIds;
    private final int zLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public CellInfoMetadata(int i2, List<? extends List<Integer>> cellIds, String action) {
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(action, "action");
        this.zLevel = i2;
        this.cellIds = cellIds;
        this.action = action;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CellInfoMetadata copy$default(CellInfoMetadata cellInfoMetadata, int i2, List list, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = cellInfoMetadata.zLevel;
        }
        if ((i3 & 2) != 0) {
            list = cellInfoMetadata.cellIds;
        }
        if ((i3 & 4) != 0) {
            str = cellInfoMetadata.action;
        }
        return cellInfoMetadata.copy(i2, list, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getZLevel() {
        return this.zLevel;
    }

    public final List<List<Integer>> component2() {
        return this.cellIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    public final CellInfoMetadata copy(int zLevel, List<? extends List<Integer>> cellIds, String action) {
        Intrinsics.checkNotNullParameter(cellIds, "cellIds");
        Intrinsics.checkNotNullParameter(action, "action");
        return new CellInfoMetadata(zLevel, cellIds, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellInfoMetadata)) {
            return false;
        }
        CellInfoMetadata cellInfoMetadata = (CellInfoMetadata) other;
        return this.zLevel == cellInfoMetadata.zLevel && Intrinsics.areEqual(this.cellIds, cellInfoMetadata.cellIds) && Intrinsics.areEqual(this.action, cellInfoMetadata.action);
    }

    public final String getAction() {
        return this.action;
    }

    public final List<List<Integer>> getCellIds() {
        return this.cellIds;
    }

    public final int getZLevel() {
        return this.zLevel;
    }

    public int hashCode() {
        return this.action.hashCode() + B$$ExternalSyntheticOutline0.m(Integer.hashCode(this.zLevel) * 31, 31, this.cellIds);
    }

    public String toString() {
        int i2 = this.zLevel;
        List<List<Integer>> list = this.cellIds;
        String str = this.action;
        StringBuilder sb = new StringBuilder("CellInfoMetadata(zLevel=");
        sb.append(i2);
        sb.append(", cellIds=");
        sb.append(list);
        sb.append(", action=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
