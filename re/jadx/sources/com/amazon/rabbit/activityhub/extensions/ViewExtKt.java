package com.amazon.rabbit.activityhub.extensions;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewExt.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"getActivity", "Landroid/app/Activity;", "Landroid/view/View;", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewExtKt {
    public static final Activity getActivity(View view) {
        for (Context context = view != null ? view.getContext() : null; context != null && (context instanceof ContextWrapper); context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
