package com.amazon.rabbit.android.presentation.core;

import android.app.Activity;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProgressOverlayHost.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0002¨\u0006\u0005"}, d2 = {"hideProgressOverlayIfHosted", "", "Landroid/app/Activity;", "isProgressOverlayActiveIfHosted", "", "app_StandaloneDefaultPermProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ProgressOverlayHostKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void hideProgressOverlayIfHosted(Activity activity) {
        ProgressOverlayHost progressOverlayHost = activity instanceof ProgressOverlayHost ? (ProgressOverlayHost) activity : null;
        if (progressOverlayHost != null) {
            progressOverlayHost.hideProgressOverlay();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean isProgressOverlayActiveIfHosted(Activity activity) {
        ProgressOverlayHost progressOverlayHost = activity instanceof ProgressOverlayHost ? (ProgressOverlayHost) activity : null;
        return progressOverlayHost != null && progressOverlayHost.isProgressOverlayActive();
    }
}
