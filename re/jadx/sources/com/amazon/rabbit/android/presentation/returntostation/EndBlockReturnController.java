package com.amazon.rabbit.android.presentation.returntostation;

import android.app.Activity;
import com.swmansion.rnscreens.gamma.stack.screen.event.StackScreenDismissEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: EndBlockReturnController.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/returntostation/EndBlockReturnController;", "", "isRevyBackhaulEndBlockEnabled", "", "showEndBlockConfirmationDialog", "", "activity", "Landroid/app/Activity;", "onContactDriverSupport", "Ljava/lang/Runnable;", StackScreenDismissEvent.EVENT_REGISTRATION_NAME, "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndBlockReturnController {
    boolean isRevyBackhaulEndBlockEnabled();

    void showEndBlockConfirmationDialog(Activity activity, Runnable onContactDriverSupport, Runnable onDismiss);
}
