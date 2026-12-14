package com.amazon.rabbit.android.guidance.itineraryoverview.bric;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.instruction.client.kotlin.ItineraryOverviewGuidanceStatusEventContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand;", "", "<init>", "()V", "ItineraryOverviewStatus", "Complete", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$Complete;", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ShowItineraryOverviewCommand {

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$Complete;", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand;", "result", "Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$ItineraryOverviewStatus;", "<init>", "(Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$ItineraryOverviewStatus;)V", "getResult", "()Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$ItineraryOverviewStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends ShowItineraryOverviewCommand {
        private final ItineraryOverviewStatus result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(ItineraryOverviewStatus result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, ItineraryOverviewStatus itineraryOverviewStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                itineraryOverviewStatus = complete.result;
            }
            return complete.copy(itineraryOverviewStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryOverviewStatus getResult() {
            return this.result;
        }

        public final Complete copy(ItineraryOverviewStatus result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final ItineraryOverviewStatus getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ShowItineraryOverviewInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/guidance/itineraryoverview/bric/ShowItineraryOverviewCommand$ItineraryOverviewStatus;", "", "status", "Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "routeFirstTypes", "", "", "<init>", "(Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;Ljava/util/List;)V", "getStatus", "()Lcom/amazon/rabbit/instruction/client/kotlin/ItineraryOverviewGuidanceStatusEventContent$Status;", "getRouteFirstTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidGuidance_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ItineraryOverviewStatus {
        private final List<String> routeFirstTypes;
        private final ItineraryOverviewGuidanceStatusEventContent.Status status;

        public ItineraryOverviewStatus(ItineraryOverviewGuidanceStatusEventContent.Status status, List<String> routeFirstTypes) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(routeFirstTypes, "routeFirstTypes");
            this.status = status;
            this.routeFirstTypes = routeFirstTypes;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ItineraryOverviewStatus copy$default(ItineraryOverviewStatus itineraryOverviewStatus, ItineraryOverviewGuidanceStatusEventContent.Status status, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                status = itineraryOverviewStatus.status;
            }
            if ((i2 & 2) != 0) {
                list = itineraryOverviewStatus.routeFirstTypes;
            }
            return itineraryOverviewStatus.copy(status, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ItineraryOverviewGuidanceStatusEventContent.Status getStatus() {
            return this.status;
        }

        public final List<String> component2() {
            return this.routeFirstTypes;
        }

        public final ItineraryOverviewStatus copy(ItineraryOverviewGuidanceStatusEventContent.Status status, List<String> routeFirstTypes) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(routeFirstTypes, "routeFirstTypes");
            return new ItineraryOverviewStatus(status, routeFirstTypes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItineraryOverviewStatus)) {
                return false;
            }
            ItineraryOverviewStatus itineraryOverviewStatus = (ItineraryOverviewStatus) other;
            return this.status == itineraryOverviewStatus.status && Intrinsics.areEqual(this.routeFirstTypes, itineraryOverviewStatus.routeFirstTypes);
        }

        public final List<String> getRouteFirstTypes() {
            return this.routeFirstTypes;
        }

        public final ItineraryOverviewGuidanceStatusEventContent.Status getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.routeFirstTypes.hashCode() + (this.status.hashCode() * 31);
        }

        public String toString() {
            return "ItineraryOverviewStatus(status=" + this.status + ", routeFirstTypes=" + this.routeFirstTypes + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ShowItineraryOverviewCommand() {
    }

    public /* synthetic */ ShowItineraryOverviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
