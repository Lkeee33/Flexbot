package com.withpersona.sdk2.inquiry.steps.ui.components;

import android.content.Context;
import android.view.LayoutInflater;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiComponentHelper.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class UiComponentHelper {
    public final Context context;
    public final LayoutInflater layoutInflater;
    public final LinkedList<Function0<Unit>> onLayoutListeners;

    public UiComponentHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.onLayoutListeners = new LinkedList<>();
    }

    public final void onLayout() {
        Iterator<Function0<Unit>> it = this.onLayoutListeners.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Function0<Unit> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.invoke();
        }
    }

    public final void registerOnLayoutListener(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.onLayoutListeners.add(cb);
    }
}
