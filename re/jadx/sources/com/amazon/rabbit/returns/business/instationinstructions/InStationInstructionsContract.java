package com.amazon.rabbit.returns.business.instationinstructions;

import a.B$$ExternalSyntheticOutline0;
import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InStationInstructionsContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010HÆ\u0003J}\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0014\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u000205HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#¨\u00067"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsContract;", "", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "requireScan", "", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "uiDataStructure", "Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIDataStructure;", "uiData", "Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIData;", "sessionId", "", "reservationId", ShipperContainerMessagePayload.SERVICE_AREA_ID, "launchSource", "<init>", "(Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;ZLcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Ljava/util/List;Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIDataStructure;Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getRequireScan", "()Z", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getReturnableItems", "()Ljava/util/List;", "getUiDataStructure", "()Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIDataStructure;", "getUiData", "()Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsUIData;", "getSessionId", "()Ljava/lang/String;", "getReservationId", "getServiceAreaId", "getLaunchSource", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InStationInstructionsContract {
    private final ExecutionTime executionTime;
    private final String launchSource;
    private final boolean requireScan;
    private final String reservationId;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final String serviceAreaId;
    private final String sessionId;
    private final InStationInstructionsUIData uiData;
    private final InStationInstructionsUIDataStructure uiDataStructure;

    public InStationInstructionsContract(ExecutionTime executionTime, boolean z2, ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems, InStationInstructionsUIDataStructure uiDataStructure, InStationInstructionsUIData inStationInstructionsUIData, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(uiDataStructure, "uiDataStructure");
        this.executionTime = executionTime;
        this.requireScan = z2;
        this.returnsVersion = returnsVersion;
        this.returnableItems = returnableItems;
        this.uiDataStructure = uiDataStructure;
        this.uiData = inStationInstructionsUIData;
        this.sessionId = str;
        this.reservationId = str2;
        this.serviceAreaId = str3;
        this.launchSource = str4;
    }

    public /* synthetic */ InStationInstructionsContract(ExecutionTime executionTime, boolean z2, ReturnsVersion returnsVersion, List list, InStationInstructionsUIDataStructure inStationInstructionsUIDataStructure, InStationInstructionsUIData inStationInstructionsUIData, String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ExecutionTime.END_OF_WORK : executionTime, z2, returnsVersion, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, inStationInstructionsUIDataStructure, (i2 & 32) != 0 ? null : inStationInstructionsUIData, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? null : str2, (i2 & 256) != 0 ? null : str3, (i2 & 512) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InStationInstructionsContract copy$default(InStationInstructionsContract inStationInstructionsContract, ExecutionTime executionTime, boolean z2, ReturnsVersion returnsVersion, List list, InStationInstructionsUIDataStructure inStationInstructionsUIDataStructure, InStationInstructionsUIData inStationInstructionsUIData, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            executionTime = inStationInstructionsContract.executionTime;
        }
        if ((i2 & 2) != 0) {
            z2 = inStationInstructionsContract.requireScan;
        }
        if ((i2 & 4) != 0) {
            returnsVersion = inStationInstructionsContract.returnsVersion;
        }
        if ((i2 & 8) != 0) {
            list = inStationInstructionsContract.returnableItems;
        }
        if ((i2 & 16) != 0) {
            inStationInstructionsUIDataStructure = inStationInstructionsContract.uiDataStructure;
        }
        if ((i2 & 32) != 0) {
            inStationInstructionsUIData = inStationInstructionsContract.uiData;
        }
        if ((i2 & 64) != 0) {
            str = inStationInstructionsContract.sessionId;
        }
        if ((i2 & 128) != 0) {
            str2 = inStationInstructionsContract.reservationId;
        }
        if ((i2 & 256) != 0) {
            str3 = inStationInstructionsContract.serviceAreaId;
        }
        if ((i2 & 512) != 0) {
            str4 = inStationInstructionsContract.launchSource;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str;
        String str8 = str2;
        InStationInstructionsUIDataStructure inStationInstructionsUIDataStructure2 = inStationInstructionsUIDataStructure;
        InStationInstructionsUIData inStationInstructionsUIData2 = inStationInstructionsUIData;
        return inStationInstructionsContract.copy(executionTime, z2, returnsVersion, list, inStationInstructionsUIDataStructure2, inStationInstructionsUIData2, str7, str8, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLaunchSource() {
        return this.launchSource;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRequireScan() {
        return this.requireScan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final List<ReturnablesListItem> component4() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InStationInstructionsUIDataStructure getUiDataStructure() {
        return this.uiDataStructure;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InStationInstructionsUIData getUiData() {
        return this.uiData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final InStationInstructionsContract copy(ExecutionTime executionTime, boolean requireScan, ReturnsVersion returnsVersion, List<ReturnablesListItem> returnableItems, InStationInstructionsUIDataStructure uiDataStructure, InStationInstructionsUIData uiData, String sessionId, String reservationId, String serviceAreaId, String launchSource) {
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(uiDataStructure, "uiDataStructure");
        return new InStationInstructionsContract(executionTime, requireScan, returnsVersion, returnableItems, uiDataStructure, uiData, sessionId, reservationId, serviceAreaId, launchSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InStationInstructionsContract)) {
            return false;
        }
        InStationInstructionsContract inStationInstructionsContract = (InStationInstructionsContract) other;
        return this.executionTime == inStationInstructionsContract.executionTime && this.requireScan == inStationInstructionsContract.requireScan && this.returnsVersion == inStationInstructionsContract.returnsVersion && Intrinsics.areEqual(this.returnableItems, inStationInstructionsContract.returnableItems) && this.uiDataStructure == inStationInstructionsContract.uiDataStructure && Intrinsics.areEqual(this.uiData, inStationInstructionsContract.uiData) && Intrinsics.areEqual(this.sessionId, inStationInstructionsContract.sessionId) && Intrinsics.areEqual(this.reservationId, inStationInstructionsContract.reservationId) && Intrinsics.areEqual(this.serviceAreaId, inStationInstructionsContract.serviceAreaId) && Intrinsics.areEqual(this.launchSource, inStationInstructionsContract.launchSource);
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final String getLaunchSource() {
        return this.launchSource;
    }

    public final boolean getRequireScan() {
        return this.requireScan;
    }

    public final String getReservationId() {
        return this.reservationId;
    }

    public final List<ReturnablesListItem> getReturnableItems() {
        return this.returnableItems;
    }

    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final String getServiceAreaId() {
        return this.serviceAreaId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final InStationInstructionsUIData getUiData() {
        return this.uiData;
    }

    public final InStationInstructionsUIDataStructure getUiDataStructure() {
        return this.uiDataStructure;
    }

    public int hashCode() {
        int iHashCode = (this.uiDataStructure.hashCode() + B$$ExternalSyntheticOutline0.m((this.returnsVersion.hashCode() + J$$ExternalSyntheticOutline0.m(this.executionTime.hashCode() * 31, 31, this.requireScan)) * 31, 31, this.returnableItems)) * 31;
        InStationInstructionsUIData inStationInstructionsUIData = this.uiData;
        int iHashCode2 = (iHashCode + (inStationInstructionsUIData == null ? 0 : inStationInstructionsUIData.hashCode())) * 31;
        String str = this.sessionId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.reservationId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceAreaId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.launchSource;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        ExecutionTime executionTime = this.executionTime;
        boolean z2 = this.requireScan;
        ReturnsVersion returnsVersion = this.returnsVersion;
        List<ReturnablesListItem> list = this.returnableItems;
        InStationInstructionsUIDataStructure inStationInstructionsUIDataStructure = this.uiDataStructure;
        InStationInstructionsUIData inStationInstructionsUIData = this.uiData;
        String str = this.sessionId;
        String str2 = this.reservationId;
        String str3 = this.serviceAreaId;
        String str4 = this.launchSource;
        StringBuilder sb = new StringBuilder("InStationInstructionsContract(executionTime=");
        sb.append(executionTime);
        sb.append(", requireScan=");
        sb.append(z2);
        sb.append(", returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", returnableItems=");
        sb.append(list);
        sb.append(", uiDataStructure=");
        sb.append(inStationInstructionsUIDataStructure);
        sb.append(", uiData=");
        sb.append(inStationInstructionsUIData);
        sb.append(", sessionId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", reservationId=", str2, ", serviceAreaId=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str3, ", launchSource=", str4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
