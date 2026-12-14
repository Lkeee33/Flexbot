package com.kizitonwose.calendar.view.internal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class ExtensionsKt {
    public static final int NO_INDEX = -1;

    public static final View inflate(ViewGroup viewGroup, @LayoutRes int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, z2);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(context).inflate(la…tRes, this, attachToRoot)");
        return viewInflate;
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return inflate(viewGroup, i2, z2);
    }
}
