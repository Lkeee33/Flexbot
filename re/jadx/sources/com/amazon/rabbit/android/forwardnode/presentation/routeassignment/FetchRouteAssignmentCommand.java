package com.amazon.rabbit.android.forwardnode.presentation.routeassignment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand;", "", "<init>", "()V", "FetchRoute", "Complete", "RefreshItinerary", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$Complete;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$FetchRoute;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$RefreshItinerary;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FetchRouteAssignmentCommand {

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$Complete;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand;", "result", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResult;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResult;)V", "getResult", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends FetchRouteAssignmentCommand {
        private final FetchRouteAssignmentResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(FetchRouteAssignmentResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, FetchRouteAssignmentResult fetchRouteAssignmentResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fetchRouteAssignmentResult = complete.result;
            }
            return complete.copy(fetchRouteAssignmentResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FetchRouteAssignmentResult getResult() {
            return this.result;
        }

        public final Complete copy(FetchRouteAssignmentResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final FetchRouteAssignmentResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$FetchRoute;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand;", "routeId", "", "<init>", "(Ljava/lang/String;)V", "getRouteId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FetchRoute extends FetchRouteAssignmentCommand {
        private final String routeId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FetchRoute(String routeId) {
            super(null);
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            this.routeId = routeId;
        }

        public static /* synthetic */ FetchRoute copy$default(FetchRoute fetchRoute, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = fetchRoute.routeId;
            }
            return fetchRoute.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRouteId() {
            return this.routeId;
        }

        public final FetchRoute copy(String routeId) {
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            return new FetchRoute(routeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FetchRoute) && Intrinsics.areEqual(this.routeId, ((FetchRoute) other).routeId);
        }

        public final String getRouteId() {
            return this.routeId;
        }

        public int hashCode() {
            return this.routeId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("FetchRoute(routeId=", this.routeId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand$RefreshItinerary;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentCommand;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshItinerary extends FetchRouteAssignmentCommand {
        public static final RefreshItinerary INSTANCE = new RefreshItinerary();

        private RefreshItinerary() {
            super(null);
        }
    }

    private FetchRouteAssignmentCommand() {
    }

    public /* synthetic */ FetchRouteAssignmentCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
