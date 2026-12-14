package com.squareup.workflow1.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LayoutRunner.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class LayoutRunnerKt {
    public static /* synthetic */ void ViewBindingInflater$annotations() {
    }

    public static final LayoutInflater viewBindingLayoutInflater(Context context, ViewGroup viewGroup) {
        Context context2;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (viewGroup == null || (context2 = viewGroup.getContext()) == null) {
            context2 = context;
        }
        return LayoutInflater.from(context2).cloneInContext(context);
    }
}
