package com.amazon.rabbit.android.presentation.arrivalscan;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.routeassignment.business.RouteData;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteScanViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "", "<init>", "()V", "ErrorNotificationViewState", "ErrorAlertStateViewState", "FinishViewState", "PickupBlockedViewState", "LoadingViewState", "GotoHomeState", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$ErrorAlertStateViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$ErrorNotificationViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$FinishViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$GotoHomeState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$LoadingViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$PickupBlockedViewState;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteScanViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$ErrorAlertStateViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "routeScanFailureType", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType;", "blockDuration", "", "<init>", "(Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType;I)V", "getRouteScanFailureType", "()Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanFailureType;", "getBlockDuration", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorAlertStateViewState extends RouteScanViewState {
        public static final int $stable = 0;
        private final int blockDuration;
        private final RouteScanFailureType routeScanFailureType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorAlertStateViewState(RouteScanFailureType routeScanFailureType, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(routeScanFailureType, "routeScanFailureType");
            this.routeScanFailureType = routeScanFailureType;
            this.blockDuration = i2;
        }

        public static /* synthetic */ ErrorAlertStateViewState copy$default(ErrorAlertStateViewState errorAlertStateViewState, RouteScanFailureType routeScanFailureType, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                routeScanFailureType = errorAlertStateViewState.routeScanFailureType;
            }
            if ((i3 & 2) != 0) {
                i2 = errorAlertStateViewState.blockDuration;
            }
            return errorAlertStateViewState.copy(routeScanFailureType, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteScanFailureType getRouteScanFailureType() {
            return this.routeScanFailureType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBlockDuration() {
            return this.blockDuration;
        }

        public final ErrorAlertStateViewState copy(RouteScanFailureType routeScanFailureType, int blockDuration) {
            Intrinsics.checkNotNullParameter(routeScanFailureType, "routeScanFailureType");
            return new ErrorAlertStateViewState(routeScanFailureType, blockDuration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorAlertStateViewState)) {
                return false;
            }
            ErrorAlertStateViewState errorAlertStateViewState = (ErrorAlertStateViewState) other;
            return this.routeScanFailureType == errorAlertStateViewState.routeScanFailureType && this.blockDuration == errorAlertStateViewState.blockDuration;
        }

        public final int getBlockDuration() {
            return this.blockDuration;
        }

        public final RouteScanFailureType getRouteScanFailureType() {
            return this.routeScanFailureType;
        }

        public int hashCode() {
            return Integer.hashCode(this.blockDuration) + (this.routeScanFailureType.hashCode() * 31);
        }

        public String toString() {
            return "ErrorAlertStateViewState(routeScanFailureType=" + this.routeScanFailureType + ", blockDuration=" + this.blockDuration + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$ErrorNotificationViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "errorMsg", "", "<init>", "(Ljava/lang/String;)V", "getErrorMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ErrorNotificationViewState extends RouteScanViewState {
        public static final int $stable = 0;
        private final String errorMsg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorNotificationViewState(String errorMsg) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.errorMsg = errorMsg;
        }

        public static /* synthetic */ ErrorNotificationViewState copy$default(ErrorNotificationViewState errorNotificationViewState, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = errorNotificationViewState.errorMsg;
            }
            return errorNotificationViewState.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public final ErrorNotificationViewState copy(String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            return new ErrorNotificationViewState(errorMsg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorNotificationViewState) && Intrinsics.areEqual(this.errorMsg, ((ErrorNotificationViewState) other).errorMsg);
        }

        public final String getErrorMsg() {
            return this.errorMsg;
        }

        public int hashCode() {
            return this.errorMsg.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("ErrorNotificationViewState(errorMsg=", this.errorMsg, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$FinishViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "routeData", "Lcom/amazon/rabbit/routeassignment/business/RouteData;", "<init>", "(Lcom/amazon/rabbit/routeassignment/business/RouteData;)V", "getRouteData", "()Lcom/amazon/rabbit/routeassignment/business/RouteData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishViewState extends RouteScanViewState {
        public static final int $stable = RouteData.$stable;
        private final RouteData routeData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishViewState(RouteData routeData) {
            super(null);
            Intrinsics.checkNotNullParameter(routeData, "routeData");
            this.routeData = routeData;
        }

        public static /* synthetic */ FinishViewState copy$default(FinishViewState finishViewState, RouteData routeData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                routeData = finishViewState.routeData;
            }
            return finishViewState.copy(routeData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteData getRouteData() {
            return this.routeData;
        }

        public final FinishViewState copy(RouteData routeData) {
            Intrinsics.checkNotNullParameter(routeData, "routeData");
            return new FinishViewState(routeData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FinishViewState) && Intrinsics.areEqual(this.routeData, ((FinishViewState) other).routeData);
        }

        public final RouteData getRouteData() {
            return this.routeData;
        }

        public int hashCode() {
            return this.routeData.hashCode();
        }

        public String toString() {
            return "FinishViewState(routeData=" + this.routeData + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$GotoHomeState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GotoHomeState extends RouteScanViewState {
        public static final int $stable = 0;
        public static final GotoHomeState INSTANCE = new GotoHomeState();

        private GotoHomeState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$LoadingViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LoadingViewState extends RouteScanViewState {
        public static final int $stable = 0;
        public static final LoadingViewState INSTANCE = new LoadingViewState();

        private LoadingViewState() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteScanViewModel.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState$PickupBlockedViewState;", "Lcom/amazon/rabbit/android/presentation/arrivalscan/RouteScanViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PickupBlockedViewState extends RouteScanViewState {
        public static final int $stable = 0;
        public static final PickupBlockedViewState INSTANCE = new PickupBlockedViewState();

        private PickupBlockedViewState() {
            super(null);
        }
    }

    private RouteScanViewState() {
    }

    public /* synthetic */ RouteScanViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
