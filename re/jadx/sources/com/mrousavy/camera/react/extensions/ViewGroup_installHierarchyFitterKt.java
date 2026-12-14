package com.mrousavy.camera.react.extensions;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewGroup+installHierarchyFitter.kt */
/* JADX INFO: loaded from: classes17.dex */
public final class ViewGroup_installHierarchyFitterKt {
    public static final void installHierarchyFitter(final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        viewGroup.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.mrousavy.camera.react.extensions.ViewGroup_installHierarchyFitterKt.installHierarchyFitter.1
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewAdded(View view, View view2) {
                if (view != null) {
                    ViewGroup viewGroup2 = viewGroup;
                    view.measure(View.MeasureSpec.makeMeasureSpec(viewGroup2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(viewGroup2.getMeasuredHeight(), 1073741824));
                }
                if (view != null) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewRemoved(View view, View view2) {
            }
        });
    }
}
