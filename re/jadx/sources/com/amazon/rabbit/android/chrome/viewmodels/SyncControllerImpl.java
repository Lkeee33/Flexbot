package com.amazon.rabbit.android.chrome.viewmodels;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.chrome.ChromeBaseActivity;
import com.amazon.rabbit.chrome.contracts.ChromeSyncFragmentFactory;
import com.amazon.rabbit.chrome.viewmodels.SyncController;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncControllerImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/chrome/viewmodels/SyncControllerImpl;", "Lcom/amazon/rabbit/chrome/viewmodels/SyncController;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "syncFragmentFactory", "Lcom/amazon/rabbit/chrome/contracts/ChromeSyncFragmentFactory;", "<init>", "(Lcom/amazon/rabbit/chrome/contracts/ChromeSyncFragmentFactory;)V", "activity", "Lcom/amazon/rabbit/chrome/ChromeBaseActivity;", "onCreate", "", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_OWNER, "Landroidx/lifecycle/LifecycleOwner;", "onDestroy", "performSync", "syncOperation", "", "retryOnFail", "", "removeSyncFragment", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SyncControllerImpl implements SyncController, DefaultLifecycleObserver {
    private ChromeBaseActivity activity;
    private final ChromeSyncFragmentFactory syncFragmentFactory;

    @Inject
    public SyncControllerImpl(ChromeSyncFragmentFactory syncFragmentFactory) {
        Intrinsics.checkNotNullParameter(syncFragmentFactory, "syncFragmentFactory");
        this.syncFragmentFactory = syncFragmentFactory;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.activity = owner instanceof ChromeBaseActivity ? (ChromeBaseActivity) owner : null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        removeSyncFragment();
        this.activity = null;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    @Override // com.amazon.rabbit.chrome.viewmodels.SyncController
    public void performSync(int syncOperation, boolean retryOnFail) {
        ChromeBaseActivity chromeBaseActivity = this.activity;
        if (chromeBaseActivity == null) {
            return;
        }
        String fragmentTag = this.syncFragmentFactory.getFragmentTag();
        if (chromeBaseActivity.getSupportFragmentManager().findFragmentByTag(fragmentTag) != null || chromeBaseActivity.isFinishing()) {
            return;
        }
        chromeBaseActivity.getSupportFragmentManager().beginTransaction().add(this.syncFragmentFactory.getContainerViewId(), this.syncFragmentFactory.create(syncOperation, retryOnFail), fragmentTag).commitAllowingStateLoss();
    }

    @Override // com.amazon.rabbit.chrome.viewmodels.SyncController
    public void removeSyncFragment() {
        ChromeBaseActivity chromeBaseActivity = this.activity;
        if (chromeBaseActivity == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = chromeBaseActivity.getSupportFragmentManager().findFragmentByTag(this.syncFragmentFactory.getFragmentTag());
        if (fragmentFindFragmentByTag == null) {
            return;
        }
        chromeBaseActivity.getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        chromeBaseActivity.getSupportFragmentManager().executePendingTransactions();
    }
}
