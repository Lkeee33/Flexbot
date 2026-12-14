package com.amazon.flex.scheduling.offers.utils;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityExt.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"hasValidState", "", "Landroid/app/Activity;", "logError", "Lkotlin/Function0;", "", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ActivityExtKt {
    public static final boolean hasValidState(Activity activity, Function0<Unit> logError) {
        Intrinsics.checkNotNullParameter(logError, "logError");
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return true;
        }
        logError.invoke();
        return false;
    }
}
