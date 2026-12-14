package com.amazon.rabbit.returns.business.revy.ftux;

import android.content.Context;
import com.amazon.rabbit.returns.business.revy.metrics.RevyAdolMetricsKeys;
import com.swmansion.rnscreens.gamma.stack.screen.event.StackScreenDismissEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RevyADOLFtuxController.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/ftux/RevyADOLFtuxModalPresenter;", "", "present", "", "context", "Landroid/content/Context;", StackScreenDismissEvent.EVENT_REGISTRATION_NAME, "Lkotlin/Function1;", "Lcom/amazon/rabbit/returns/business/revy/metrics/RevyAdolMetricsKeys$DismissalChoice;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RevyADOLFtuxModalPresenter {
    void present(Context context, Function1<? super RevyAdolMetricsKeys.DismissalChoice, Unit> onDismiss);
}
