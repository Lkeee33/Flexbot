package com.amazon.rabbit.chrome.viewmodels;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncController.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/chrome/viewmodels/SyncController;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "performSync", "", "syncOperation", "", "retryOnFail", "", "removeSyncFragment", "RabbitAndroidChrome-Public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SyncController extends DefaultLifecycleObserver {

    /* JADX INFO: compiled from: SyncController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onCreate(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onCreate(owner);
        }

        @Deprecated
        public static void onDestroy(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onDestroy(owner);
        }

        @Deprecated
        public static void onPause(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onPause(owner);
        }

        @Deprecated
        public static void onResume(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onResume(owner);
        }

        @Deprecated
        public static void onStart(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onStart(owner);
        }

        @Deprecated
        public static void onStop(SyncController syncController, LifecycleOwner owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            SyncController.super.onStop(owner);
        }
    }

    static /* synthetic */ void performSync$default(SyncController syncController, int i2, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performSync");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        syncController.performSync(i2, z2);
    }

    void performSync(int syncOperation, boolean retryOnFail);

    void removeSyncFragment();
}
