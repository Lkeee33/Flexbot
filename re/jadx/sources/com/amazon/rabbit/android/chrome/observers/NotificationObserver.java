package com.amazon.rabbit.android.chrome.observers;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.chrome.ChromeBaseActivity;
import com.amazon.rabbit.chrome.contracts.ChromeNotificationManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationObserver.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/chrome/observers/NotificationObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "chromeNotificationManager", "Lcom/amazon/rabbit/chrome/contracts/ChromeNotificationManager;", "<init>", "(Lcom/amazon/rabbit/chrome/contracts/ChromeNotificationManager;)V", "onStart", "", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER, "Landroidx/lifecycle/LifecycleOwner;", "onPause", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotificationObserver implements DefaultLifecycleObserver {
    private final ChromeNotificationManager chromeNotificationManager;

    @Inject
    public NotificationObserver(ChromeNotificationManager chromeNotificationManager) {
        Intrinsics.checkNotNullParameter(chromeNotificationManager, "chromeNotificationManager");
        this.chromeNotificationManager = chromeNotificationManager;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ChromeBaseActivity chromeBaseActivity = owner instanceof ChromeBaseActivity ? (ChromeBaseActivity) owner : null;
        if (chromeBaseActivity == null) {
            return;
        }
        this.chromeNotificationManager.hideGlobalNotifications(chromeBaseActivity, false);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ChromeBaseActivity chromeBaseActivity = owner instanceof ChromeBaseActivity ? (ChromeBaseActivity) owner : null;
        if (chromeBaseActivity == null) {
            return;
        }
        this.chromeNotificationManager.removeTelephonyPinNotification(chromeBaseActivity);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }
}
