package com.amazon.bivis.middleware.ble;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor;", "", "start", "", "stop", "batteryOptimization", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "getBatteryOptimization", "()Lkotlinx/coroutines/flow/StateFlow;", "BatteryOptimization", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BatteryOptimizationMonitor {

    /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u00020\u0005H\u0096\u0080\u0004\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "", "<init>", "()V", "toString", "", "PowerSaveOnAndBatteryOptimizationsIgnored", "PowerSaveOnAndBatteryOptimizationsEnforced", "PowerSaveOffAndBatteryOptimizationsIgnored", "PowerSaveOffAndBatteryOptimizationsEnforced", "Unknown", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOffAndBatteryOptimizationsEnforced;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOffAndBatteryOptimizationsIgnored;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOnAndBatteryOptimizationsEnforced;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOnAndBatteryOptimizationsIgnored;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$Unknown;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class BatteryOptimization {

        /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOffAndBatteryOptimizationsEnforced;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PowerSaveOffAndBatteryOptimizationsEnforced extends BatteryOptimization {
            public static final PowerSaveOffAndBatteryOptimizationsEnforced INSTANCE = new PowerSaveOffAndBatteryOptimizationsEnforced();

            private PowerSaveOffAndBatteryOptimizationsEnforced() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOffAndBatteryOptimizationsIgnored;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PowerSaveOffAndBatteryOptimizationsIgnored extends BatteryOptimization {
            public static final PowerSaveOffAndBatteryOptimizationsIgnored INSTANCE = new PowerSaveOffAndBatteryOptimizationsIgnored();

            private PowerSaveOffAndBatteryOptimizationsIgnored() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOnAndBatteryOptimizationsEnforced;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PowerSaveOnAndBatteryOptimizationsEnforced extends BatteryOptimization {
            public static final PowerSaveOnAndBatteryOptimizationsEnforced INSTANCE = new PowerSaveOnAndBatteryOptimizationsEnforced();

            private PowerSaveOnAndBatteryOptimizationsEnforced() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$PowerSaveOnAndBatteryOptimizationsIgnored;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class PowerSaveOnAndBatteryOptimizationsIgnored extends BatteryOptimization {
            public static final PowerSaveOnAndBatteryOptimizationsIgnored INSTANCE = new PowerSaveOnAndBatteryOptimizationsIgnored();

            private PowerSaveOnAndBatteryOptimizationsIgnored() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: BatteryOptimizationMonitor.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization$Unknown;", "Lcom/amazon/bivis/middleware/ble/BatteryOptimizationMonitor$BatteryOptimization;", "<init>", "()V", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Unknown extends BatteryOptimization {
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
                super(null);
            }
        }

        private BatteryOptimization() {
        }

        public /* synthetic */ BatteryOptimization(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    StateFlow<BatteryOptimization> getBatteryOptimization();

    void start();

    void stop();
}
