package com.amazon.rabbit.android.shared.takephoto;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.amazon.rabbit.android.data.sync.DataLifecycleEventObserver;
import com.amazon.rabbit.android.data.sync.MemoryPressureEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TorchPreferenceStore.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0004H&R\u0018\u0010\u0003\u001a\u00020\u0004X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/shared/takephoto/TorchPreference;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/amazon/rabbit/android/data/sync/DataLifecycleEventObserver;", "isTorchPreferredOn", "", "()Z", "setTorchPreferredOn", "(Z)V", "onCameraReleasing", "", "torchOn", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TorchPreference extends DefaultLifecycleObserver, DataLifecycleEventObserver {

    /* JADX INFO: compiled from: TorchPreferenceStore.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onAppInitialized(TorchPreference torchPreference) {
            TorchPreference.super.onAppInitialized();
        }

        @Deprecated
        public static void onClearCache(TorchPreference torchPreference) {
            TorchPreference.super.onClearCache();
        }

        @Deprecated
        public static void onCreate(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onCreate(owner);
        }

        @Deprecated
        public static void onDeregister(TorchPreference torchPreference) {
            TorchPreference.super.onDeregister();
        }

        @Deprecated
        public static void onDestroy(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onDestroy(owner);
        }

        @Deprecated
        public static void onLogin(TorchPreference torchPreference) {
            TorchPreference.super.onLogin();
        }

        @Deprecated
        public static void onLogout(TorchPreference torchPreference) {
            TorchPreference.super.onLogout();
        }

        @Deprecated
        public static void onMemoryPressure(TorchPreference torchPreference, MemoryPressureEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            TorchPreference.super.onMemoryPressure(event);
        }

        @Deprecated
        public static void onOffDuty(TorchPreference torchPreference) {
            TorchPreference.super.onOffDuty();
        }

        @Deprecated
        public static void onOnDuty(TorchPreference torchPreference) {
            TorchPreference.super.onOnDuty();
        }

        @Deprecated
        public static void onPause(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onPause(owner);
        }

        @Deprecated
        public static void onResume(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onResume(owner);
        }

        @Deprecated
        public static void onStart(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onStart(owner);
        }

        @Deprecated
        public static void onStop(TorchPreference torchPreference, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            TorchPreference.super.onStop(owner);
        }

        @Deprecated
        public static void onSwitchDevices(TorchPreference torchPreference) {
            TorchPreference.super.onSwitchDevices();
        }

        @Deprecated
        public static void onTransporterIdChange(TorchPreference torchPreference) {
            TorchPreference.super.onTransporterIdChange();
        }

        @Deprecated
        public static void onUserInactive(TorchPreference torchPreference) {
            TorchPreference.super.onUserInactive();
        }

        @Deprecated
        public static void onWipe(TorchPreference torchPreference) {
            TorchPreference.super.onWipe();
        }
    }

    static /* synthetic */ void onCameraReleasing$default(TorchPreference torchPreference, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCameraReleasing");
        }
        if ((i2 & 1) != 0) {
            z2 = true;
        }
        torchPreference.onCameraReleasing(z2);
    }

    boolean isTorchPreferredOn();

    void onCameraReleasing(boolean torchOn);

    void setTorchPreferredOn(boolean z2);
}
