package com.scandit.datacapture.barcode.internal.module.count.ui;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class k extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4583c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        j jVar = new j(context, null, 0);
        jVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.f4581a = jVar;
        addView(jVar);
        TextView textView = new TextView(context, null, 0);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        b.a(textView);
        this.f4582b = textView;
        addView(textView);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4583c) {
            j.a(this.f4581a);
        }
    }
}
