package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4587a;

    public m(n nVar) {
        this.f4587a = nVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        n nVar = this.f4587a;
        if (nVar.f4639a == l.FLOATING) {
            view.setOnTouchListener(nVar.f4640b);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f4587a.f4639a == l.FLOATING) {
            view.setOnTouchListener(null);
        }
    }
}
