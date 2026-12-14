package com.amazon.rabbit.returns.business.revy.adolselection;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ADOLSelectionContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u00101\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0014HÆ\u0003J¬\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u00108J\u0014\u00109\u001a\u00020\u00142\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020<HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006>"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;", "", ShipperContainerMessagePayload.SERVICE_AREA_ID, "", "routeId", "originStationCode", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "stationName", "stationAddress", "stationLatitude", "", "stationLongitude", "sessionId", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, ReturnsStateMachineInputProviderImpl.KEY_FORMATTED_DEADLINE, ReturnsStateMachineInputProviderImpl.KEY_USE_OFFLINE_FALLBACK, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/lang/String;Ljava/lang/String;Z)V", "getServiceAreaId", "()Ljava/lang/String;", "getRouteId", "getOriginStationCode", "getReturnableItems", "()Ljava/util/List;", "getStationName", "getStationAddress", "getStationLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getStationLongitude", "getSessionId", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getReturnsVersion", "getFormattedDeadline", "getUseOfflineFallback", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Ljava/lang/String;Ljava/lang/String;Z)Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLSelectionContract;", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ADOLSelectionContract {
    private final ExecutionTime executionTime;
    private final String formattedDeadline;
    private final String originStationCode;
    private final List<ReturnablesListItem> returnableItems;
    private final String returnsVersion;
    private final String routeId;
    private final String serviceAreaId;
    private final String sessionId;
    private final String stationAddress;
    private final Double stationLatitude;
    private final Double stationLongitude;
    private final String stationName;
    private final boolean useOfflineFallback;

    public ADOLSelectionContract(String str, String str2, String str3, List<ReturnablesListItem> returnableItems, String str4, String str5, Double d2, Double d3, String str6, ExecutionTime executionTime, String str7, String str8, boolean z2) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        this.serviceAreaId = str;
        this.routeId = str2;
        this.originStationCode = str3;
        this.returnableItems = returnableItems;
        this.stationName = str4;
        this.stationAddress = str5;
        this.stationLatitude = d2;
        this.stationLongitude = d3;
        this.sessionId = str6;
        this.executionTime = executionTime;
        this.returnsVersion = str7;
        this.formattedDeadline = str8;
        this.useOfflineFallback = z2;
    }

    public /* synthetic */ ADOLSelectionContract(String str, String str2, String str3, List list, String str4, String str5, Double d2, Double d3, String str6, ExecutionTime executionTime, String str7, String str8, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : d3, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : executionTime, (i2 & 1024) != 0 ? null : str7, (i2 & 2048) != 0 ? null : str8, (i2 & 4096) != 0 ? false : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ADOLSelectionContract copy$default(ADOLSelectionContract aDOLSelectionContract, String str, String str2, String str3, List list, String str4, String str5, Double d2, Double d3, String str6, ExecutionTime executionTime, String str7, String str8, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aDOLSelectionContract.serviceAreaId;
        }
        return aDOLSelectionContract.copy(str, (i2 & 2) != 0 ? aDOLSelectionContract.routeId : str2, (i2 & 4) != 0 ? aDOLSelectionContract.originStationCode : str3, (i2 & 8) != 0 ? aDOLSelectionContract.returnableItems : list, (i2 & 16) != 0 ? aDOLSelectionContract.stationName : str4, (i2 & 32) != 0 ? aDOLSelectionContract.stationAddress : str5, (i2 & 64) != 0 ? aDOLSelectionContract.stationLatitude : d2, (i2 & 128) != 0 ? aDOLSelectionContract.stationLongitude : d3, (i2 & 256) != 0 ? aDOLSelectionContract.sessionId : str6, (i2 & 512) != 0 ? aDOLSelectionContract.executionTime : executionTime, (i2 & 1024) != 0 ? aDOLSelectionContract.returnsVersion : str7, (i2 & 2048) != 0 ? aDOLSelectionContract.formattedDeadline : str8, (i2 & 4096) != 0 ? aDOLSelectionContract.useOfflineFallback : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getReturnsVersion() {
        return this.returnsVersion;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getFormattedDeadline() {
        return this.formattedDeadline;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getUseOfflineFallback() {
        return this.useOfflineFallback;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOriginStationCode() {
        return this.originStationCode;
    }

    public final List<ReturnablesListItem> component4() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStationName() {
        return this.stationName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStationAddress() {
        return this.stationAddress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getStationLatitude() {
        return this.stationLatitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getStationLongitude() {
        return this.stationLongitude;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public final ADOLSelectionContract copy(String serviceAreaId, String routeId, String originStationCode, List<ReturnablesListItem> returnableItems, String stationName, String stationAddress, Double stationLatitude, Double stationLongitude, String sessionId, ExecutionTime executionTime, String returnsVersion, String formattedDeadline, boolean useOfflineFallback) {
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        return new ADOLSelectionContract(serviceAreaId, routeId, originStationCode, returnableItems, stationName, stationAddress, stationLatitude, stationLongitude, sessionId, executionTime, returnsVersion, formattedDeadline, useOfflineFallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ADOLSelectionContract)) {
            return false;
        }
        ADOLSelectionContract aDOLSelectionContract = (ADOLSelectionContract) other;
        return Intrinsics.areEqual(this.serviceAreaId, aDOLSelectionContract.serviceAreaId) && Intrinsics.areEqual(this.routeId, aDOLSelectionContract.routeId) && Intrinsics.areEqual(this.originStationCode, aDOLSelectionContract.originStationCode) && Intrinsics.areEqual(this.returnableItems, aDOLSelectionContract.returnableItems) && Intrinsics.areEqual(this.stationName, aDOLSelectionContract.stationName) && Intrinsics.areEqual(this.stationAddress, aDOLSelectionContract.stationAddress) && Intrinsics.areEqual((Object) this.stationLatitude, (Object) aDOLSelectionContract.stationLatitude) && Intrinsics.areEqual((Object) this.stationLongitude, (Object) aDOLSelectionContract.stationLongitude) && Intrinsics.areEqual(this.sessionId, aDOLSelectionContract.sessionId) && this.executionTime == aDOLSelectionContract.executionTime && Intrinsics.areEqual(this.returnsVersion, aDOLSelectionContract.returnsVersion) && Intrinsics.areEqual(this.formattedDeadline, aDOLSelectionContract.formattedDeadline) && this.useOfflineFallback == aDOLSelectionContract.useOfflineFallback;
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final String getFormattedDeadline() {
        return this.formattedDeadline;
    }

    public final String getOriginStationCode() {
        return this.originStationCode;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final String getReturnsVersion() {
        return this.returnsVersion;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getStationAddress() {
        return this.stationAddress;
    }

    public final Double getStationLatitude() {
        return this.stationLatitude;
    }

    public final Double getStationLongitude() {
        return this.stationLongitude;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final boolean getUseOfflineFallback() {
        return this.useOfflineFallback;
    }

    public int hashCode() {
        String str = this.serviceAreaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.routeId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originStationCode;
        int iM = B$$ExternalSyntheticOutline0.m((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.returnableItems);
        String str4 = this.stationName;
        int iHashCode3 = (iM + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stationAddress;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d2 = this.stationLatitude;
        int iHashCode5 = (iHashCode4 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.stationLongitude;
        int iHashCode6 = (iHashCode5 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str6 = this.sessionId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ExecutionTime executionTime = this.executionTime;
        int iHashCode8 = (iHashCode7 + (executionTime == null ? 0 : executionTime.hashCode())) * 31;
        String str7 = this.returnsVersion;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.formattedDeadline;
        return Boolean.hashCode(this.useOfflineFallback) + ((iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.serviceAreaId;
        String str2 = this.routeId;
        String str3 = this.originStationCode;
        List<ReturnablesListItem> list = this.returnableItems;
        String str4 = this.stationName;
        String str5 = this.stationAddress;
        Double d2 = this.stationLatitude;
        Double d3 = this.stationLongitude;
        String str6 = this.sessionId;
        ExecutionTime executionTime = this.executionTime;
        String str7 = this.returnsVersion;
        String str8 = this.formattedDeadline;
        boolean z2 = this.useOfflineFallback;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ADOLSelectionContract(serviceAreaId=", str, ", routeId=", str2, ", originStationCode=");
        D$$ExternalSyntheticOutline1.m(str3, ", returnableItems=", ", stationName=", sbM, list);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", stationAddress=", str5, ", stationLatitude=");
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", stationLongitude=", d3, ", sessionId=");
        sbM.append(str6);
        sbM.append(", executionTime=");
        sbM.append(executionTime);
        sbM.append(", returnsVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str7, ", formattedDeadline=", str8, ", useOfflineFallback=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
