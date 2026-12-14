package com.amazon.rabbit.pickup.routecodescanner;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickup.routecodescanner.business.ItinerarySyncingManager;
import com.amazon.rabbit.pickup.routecodescanner.business.RouteAssigningManager;
import com.amazon.rabbit.returns.business.metrics.PUBRMetricsHelper;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteCodeScannerContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerContract;", "", "taskID", "", "taskVersion", "routeAssigner", "Lcom/amazon/rabbit/pickup/routecodescanner/business/RouteAssigningManager;", "itinerarySyncronizer", "Lcom/amazon/rabbit/pickup/routecodescanner/business/ItinerarySyncingManager;", "metricsHelper", "Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/pickup/routecodescanner/business/RouteAssigningManager;Lcom/amazon/rabbit/pickup/routecodescanner/business/ItinerarySyncingManager;Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;)V", "getTaskID", "()Ljava/lang/String;", "getTaskVersion", "getRouteAssigner", "()Lcom/amazon/rabbit/pickup/routecodescanner/business/RouteAssigningManager;", "getItinerarySyncronizer", "()Lcom/amazon/rabbit/pickup/routecodescanner/business/ItinerarySyncingManager;", "getMetricsHelper", "()Lcom/amazon/rabbit/returns/business/metrics/PUBRMetricsHelper;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteCodeScannerContract {
    private final ItinerarySyncingManager itinerarySyncronizer;
    private final PUBRMetricsHelper metricsHelper;
    private final RouteAssigningManager routeAssigner;
    private final String taskID;
    private final String taskVersion;

    public RouteCodeScannerContract(String taskID, String taskVersion, RouteAssigningManager routeAssigner, ItinerarySyncingManager itinerarySyncronizer, PUBRMetricsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        Intrinsics.checkNotNullParameter(taskVersion, "taskVersion");
        Intrinsics.checkNotNullParameter(routeAssigner, "routeAssigner");
        Intrinsics.checkNotNullParameter(itinerarySyncronizer, "itinerarySyncronizer");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        this.taskID = taskID;
        this.taskVersion = taskVersion;
        this.routeAssigner = routeAssigner;
        this.itinerarySyncronizer = itinerarySyncronizer;
        this.metricsHelper = metricsHelper;
    }

    public static /* synthetic */ RouteCodeScannerContract copy$default(RouteCodeScannerContract routeCodeScannerContract, String str, String str2, RouteAssigningManager routeAssigningManager, ItinerarySyncingManager itinerarySyncingManager, PUBRMetricsHelper pUBRMetricsHelper, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeCodeScannerContract.taskID;
        }
        if ((i2 & 2) != 0) {
            str2 = routeCodeScannerContract.taskVersion;
        }
        if ((i2 & 4) != 0) {
            routeAssigningManager = routeCodeScannerContract.routeAssigner;
        }
        if ((i2 & 8) != 0) {
            itinerarySyncingManager = routeCodeScannerContract.itinerarySyncronizer;
        }
        if ((i2 & 16) != 0) {
            pUBRMetricsHelper = routeCodeScannerContract.metricsHelper;
        }
        PUBRMetricsHelper pUBRMetricsHelper2 = pUBRMetricsHelper;
        RouteAssigningManager routeAssigningManager2 = routeAssigningManager;
        return routeCodeScannerContract.copy(str, str2, routeAssigningManager2, itinerarySyncingManager, pUBRMetricsHelper2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskID() {
        return this.taskID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTaskVersion() {
        return this.taskVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RouteAssigningManager getRouteAssigner() {
        return this.routeAssigner;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ItinerarySyncingManager getItinerarySyncronizer() {
        return this.itinerarySyncronizer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PUBRMetricsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final RouteCodeScannerContract copy(String taskID, String taskVersion, RouteAssigningManager routeAssigner, ItinerarySyncingManager itinerarySyncronizer, PUBRMetricsHelper metricsHelper) {
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        Intrinsics.checkNotNullParameter(taskVersion, "taskVersion");
        Intrinsics.checkNotNullParameter(routeAssigner, "routeAssigner");
        Intrinsics.checkNotNullParameter(itinerarySyncronizer, "itinerarySyncronizer");
        Intrinsics.checkNotNullParameter(metricsHelper, "metricsHelper");
        return new RouteCodeScannerContract(taskID, taskVersion, routeAssigner, itinerarySyncronizer, metricsHelper);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteCodeScannerContract)) {
            return false;
        }
        RouteCodeScannerContract routeCodeScannerContract = (RouteCodeScannerContract) other;
        return Intrinsics.areEqual(this.taskID, routeCodeScannerContract.taskID) && Intrinsics.areEqual(this.taskVersion, routeCodeScannerContract.taskVersion) && Intrinsics.areEqual(this.routeAssigner, routeCodeScannerContract.routeAssigner) && Intrinsics.areEqual(this.itinerarySyncronizer, routeCodeScannerContract.itinerarySyncronizer) && Intrinsics.areEqual(this.metricsHelper, routeCodeScannerContract.metricsHelper);
    }

    public final ItinerarySyncingManager getItinerarySyncronizer() {
        return this.itinerarySyncronizer;
    }

    public final PUBRMetricsHelper getMetricsHelper() {
        return this.metricsHelper;
    }

    public final RouteAssigningManager getRouteAssigner() {
        return this.routeAssigner;
    }

    public final String getTaskID() {
        return this.taskID;
    }

    public final String getTaskVersion() {
        return this.taskVersion;
    }

    public int hashCode() {
        return this.metricsHelper.hashCode() + ((this.itinerarySyncronizer.hashCode() + ((this.routeAssigner.hashCode() + c$$ExternalSyntheticOutline0.m(this.taskID.hashCode() * 31, 31, this.taskVersion)) * 31)) * 31);
    }

    public String toString() {
        String str = this.taskID;
        String str2 = this.taskVersion;
        RouteAssigningManager routeAssigningManager = this.routeAssigner;
        ItinerarySyncingManager itinerarySyncingManager = this.itinerarySyncronizer;
        PUBRMetricsHelper pUBRMetricsHelper = this.metricsHelper;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("RouteCodeScannerContract(taskID=", str, ", taskVersion=", str2, ", routeAssigner=");
        sbM.append(routeAssigningManager);
        sbM.append(", itinerarySyncronizer=");
        sbM.append(itinerarySyncingManager);
        sbM.append(", metricsHelper=");
        sbM.append(pUBRMetricsHelper);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
