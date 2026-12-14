package com.amazon.geospatial.necto;

import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NectoRequestData.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010JZ\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0013\u0010\u0010R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/amazon/geospatial/necto/NectoRequestData;", "", MagicStopsDaoConstants.TABLE_STOP_ADDRESSES, "", "Lcom/amazon/geospatial/necto/NectoRequestAddress;", "returnGeofence", "", "returnBuildingHighlight", "returnAccessPointsAndPaths", "returnParcel", "returnNavHints", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAddresses", "()Ljava/util/List;", "getReturnGeofence", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReturnBuildingHighlight", "getReturnAccessPointsAndPaths", "getReturnParcel", "getReturnNavHints", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/amazon/geospatial/necto/NectoRequestData;", "equals", "other", "hashCode", "", "toString", "", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NectoRequestData {
    private final List<NectoRequestAddress> addresses;
    private final Boolean returnAccessPointsAndPaths;
    private final Boolean returnBuildingHighlight;
    private final Boolean returnGeofence;
    private final Boolean returnNavHints;
    private final Boolean returnParcel;

    public NectoRequestData(List<NectoRequestAddress> addresses, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        this.addresses = addresses;
        this.returnGeofence = bool;
        this.returnBuildingHighlight = bool2;
        this.returnAccessPointsAndPaths = bool3;
        this.returnParcel = bool4;
        this.returnNavHints = bool5;
    }

    public /* synthetic */ NectoRequestData(List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, bool, bool2, bool3, bool4, (i2 & 32) != 0 ? null : bool5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NectoRequestData copy$default(NectoRequestData nectoRequestData, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = nectoRequestData.addresses;
        }
        if ((i2 & 2) != 0) {
            bool = nectoRequestData.returnGeofence;
        }
        if ((i2 & 4) != 0) {
            bool2 = nectoRequestData.returnBuildingHighlight;
        }
        if ((i2 & 8) != 0) {
            bool3 = nectoRequestData.returnAccessPointsAndPaths;
        }
        if ((i2 & 16) != 0) {
            bool4 = nectoRequestData.returnParcel;
        }
        if ((i2 & 32) != 0) {
            bool5 = nectoRequestData.returnNavHints;
        }
        Boolean bool6 = bool4;
        Boolean bool7 = bool5;
        return nectoRequestData.copy(list, bool, bool2, bool3, bool6, bool7);
    }

    public final List<NectoRequestAddress> component1() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getReturnGeofence() {
        return this.returnGeofence;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getReturnBuildingHighlight() {
        return this.returnBuildingHighlight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getReturnAccessPointsAndPaths() {
        return this.returnAccessPointsAndPaths;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getReturnParcel() {
        return this.returnParcel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getReturnNavHints() {
        return this.returnNavHints;
    }

    public final NectoRequestData copy(List<NectoRequestAddress> addresses, Boolean returnGeofence, Boolean returnBuildingHighlight, Boolean returnAccessPointsAndPaths, Boolean returnParcel, Boolean returnNavHints) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new NectoRequestData(addresses, returnGeofence, returnBuildingHighlight, returnAccessPointsAndPaths, returnParcel, returnNavHints);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NectoRequestData)) {
            return false;
        }
        NectoRequestData nectoRequestData = (NectoRequestData) other;
        return Intrinsics.areEqual(this.addresses, nectoRequestData.addresses) && Intrinsics.areEqual(this.returnGeofence, nectoRequestData.returnGeofence) && Intrinsics.areEqual(this.returnBuildingHighlight, nectoRequestData.returnBuildingHighlight) && Intrinsics.areEqual(this.returnAccessPointsAndPaths, nectoRequestData.returnAccessPointsAndPaths) && Intrinsics.areEqual(this.returnParcel, nectoRequestData.returnParcel) && Intrinsics.areEqual(this.returnNavHints, nectoRequestData.returnNavHints);
    }

    public final List<NectoRequestAddress> getAddresses() {
        return this.addresses;
    }

    public final Boolean getReturnAccessPointsAndPaths() {
        return this.returnAccessPointsAndPaths;
    }

    public final Boolean getReturnBuildingHighlight() {
        return this.returnBuildingHighlight;
    }

    public final Boolean getReturnGeofence() {
        return this.returnGeofence;
    }

    public final Boolean getReturnNavHints() {
        return this.returnNavHints;
    }

    public final Boolean getReturnParcel() {
        return this.returnParcel;
    }

    public int hashCode() {
        int iHashCode = this.addresses.hashCode() * 31;
        Boolean bool = this.returnGeofence;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.returnBuildingHighlight;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.returnAccessPointsAndPaths;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.returnParcel;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.returnNavHints;
        return iHashCode5 + (bool5 != null ? bool5.hashCode() : 0);
    }

    public String toString() {
        List<NectoRequestAddress> list = this.addresses;
        Boolean bool = this.returnGeofence;
        Boolean bool2 = this.returnBuildingHighlight;
        Boolean bool3 = this.returnAccessPointsAndPaths;
        Boolean bool4 = this.returnParcel;
        Boolean bool5 = this.returnNavHints;
        StringBuilder sb = new StringBuilder("NectoRequestData(addresses=");
        sb.append(list);
        sb.append(", returnGeofence=");
        sb.append(bool);
        sb.append(", returnBuildingHighlight=");
        BackEventCompat$$ExternalSyntheticOutline3.m(sb, bool2, ", returnAccessPointsAndPaths=", bool3, ", returnParcel=");
        sb.append(bool4);
        sb.append(", returnNavHints=");
        sb.append(bool5);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
