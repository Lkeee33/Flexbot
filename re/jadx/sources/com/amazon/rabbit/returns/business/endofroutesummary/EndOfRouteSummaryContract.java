package com.amazon.rabbit.returns.business.endofroutesummary;

import a.B$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.returns.business.endofroutesummary.business.RTSStationInformationProvider;
import com.amazon.rabbit.returns.business.returnsprovider.ReturnablesListItem;
import com.amazon.rabbit.returns.business.statemachine.ReturnsStateMachineInputProviderImpl;
import com.amazon.rabbit.returns.framework.gating.ReturnsVersion;
import com.amazon.rabbit.returns.framework.metrics.RafikiMetricsHelping;
import com.amazon.rabbit.returns.framework.util.ExecutionTime;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndOfRouteSummaryContract.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u0010HÆ\u0003J\t\u00103\u001a\u00020\u0010HÆ\u0003J\t\u00104\u001a\u00020\u0013HÆ\u0003J\t\u00105\u001a\u00020\u0015HÆ\u0003Js\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0014\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020:HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006<"}, d2 = {"Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteSummaryContract;", "", "stationClosedAlert", "Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteStationClosedAlert;", "stationInformationProvider", "Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSStationInformationProvider;", "returnableItems", "", "Lcom/amazon/rabbit/returns/business/returnsprovider/ReturnablesListItem;", "executionTime", "Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "metricsHelper", "Lcom/amazon/rabbit/returns/framework/metrics/RafikiMetricsHelping;", "isAgeVerifiedDelivery", "", "reservationId", "", "sessionId", ReturnsStateMachineInputProviderImpl.KEY_RETURNS_VERSION, "Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "buttonConfiguration", "Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", "<init>", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteStationClosedAlert;Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSStationInformationProvider;Ljava/util/List;Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;Lcom/amazon/rabbit/returns/framework/metrics/RafikiMetricsHelping;ZLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;)V", "getStationClosedAlert", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/EndOfRouteStationClosedAlert;", "getStationInformationProvider", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSStationInformationProvider;", "setStationInformationProvider", "(Lcom/amazon/rabbit/returns/business/endofroutesummary/business/RTSStationInformationProvider;)V", "getReturnableItems", "()Ljava/util/List;", "getExecutionTime", "()Lcom/amazon/rabbit/returns/framework/util/ExecutionTime;", "getMetricsHelper", "()Lcom/amazon/rabbit/returns/framework/metrics/RafikiMetricsHelping;", "()Z", "getReservationId", "()Ljava/lang/String;", "getSessionId", "getReturnsVersion", "()Lcom/amazon/rabbit/returns/framework/gating/ReturnsVersion;", "getButtonConfiguration", "()Lcom/amazon/rabbit/returns/business/endofroutesummary/ButtonStringConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EndOfRouteSummaryContract {
    private final ButtonStringConfiguration buttonConfiguration;
    private final ExecutionTime executionTime;
    private final boolean isAgeVerifiedDelivery;
    private final RafikiMetricsHelping metricsHelper;
    private final String reservationId;
    private final List<ReturnablesListItem> returnableItems;
    private final ReturnsVersion returnsVersion;
    private final String sessionId;
    private final EndOfRouteStationClosedAlert stationClosedAlert;
    private RTSStationInformationProvider stationInformationProvider;

    public EndOfRouteSummaryContract(EndOfRouteStationClosedAlert stationClosedAlert, RTSStationInformationProvider stationInformationProvider, List<ReturnablesListItem> returnableItems, ExecutionTime executionTime, RafikiMetricsHelping metricsHelper, boolean z2, String reservationId, String sessionId, ReturnsVersion returnsVersion, ButtonStringConfiguration buttonConfiguration) {
        Intrinsics.checkNotNullParameter(stationClosedAlert, "stationClosedAlert");
        Intrinsics.checkNotNullParameter(stationInformationProvider, "stationInformationProvider");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(buttonConfiguration, "buttonConfiguration");
        this.stationClosedAlert = stationClosedAlert;
        this.stationInformationProvider = stationInformationProvider;
        this.returnableItems = returnableItems;
        this.executionTime = executionTime;
        this.metricsHelper = metricsHelper;
        this.isAgeVerifiedDelivery = z2;
        this.reservationId = reservationId;
        this.sessionId = sessionId;
        this.returnsVersion = returnsVersion;
        this.buttonConfiguration = buttonConfiguration;
    }

    public /* synthetic */ EndOfRouteSummaryContract(EndOfRouteStationClosedAlert endOfRouteStationClosedAlert, RTSStationInformationProvider rTSStationInformationProvider, List list, ExecutionTime executionTime, RafikiMetricsHelping rafikiMetricsHelping, boolean z2, String str, String str2, ReturnsVersion returnsVersion, ButtonStringConfiguration buttonStringConfiguration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EndOfRouteStationClosedAlert.NONE : endOfRouteStationClosedAlert, rTSStationInformationProvider, list, (i2 & 8) != 0 ? ExecutionTime.END_OF_WORK : executionTime, rafikiMetricsHelping, z2, str, str2, returnsVersion, buttonStringConfiguration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EndOfRouteSummaryContract copy$default(EndOfRouteSummaryContract endOfRouteSummaryContract, EndOfRouteStationClosedAlert endOfRouteStationClosedAlert, RTSStationInformationProvider rTSStationInformationProvider, List list, ExecutionTime executionTime, RafikiMetricsHelping rafikiMetricsHelping, boolean z2, String str, String str2, ReturnsVersion returnsVersion, ButtonStringConfiguration buttonStringConfiguration, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            endOfRouteStationClosedAlert = endOfRouteSummaryContract.stationClosedAlert;
        }
        if ((i2 & 2) != 0) {
            rTSStationInformationProvider = endOfRouteSummaryContract.stationInformationProvider;
        }
        if ((i2 & 4) != 0) {
            list = endOfRouteSummaryContract.returnableItems;
        }
        if ((i2 & 8) != 0) {
            executionTime = endOfRouteSummaryContract.executionTime;
        }
        if ((i2 & 16) != 0) {
            rafikiMetricsHelping = endOfRouteSummaryContract.metricsHelper;
        }
        if ((i2 & 32) != 0) {
            z2 = endOfRouteSummaryContract.isAgeVerifiedDelivery;
        }
        if ((i2 & 64) != 0) {
            str = endOfRouteSummaryContract.reservationId;
        }
        if ((i2 & 128) != 0) {
            str2 = endOfRouteSummaryContract.sessionId;
        }
        if ((i2 & 256) != 0) {
            returnsVersion = endOfRouteSummaryContract.returnsVersion;
        }
        if ((i2 & 512) != 0) {
            buttonStringConfiguration = endOfRouteSummaryContract.buttonConfiguration;
        }
        ReturnsVersion returnsVersion2 = returnsVersion;
        ButtonStringConfiguration buttonStringConfiguration2 = buttonStringConfiguration;
        String str3 = str;
        String str4 = str2;
        RafikiMetricsHelping rafikiMetricsHelping2 = rafikiMetricsHelping;
        boolean z3 = z2;
        return endOfRouteSummaryContract.copy(endOfRouteStationClosedAlert, rTSStationInformationProvider, list, executionTime, rafikiMetricsHelping2, z3, str3, str4, returnsVersion2, buttonStringConfiguration2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EndOfRouteStationClosedAlert getStationClosedAlert() {
        return this.stationClosedAlert;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ButtonStringConfiguration getButtonConfiguration() {
        return this.buttonConfiguration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RTSStationInformationProvider getStationInformationProvider() {
        return this.stationInformationProvider;
    }

    public final List<ReturnablesListItem> component3() {
        return this.returnableItems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RafikiMetricsHelping getMetricsHelper() {
        return this.metricsHelper;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAgeVerifiedDelivery() {
        return this.isAgeVerifiedDelivery;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReservationId() {
        return this.reservationId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ReturnsVersion getReturnsVersion() {
        return this.returnsVersion;
    }

    public final EndOfRouteSummaryContract copy(EndOfRouteStationClosedAlert stationClosedAlert, RTSStationInformationProvider stationInformationProvider, List<ReturnablesListItem> returnableItems, ExecutionTime executionTime, RafikiMetricsHelping metricsHelper, boolean isAgeVerifiedDelivery, String reservationId, String sessionId, ReturnsVersion returnsVersion, ButtonStringConfiguration buttonConfiguration) {
        Intrinsics.checkNotNullParameter(stationClosedAlert, "stationClosedAlert");
        Intrinsics.checkNotNullParameter(stationInformationProvider, "stationInformationProvider");
        Intrinsics.checkNotNullParameter(returnableItems, "returnableItems");
        Intrinsics.checkNotNullParameter(executionTime, "executionTime");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(returnsVersion, "returnsVersion");
        Intrinsics.checkNotNullParameter(buttonConfiguration, "buttonConfiguration");
        return new EndOfRouteSummaryContract(stationClosedAlert, stationInformationProvider, returnableItems, executionTime, metricsHelper, isAgeVerifiedDelivery, reservationId, sessionId, returnsVersion, buttonConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EndOfRouteSummaryContract)) {
            return false;
        }
        EndOfRouteSummaryContract endOfRouteSummaryContract = (EndOfRouteSummaryContract) other;
        return this.stationClosedAlert == endOfRouteSummaryContract.stationClosedAlert && Intrinsics.areEqual(this.stationInformationProvider, endOfRouteSummaryContract.stationInformationProvider) && Intrinsics.areEqual(this.returnableItems, endOfRouteSummaryContract.returnableItems) && this.executionTime == endOfRouteSummaryContract.executionTime && Intrinsics.areEqual(this.metricsHelper, endOfRouteSummaryContract.metricsHelper) && this.isAgeVerifiedDelivery == endOfRouteSummaryContract.isAgeVerifiedDelivery && Intrinsics.areEqual(this.reservationId, endOfRouteSummaryContract.reservationId) && Intrinsics.areEqual(this.sessionId, endOfRouteSummaryContract.sessionId) && this.returnsVersion == endOfRouteSummaryContract.returnsVersion && Intrinsics.areEqual(this.buttonConfiguration, endOfRouteSummaryContract.buttonConfiguration);
    }

    public final ButtonStringConfiguration getButtonConfiguration() {
        return this.buttonConfiguration;
    }

    public final ExecutionTime getExecutionTime() {
        return this.executionTime;
    }

    public final RafikiMetricsHelping getMetricsHelper() {
        return this.metricsHelper;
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

    public final String getSessionId() {
        return this.sessionId;
    }

    public final EndOfRouteStationClosedAlert getStationClosedAlert() {
        return this.stationClosedAlert;
    }

    public final RTSStationInformationProvider getStationInformationProvider() {
        return this.stationInformationProvider;
    }

    public int hashCode() {
        return this.buttonConfiguration.hashCode() + ((this.returnsVersion.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.metricsHelper.hashCode() + ((this.executionTime.hashCode() + B$$ExternalSyntheticOutline0.m((this.stationInformationProvider.hashCode() + (this.stationClosedAlert.hashCode() * 31)) * 31, 31, this.returnableItems)) * 31)) * 31, 31, this.isAgeVerifiedDelivery), 31, this.reservationId), 31, this.sessionId)) * 31);
    }

    public final boolean isAgeVerifiedDelivery() {
        return this.isAgeVerifiedDelivery;
    }

    public final void setStationInformationProvider(RTSStationInformationProvider rTSStationInformationProvider) {
        Intrinsics.checkNotNullParameter(rTSStationInformationProvider, "<set-?>");
        this.stationInformationProvider = rTSStationInformationProvider;
    }

    public String toString() {
        EndOfRouteStationClosedAlert endOfRouteStationClosedAlert = this.stationClosedAlert;
        RTSStationInformationProvider rTSStationInformationProvider = this.stationInformationProvider;
        List<ReturnablesListItem> list = this.returnableItems;
        ExecutionTime executionTime = this.executionTime;
        RafikiMetricsHelping rafikiMetricsHelping = this.metricsHelper;
        boolean z2 = this.isAgeVerifiedDelivery;
        String str = this.reservationId;
        String str2 = this.sessionId;
        ReturnsVersion returnsVersion = this.returnsVersion;
        ButtonStringConfiguration buttonStringConfiguration = this.buttonConfiguration;
        StringBuilder sb = new StringBuilder("EndOfRouteSummaryContract(stationClosedAlert=");
        sb.append(endOfRouteStationClosedAlert);
        sb.append(", stationInformationProvider=");
        sb.append(rTSStationInformationProvider);
        sb.append(", returnableItems=");
        sb.append(list);
        sb.append(", executionTime=");
        sb.append(executionTime);
        sb.append(", metricsHelper=");
        sb.append(rafikiMetricsHelping);
        sb.append(", isAgeVerifiedDelivery=");
        sb.append(z2);
        sb.append(", reservationId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str, ", sessionId=", str2, ", returnsVersion=");
        sb.append(returnsVersion);
        sb.append(", buttonConfiguration=");
        sb.append(buttonStringConfiguration);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
