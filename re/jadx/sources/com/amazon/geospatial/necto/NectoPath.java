package com.amazon.geospatial.necto;

import a.G$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoResponseData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/necto/NectoPath;", "", "type", "", "linkedAccessPoints", "", "geometry", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getLinkedAccessPoints", "()Ljava/util/List;", "getGeometry", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoPath {
    private final String geometry;
    private final List<String> linkedAccessPoints;
    private final String type;

    public NectoPath(String str, List<String> list, String str2) {
        this.type = str;
        this.linkedAccessPoints = list;
        this.geometry = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NectoPath copy$default(NectoPath nectoPath, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nectoPath.type;
        }
        if ((i2 & 2) != 0) {
            list = nectoPath.linkedAccessPoints;
        }
        if ((i2 & 4) != 0) {
            str2 = nectoPath.geometry;
        }
        return nectoPath.copy(str, list, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<String> component2() {
        return this.linkedAccessPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGeometry() {
        return this.geometry;
    }

    public final NectoPath copy(String type, List<String> linkedAccessPoints, String geometry) {
        return new NectoPath(type, linkedAccessPoints, geometry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoPath)) {
            return false;
        }
        NectoPath nectoPath = (NectoPath) other;
        return Intrinsics.areEqual(this.type, nectoPath.type) && Intrinsics.areEqual(this.linkedAccessPoints, nectoPath.linkedAccessPoints) && Intrinsics.areEqual(this.geometry, nectoPath.geometry);
    }

    public final String getGeometry() {
        return this.geometry;
    }

    public final List<String> getLinkedAccessPoints() {
        return this.linkedAccessPoints;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.linkedAccessPoints;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.geometry;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.type;
        List<String> list = this.linkedAccessPoints;
        return G$$ExternalSyntheticOutline0.m(V$$ExternalSyntheticOutline0.m("NectoPath(type=", str, ", linkedAccessPoints=", ", geometry=", list), this.geometry, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
