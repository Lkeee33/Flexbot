package com.scandit.datacapture.barcode.internal.module.ui.popover;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.ui.popover.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3070g extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f5568d = LazyKt.lazy(C3065a.f5563a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f5569e = LazyKt.lazy(C3066b.f5564a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f5570f = LazyKt.lazy(C3067c.f5565a);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f5571g = LazyKt.lazy(C3069e.f5567a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy f5572h = LazyKt.lazy(C3068d.f5566a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f5573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f5574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f5575c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3070g(Context context, k onClick) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.f5573a = onClick;
        ImageView imageView = new ImageView(context);
        this.f5574b = imageView;
        TextView textView = new TextView(context);
        this.f5575c = textView;
        setOrientation(1);
        setGravity(16);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(1);
        Lazy lazy = f5569e;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue());
        layoutParams.gravity = 1;
        Unit unit = Unit.INSTANCE;
        addView(imageView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = ((Number) f5570f.getValue()).intValue();
        Lazy lazy2 = f5572h;
        layoutParams2.setMarginStart(((Number) lazy2.getValue()).intValue());
        layoutParams2.setMarginEnd(((Number) lazy2.getValue()).intValue());
        addView(textView, layoutParams2);
    }

    public static final void a(C3070g this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f5573a.invoke();
    }

    @Override // android.view.View
    public final void setEnabled(boolean z2) {
        super.setEnabled(z2);
        setAlpha(z2 ? 1.0f : 0.3f);
    }
}
