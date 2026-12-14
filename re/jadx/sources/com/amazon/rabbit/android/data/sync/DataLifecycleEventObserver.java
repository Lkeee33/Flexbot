package com.amazon.rabbit.android.data.sync;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataLifecycleEventObserver.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventObserver;", "", "onAppInitialized", "", "onTransporterIdChange", "onLogin", "onOnDuty", "onOffDuty", "onWipe", "onClearCache", "onSwitchDevices", "onUserInactive", "onDeregister", "onLogout", "onMemoryPressure", "event", "Lcom/amazon/rabbit/android/data/sync/MemoryPressureEvent;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DataLifecycleEventObserver {

    /* JADX INFO: compiled from: DataLifecycleEventObserver.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onAppInitialized(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onAppInitialized();
        }

        @Deprecated
        public static void onClearCache(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onClearCache();
        }

        @Deprecated
        public static void onDeregister(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onDeregister();
        }

        @Deprecated
        public static void onLogin(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onLogin();
        }

        @Deprecated
        public static void onLogout(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onLogout();
        }

        @Deprecated
        public static void onMemoryPressure(DataLifecycleEventObserver dataLifecycleEventObserver, MemoryPressureEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            DataLifecycleEventObserver.super.onMemoryPressure(event);
        }

        @Deprecated
        public static void onOffDuty(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onOffDuty();
        }

        @Deprecated
        public static void onOnDuty(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onOnDuty();
        }

        @Deprecated
        public static void onSwitchDevices(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onSwitchDevices();
        }

        @Deprecated
        public static void onTransporterIdChange(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onTransporterIdChange();
        }

        @Deprecated
        public static void onUserInactive(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onUserInactive();
        }

        @Deprecated
        public static void onWipe(DataLifecycleEventObserver dataLifecycleEventObserver) {
            DataLifecycleEventObserver.super.onWipe();
        }
    }

    default void onAppInitialized() {
    }

    default void onClearCache() {
    }

    default void onDeregister() {
    }

    default void onLogin() {
    }

    default void onLogout() {
    }

    default void onMemoryPressure(MemoryPressureEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    default void onOffDuty() {
    }

    default void onOnDuty() {
    }

    default void onSwitchDevices() {
    }

    default void onTransporterIdChange() {
    }

    default void onUserInactive() {
    }

    default void onWipe() {
    }
}
