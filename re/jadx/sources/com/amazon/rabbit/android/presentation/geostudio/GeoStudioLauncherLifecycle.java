package com.amazon.rabbit.android.presentation.geostudio;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geostudio.sdk.LaunchError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeoStudioLauncherLifecycle.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0004J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048\u0000@BX\u0081\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/geostudio/GeoStudioLauncherLifecycle;", "", "showOfflineModal", "Lkotlin/Function0;", "", "finishActivity", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "value", "errorModalShown", "getErrorModalShown$app_StandaloneDefaultPermProdRelease$annotations", "()V", "getErrorModalShown$app_StandaloneDefaultPermProdRelease", "()Z", "handleLaunchError", "error", "Lcom/amazon/geostudio/sdk/LaunchError;", "isErrorModalShowing", "onCreateAction", "Lcom/amazon/rabbit/android/presentation/geostudio/OnCreateAction;", "isRestore", "offlineModalAttached", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoStudioLauncherLifecycle {
    public static final int $stable = 8;
    private boolean errorModalShown;
    private final Function0<Unit> finishActivity;
    private final Function0<Boolean> showOfflineModal;

    public GeoStudioLauncherLifecycle(Function0<Boolean> showOfflineModal, Function0<Unit> finishActivity) {
        Intrinsics.checkNotNullParameter(showOfflineModal, "showOfflineModal");
        Intrinsics.checkNotNullParameter(finishActivity, "finishActivity");
        this.showOfflineModal = showOfflineModal;
        this.finishActivity = finishActivity;
    }

    @VisibleForTesting
    public static /* synthetic */ void getErrorModalShown$app_StandaloneDefaultPermProdRelease$annotations() {
    }

    /* JADX INFO: renamed from: getErrorModalShown$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final boolean getErrorModalShown() {
        return this.errorModalShown;
    }

    public final void handleLaunchError(LaunchError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (Intrinsics.areEqual(error, LaunchError.NoNetwork.INSTANCE) || (error instanceof LaunchError.WebViewLoadFailed)) {
            boolean zBooleanValue = this.showOfflineModal.invoke().booleanValue();
            this.errorModalShown = zBooleanValue;
            if (zBooleanValue) {
                return;
            }
            this.finishActivity.invoke();
            return;
        }
        if (!Intrinsics.areEqual(error, LaunchError.WebViewRendererCrashed.INSTANCE) && !(error instanceof LaunchError.TwaLaunchFailed) && !(error instanceof LaunchError.Unexpected)) {
            throw new NoWhenBranchMatchedException();
        }
        this.finishActivity.invoke();
    }

    public final boolean isErrorModalShowing() {
        return this.errorModalShown;
    }

    public final OnCreateAction onCreateAction(boolean isRestore, boolean offlineModalAttached) {
        if (isRestore) {
            return offlineModalAttached ? OnCreateAction.PreserveRestoredModal : OnCreateAction.FinishBlank;
        }
        return OnCreateAction.LaunchFresh;
    }
}
