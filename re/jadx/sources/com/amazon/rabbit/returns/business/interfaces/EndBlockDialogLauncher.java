package com.amazon.rabbit.returns.business.interfaces;

import android.app.Activity;
import com.swmansion.rnscreens.gamma.stack.screen.event.StackScreenDismissEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: EndBlockDialogLauncher.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/interfaces/EndBlockDialogLauncher;", "", "showEndBlockConfirmationDialog", "", "activity", "Landroid/app/Activity;", StackScreenDismissEvent.EVENT_REGISTRATION_NAME, "Lkotlin/Function0;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EndBlockDialogLauncher {
    void showEndBlockConfirmationDialog(Activity activity, Function0<Unit> onDismiss);
}
