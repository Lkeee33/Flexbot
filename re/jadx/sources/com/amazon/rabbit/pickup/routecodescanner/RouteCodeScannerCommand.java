package com.amazon.rabbit.pickup.routecodescanner;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "", "<init>", "()V", "StartRouteOverview", "StartHomeScreen", "NoRouteAvailable", "StartWaitForStagingUpdateActivity", "PostFullScreenErrorAlert", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$NoRouteAvailable;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$PostFullScreenErrorAlert;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartHomeScreen;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartRouteOverview;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartWaitForStagingUpdateActivity;", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class RouteCodeScannerCommand {

    /* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$NoRouteAvailable;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NoRouteAvailable extends RouteCodeScannerCommand {
        public static final NoRouteAvailable INSTANCE = new NoRouteAvailable();

        private NoRouteAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$PostFullScreenErrorAlert;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "routeScanFailureType", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteScanFailureType;", "blockDuration", "", "<init>", "(Lcom/amazon/rabbit/pickup/routecodescanner/RouteScanFailureType;I)V", "getRouteScanFailureType", "()Lcom/amazon/rabbit/pickup/routecodescanner/RouteScanFailureType;", "getBlockDuration", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostFullScreenErrorAlert extends RouteCodeScannerCommand {
        private final int blockDuration;
        private final RouteScanFailureType routeScanFailureType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostFullScreenErrorAlert(RouteScanFailureType routeScanFailureType, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(routeScanFailureType, "routeScanFailureType");
            this.routeScanFailureType = routeScanFailureType;
            this.blockDuration = i2;
        }

        public static /* synthetic */ PostFullScreenErrorAlert copy$default(PostFullScreenErrorAlert postFullScreenErrorAlert, RouteScanFailureType routeScanFailureType, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                routeScanFailureType = postFullScreenErrorAlert.routeScanFailureType;
            }
            if ((i3 & 2) != 0) {
                i2 = postFullScreenErrorAlert.blockDuration;
            }
            return postFullScreenErrorAlert.copy(routeScanFailureType, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RouteScanFailureType getRouteScanFailureType() {
            return this.routeScanFailureType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBlockDuration() {
            return this.blockDuration;
        }

        public final PostFullScreenErrorAlert copy(RouteScanFailureType routeScanFailureType, int blockDuration) {
            Intrinsics.checkNotNullParameter(routeScanFailureType, "routeScanFailureType");
            return new PostFullScreenErrorAlert(routeScanFailureType, blockDuration);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PostFullScreenErrorAlert)) {
                return false;
            }
            PostFullScreenErrorAlert postFullScreenErrorAlert = (PostFullScreenErrorAlert) other;
            return this.routeScanFailureType == postFullScreenErrorAlert.routeScanFailureType && this.blockDuration == postFullScreenErrorAlert.blockDuration;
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
            return "PostFullScreenErrorAlert(routeScanFailureType=" + this.routeScanFailureType + ", blockDuration=" + this.blockDuration + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartHomeScreen;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartHomeScreen extends RouteCodeScannerCommand {
        public static final StartHomeScreen INSTANCE = new StartHomeScreen();

        private StartHomeScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartRouteOverview;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartRouteOverview extends RouteCodeScannerCommand {
        public static final StartRouteOverview INSTANCE = new StartRouteOverview();

        private StartRouteOverview() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: RouteCodeScannerInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand$StartWaitForStagingUpdateActivity;", "Lcom/amazon/rabbit/pickup/routecodescanner/RouteCodeScannerCommand;", "<init>", "()V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class StartWaitForStagingUpdateActivity extends RouteCodeScannerCommand {
        public static final StartWaitForStagingUpdateActivity INSTANCE = new StartWaitForStagingUpdateActivity();

        private StartWaitForStagingUpdateActivity() {
            super(null);
        }
    }

    private RouteCodeScannerCommand() {
    }

    public /* synthetic */ RouteCodeScannerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
