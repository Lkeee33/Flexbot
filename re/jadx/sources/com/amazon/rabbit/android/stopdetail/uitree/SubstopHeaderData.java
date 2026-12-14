package com.amazon.rabbit.android.stopdetail.uitree;

import a.B$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StopHierarchyComponent.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/uitree/SubstopHeaderData;", "", "primaryStopId", "", "drivingInfo", "substopKeys", "", "floorCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getPrimaryStopId", "()Ljava/lang/String;", "getDrivingInfo", "getSubstopKeys", "()Ljava/util/List;", "getFloorCount", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubstopHeaderData {
    private final String drivingInfo;
    private final int floorCount;
    private final String primaryStopId;
    private final List<String> substopKeys;

    public SubstopHeaderData(String primaryStopId, String str, List<String> substopKeys, int i2) {
        Intrinsics.checkNotNullParameter(primaryStopId, "primaryStopId");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        this.primaryStopId = primaryStopId;
        this.drivingInfo = str;
        this.substopKeys = substopKeys;
        this.floorCount = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubstopHeaderData copy$default(SubstopHeaderData substopHeaderData, String str, String str2, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = substopHeaderData.primaryStopId;
        }
        if ((i3 & 2) != 0) {
            str2 = substopHeaderData.drivingInfo;
        }
        if ((i3 & 4) != 0) {
            list = substopHeaderData.substopKeys;
        }
        if ((i3 & 8) != 0) {
            i2 = substopHeaderData.floorCount;
        }
        return substopHeaderData.copy(str, str2, list, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDrivingInfo() {
        return this.drivingInfo;
    }

    public final List<String> component3() {
        return this.substopKeys;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFloorCount() {
        return this.floorCount;
    }

    public final SubstopHeaderData copy(String primaryStopId, String drivingInfo, List<String> substopKeys, int floorCount) {
        Intrinsics.checkNotNullParameter(primaryStopId, "primaryStopId");
        Intrinsics.checkNotNullParameter(substopKeys, "substopKeys");
        return new SubstopHeaderData(primaryStopId, drivingInfo, substopKeys, floorCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubstopHeaderData)) {
            return false;
        }
        SubstopHeaderData substopHeaderData = (SubstopHeaderData) other;
        return Intrinsics.areEqual(this.primaryStopId, substopHeaderData.primaryStopId) && Intrinsics.areEqual(this.drivingInfo, substopHeaderData.drivingInfo) && Intrinsics.areEqual(this.substopKeys, substopHeaderData.substopKeys) && this.floorCount == substopHeaderData.floorCount;
    }

    public final String getDrivingInfo() {
        return this.drivingInfo;
    }

    public final int getFloorCount() {
        return this.floorCount;
    }

    public final String getPrimaryStopId() {
        return this.primaryStopId;
    }

    public final List<String> getSubstopKeys() {
        return this.substopKeys;
    }

    public int hashCode() {
        int iHashCode = this.primaryStopId.hashCode() * 31;
        String str = this.drivingInfo;
        return Integer.hashCode(this.floorCount) + B$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.substopKeys);
    }

    public String toString() {
        String str = this.primaryStopId;
        String str2 = this.drivingInfo;
        List<String> list = this.substopKeys;
        int i2 = this.floorCount;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SubstopHeaderData(primaryStopId=", str, ", drivingInfo=", str2, ", substopKeys=");
        sbM.append(list);
        sbM.append(", floorCount=");
        sbM.append(i2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
