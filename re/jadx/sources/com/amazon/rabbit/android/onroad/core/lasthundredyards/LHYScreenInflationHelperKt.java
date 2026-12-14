package com.amazon.rabbit.android.onroad.core.lasthundredyards;

import android.app.Activity;
import android.view.View;
import com.amazon.rabbit.android.ees.ExecutionEventsHelper$$ExternalSyntheticLambda6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LHYScreenInflationHelper.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b¨\u0006\t"}, d2 = {"runDeferrableInflation", "", "Landroid/app/Activity;", "defer", "", "container", "Landroid/view/View;", "block", "Lkotlin/Function0;", "RabbitAndroidOnRoadCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LHYScreenInflationHelperKt {
    public static final void runDeferrableInflation(Activity activity, boolean z2, View container, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!z2) {
            block.invoke();
        } else {
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            container.post(new ExecutionEventsHelper$$ExternalSyntheticLambda6(1, activity, block));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runDeferrableInflation$lambda$0(Activity activity, Function0 function0) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        function0.invoke();
    }
}
