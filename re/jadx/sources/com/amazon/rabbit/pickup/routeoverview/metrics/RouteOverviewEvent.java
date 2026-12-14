package com.amazon.rabbit.pickup.routeoverview.metrics;

import a.G$$ExternalSyntheticOutline0;
import a.Q$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOverviewEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\u001d\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "", "workflowType", "", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getWorkflowType", "()Ljava/lang/String;", "getDescription", "RouteOverviewPageLoaded", "RouteOverviewStarted", "RouteOverviewCompleted", "RouteOverviewUpdated", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewCompleted;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewPageLoaded;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewStarted;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewUpdated;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteOverviewEvent {
    private final String description;
    private final String workflowType;

    /* JADX INFO: compiled from: RouteOverviewEvent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewCompleted;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "workflow", "", "result", "isSuccessful", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getWorkflow", "()Ljava/lang/String;", "getResult", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteOverviewCompleted extends RouteOverviewEvent {
        private final boolean isSuccessful;
        private final String result;
        private final String workflow;

        public RouteOverviewCompleted(String str, String str2, boolean z2) {
            super(str, str2, null);
            this.workflow = str;
            this.result = str2;
            this.isSuccessful = z2;
        }

        public static /* synthetic */ RouteOverviewCompleted copy$default(RouteOverviewCompleted routeOverviewCompleted, String str, String str2, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeOverviewCompleted.workflow;
            }
            if ((i2 & 2) != 0) {
                str2 = routeOverviewCompleted.result;
            }
            if ((i2 & 4) != 0) {
                z2 = routeOverviewCompleted.isSuccessful;
            }
            return routeOverviewCompleted.copy(str, str2, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWorkflow() {
            return this.workflow;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSuccessful() {
            return this.isSuccessful;
        }

        public final RouteOverviewCompleted copy(String workflow, String result, boolean isSuccessful) {
            return new RouteOverviewCompleted(workflow, result, isSuccessful);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteOverviewCompleted)) {
                return false;
            }
            RouteOverviewCompleted routeOverviewCompleted = (RouteOverviewCompleted) other;
            return Intrinsics.areEqual(this.workflow, routeOverviewCompleted.workflow) && Intrinsics.areEqual(this.result, routeOverviewCompleted.result) && this.isSuccessful == routeOverviewCompleted.isSuccessful;
        }

        public final String getResult() {
            return this.result;
        }

        public final String getWorkflow() {
            return this.workflow;
        }

        public int hashCode() {
            String str = this.workflow;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.result;
            return Boolean.hashCode(this.isSuccessful) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final boolean isSuccessful() {
            return this.isSuccessful;
        }

        public String toString() {
            String str = this.workflow;
            String str2 = this.result;
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RouteOverviewCompleted(workflow=", str, ", result=", str2, ", isSuccessful="), this.isSuccessful, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RouteOverviewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewPageLoaded;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "pageName", "", "workflow", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "getWorkflow", "getDescription", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteOverviewPageLoaded extends RouteOverviewEvent {
        private final String description;
        private final String pageName;
        private final String workflow;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RouteOverviewPageLoaded(String pageName, String str, String str2) {
            super(str, str2, null);
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.pageName = pageName;
            this.workflow = str;
            this.description = str2;
        }

        public static /* synthetic */ RouteOverviewPageLoaded copy$default(RouteOverviewPageLoaded routeOverviewPageLoaded, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeOverviewPageLoaded.pageName;
            }
            if ((i2 & 2) != 0) {
                str2 = routeOverviewPageLoaded.workflow;
            }
            if ((i2 & 4) != 0) {
                str3 = routeOverviewPageLoaded.description;
            }
            return routeOverviewPageLoaded.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWorkflow() {
            return this.workflow;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final RouteOverviewPageLoaded copy(String pageName, String workflow, String description) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return new RouteOverviewPageLoaded(pageName, workflow, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteOverviewPageLoaded)) {
                return false;
            }
            RouteOverviewPageLoaded routeOverviewPageLoaded = (RouteOverviewPageLoaded) other;
            return Intrinsics.areEqual(this.pageName, routeOverviewPageLoaded.pageName) && Intrinsics.areEqual(this.workflow, routeOverviewPageLoaded.workflow) && Intrinsics.areEqual(this.description, routeOverviewPageLoaded.description);
        }

        @Override // com.amazon.rabbit.pickup.routeoverview.metrics.RouteOverviewEvent
        public String getDescription() {
            return this.description;
        }

        public final String getPageName() {
            return this.pageName;
        }

        public final String getWorkflow() {
            return this.workflow;
        }

        public int hashCode() {
            int iHashCode = this.pageName.hashCode() * 31;
            String str = this.workflow;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.pageName;
            String str2 = this.workflow;
            return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RouteOverviewPageLoaded(pageName=", str, ", workflow=", str2, ", description="), this.description, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RouteOverviewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewStarted;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "workflow", "", "<init>", "(Ljava/lang/String;)V", "getWorkflow", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteOverviewStarted extends RouteOverviewEvent {
        private final String workflow;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteOverviewStarted(String str) {
            super(str, null, 0 == true ? 1 : 0);
            this.workflow = str;
        }

        public static /* synthetic */ RouteOverviewStarted copy$default(RouteOverviewStarted routeOverviewStarted, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeOverviewStarted.workflow;
            }
            return routeOverviewStarted.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWorkflow() {
            return this.workflow;
        }

        public final RouteOverviewStarted copy(String workflow) {
            return new RouteOverviewStarted(workflow);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteOverviewStarted) && Intrinsics.areEqual(this.workflow, ((RouteOverviewStarted) other).workflow);
        }

        public final String getWorkflow() {
            return this.workflow;
        }

        public int hashCode() {
            String str = this.workflow;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("RouteOverviewStarted(workflow=", this.workflow, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RouteOverviewEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent$RouteOverviewUpdated;", "Lcom/amazon/rabbit/pickup/routeoverview/metrics/RouteOverviewEvent;", "workflow", "", MetricsConstants.DESCRIPTION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getWorkflow", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteOverviewUpdated extends RouteOverviewEvent {
        private final String description;
        private final String workflow;

        public RouteOverviewUpdated(String str, String str2) {
            super(str, str2, null);
            this.workflow = str;
            this.description = str2;
        }

        public static /* synthetic */ RouteOverviewUpdated copy$default(RouteOverviewUpdated routeOverviewUpdated, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeOverviewUpdated.workflow;
            }
            if ((i2 & 2) != 0) {
                str2 = routeOverviewUpdated.description;
            }
            return routeOverviewUpdated.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWorkflow() {
            return this.workflow;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final RouteOverviewUpdated copy(String workflow, String description) {
            return new RouteOverviewUpdated(workflow, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteOverviewUpdated)) {
                return false;
            }
            RouteOverviewUpdated routeOverviewUpdated = (RouteOverviewUpdated) other;
            return Intrinsics.areEqual(this.workflow, routeOverviewUpdated.workflow) && Intrinsics.areEqual(this.description, routeOverviewUpdated.description);
        }

        @Override // com.amazon.rabbit.pickup.routeoverview.metrics.RouteOverviewEvent
        public String getDescription() {
            return this.description;
        }

        public final String getWorkflow() {
            return this.workflow;
        }

        public int hashCode() {
            String str = this.workflow;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return Q$$ExternalSyntheticOutline0.m("RouteOverviewUpdated(workflow=", this.workflow, ", description=", this.description, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    private RouteOverviewEvent(String str, String str2) {
        this.workflowType = str;
        this.description = str2;
    }

    public /* synthetic */ RouteOverviewEvent(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    public String getDescription() {
        return this.description;
    }

    public String getWorkflowType() {
        return this.workflowType;
    }
}
