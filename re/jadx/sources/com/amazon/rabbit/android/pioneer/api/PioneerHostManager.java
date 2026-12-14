package com.amazon.rabbit.android.pioneer.api;

import android.app.Activity;
import com.amazon.rabbit.android.presentation.reactnative.SandboxScenarioBroadcastReceiver;
import com.amazon.rabbit.android.presentation.reactnative.host.RnHostStateProvider;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import kotlin.Metadata;

/* JADX INFO: compiled from: PioneerHostManager.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J$\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/pioneer/api/PioneerHostManager;", "Lcom/amazon/rabbit/android/presentation/reactnative/host/RnHostStateProvider;", "isRnResumed", "", "()Z", "hasActiveSurface", "getHasActiveSurface", "warm", "", "requestPrewarm", "dropWarmHost", "dropWarmHostIfUnopened", "reason", "", "onHostResume", "activity", "Landroid/app/Activity;", "backHandler", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", SandboxScenarioBroadcastReceiver.EXTRA_MODULE, "onHostPause", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PioneerHostManager extends RnHostStateProvider {

    /* JADX INFO: compiled from: PioneerHostManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void onHostResume$default(PioneerHostManager pioneerHostManager, Activity activity, DefaultHardwareBackBtnHandler defaultHardwareBackBtnHandler, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onHostResume");
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        pioneerHostManager.onHostResume(activity, defaultHardwareBackBtnHandler, str);
    }

    void dropWarmHost();

    boolean dropWarmHostIfUnopened(String reason);

    boolean getHasActiveSurface();

    boolean isRnResumed();

    void onHostPause(Activity activity);

    void onHostResume(Activity activity, DefaultHardwareBackBtnHandler backHandler, String module);

    void requestPrewarm();

    void warm();
}
