package com.amazon.rabbit.android.forwardnode.presentation.routeassignment;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "", "<init>", "()V", "FetchRouteId", "WrongCodeScanned", "RouteProcessed", "ErrorFetchingRoute", "RefreshItineraryProcessed", "ErrorRefreshingItinerary", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$ErrorFetchingRoute;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$ErrorRefreshingItinerary;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$FetchRouteId;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$RefreshItineraryProcessed;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$RouteProcessed;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$WrongCodeScanned;", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FetchRouteAssignmentEvent {

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$ErrorFetchingRoute;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "failureReason", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;)V", "getFailureReason", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorFetchingRoute extends FetchRouteAssignmentEvent {
        private final FetchRouteAssignmentFailureReason failureReason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorFetchingRoute(FetchRouteAssignmentFailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public static /* synthetic */ ErrorFetchingRoute copy$default(ErrorFetchingRoute errorFetchingRoute, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fetchRouteAssignmentFailureReason = errorFetchingRoute.failureReason;
            }
            return errorFetchingRoute.copy(fetchRouteAssignmentFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        public final ErrorFetchingRoute copy(FetchRouteAssignmentFailureReason failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new ErrorFetchingRoute(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorFetchingRoute) && this.failureReason == ((ErrorFetchingRoute) other).failureReason;
        }

        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "ErrorFetchingRoute(failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$ErrorRefreshingItinerary;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "failureReason", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;)V", "getFailureReason", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorRefreshingItinerary extends FetchRouteAssignmentEvent {
        private final FetchRouteAssignmentFailureReason failureReason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorRefreshingItinerary(FetchRouteAssignmentFailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.failureReason = failureReason;
        }

        public static /* synthetic */ ErrorRefreshingItinerary copy$default(ErrorRefreshingItinerary errorRefreshingItinerary, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                fetchRouteAssignmentFailureReason = errorRefreshingItinerary.failureReason;
            }
            return errorRefreshingItinerary.copy(fetchRouteAssignmentFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        public final ErrorRefreshingItinerary copy(FetchRouteAssignmentFailureReason failureReason) {
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            return new ErrorRefreshingItinerary(failureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorRefreshingItinerary) && this.failureReason == ((ErrorRefreshingItinerary) other).failureReason;
        }

        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        public int hashCode() {
            return this.failureReason.hashCode();
        }

        public String toString() {
            return "ErrorRefreshingItinerary(failureReason=" + this.failureReason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$FetchRouteId;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FetchRouteId extends FetchRouteAssignmentEvent {
        public static final FetchRouteId INSTANCE = new FetchRouteId();

        private FetchRouteId() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$RefreshItineraryProcessed;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RefreshItineraryProcessed extends FetchRouteAssignmentEvent {
        public static final RefreshItineraryProcessed INSTANCE = new RefreshItineraryProcessed();

        private RefreshItineraryProcessed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$RouteProcessed;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "isValid", "", "failureReason", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "rawFailureReason", "", "<init>", "(ZLcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;Ljava/lang/String;)V", "()Z", "getFailureReason", "()Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentFailureReason;", "getRawFailureReason", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RouteProcessed extends FetchRouteAssignmentEvent {
        private final FetchRouteAssignmentFailureReason failureReason;
        private final boolean isValid;
        private final String rawFailureReason;

        public RouteProcessed(boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str) {
            super(null);
            this.isValid = z2;
            this.failureReason = fetchRouteAssignmentFailureReason;
            this.rawFailureReason = str;
        }

        public /* synthetic */ RouteProcessed(boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i2 & 2) != 0 ? null : fetchRouteAssignmentFailureReason, (i2 & 4) != 0 ? null : str);
        }

        public static /* synthetic */ RouteProcessed copy$default(RouteProcessed routeProcessed, boolean z2, FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = routeProcessed.isValid;
            }
            if ((i2 & 2) != 0) {
                fetchRouteAssignmentFailureReason = routeProcessed.failureReason;
            }
            if ((i2 & 4) != 0) {
                str = routeProcessed.rawFailureReason;
            }
            return routeProcessed.copy(z2, fetchRouteAssignmentFailureReason, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsValid() {
            return this.isValid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRawFailureReason() {
            return this.rawFailureReason;
        }

        public final RouteProcessed copy(boolean isValid, FetchRouteAssignmentFailureReason failureReason, String rawFailureReason) {
            return new RouteProcessed(isValid, failureReason, rawFailureReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteProcessed)) {
                return false;
            }
            RouteProcessed routeProcessed = (RouteProcessed) other;
            return this.isValid == routeProcessed.isValid && this.failureReason == routeProcessed.failureReason && Intrinsics.areEqual(this.rawFailureReason, routeProcessed.rawFailureReason);
        }

        public final FetchRouteAssignmentFailureReason getFailureReason() {
            return this.failureReason;
        }

        public final String getRawFailureReason() {
            return this.rawFailureReason;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isValid) * 31;
            FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason = this.failureReason;
            int iHashCode2 = (iHashCode + (fetchRouteAssignmentFailureReason == null ? 0 : fetchRouteAssignmentFailureReason.hashCode())) * 31;
            String str = this.rawFailureReason;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public final boolean isValid() {
            return this.isValid;
        }

        public String toString() {
            boolean z2 = this.isValid;
            FetchRouteAssignmentFailureReason fetchRouteAssignmentFailureReason = this.failureReason;
            String str = this.rawFailureReason;
            StringBuilder sb = new StringBuilder("RouteProcessed(isValid=");
            sb.append(z2);
            sb.append(", failureReason=");
            sb.append(fetchRouteAssignmentFailureReason);
            sb.append(", rawFailureReason=");
            return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: FetchRouteAssignmentInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent$WrongCodeScanned;", "Lcom/amazon/rabbit/android/forwardnode/presentation/routeassignment/FetchRouteAssignmentEvent;", "<init>", "()V", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WrongCodeScanned extends FetchRouteAssignmentEvent {
        public static final WrongCodeScanned INSTANCE = new WrongCodeScanned();

        private WrongCodeScanned() {
            super(null);
        }
    }

    private FetchRouteAssignmentEvent() {
    }

    public /* synthetic */ FetchRouteAssignmentEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
