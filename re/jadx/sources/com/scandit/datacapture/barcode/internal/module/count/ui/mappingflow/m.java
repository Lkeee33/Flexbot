package com.scandit.datacapture.barcode.internal.module.count.ui.mappingflow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.scandit.datacapture.barcode.R$id;
import com.scandit.datacapture.barcode.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class m extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f4617c = LazyKt.lazy(l.f4616a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f4618d = LazyKt.lazy(k.f4615a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4620b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setBackgroundColor(Integer.MIN_VALUE);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.sc_barcode_count_grid_step_back_guidance, (ViewGroup) this, false);
        addView(viewInflate, new FrameLayout.LayoutParams(((Number) f4617c.getValue()).intValue(), ((Number) f4618d.getValue()).intValue()));
        this.f4619a = viewInflate;
        this.f4620b = (TextView) findViewById(R$id.sc_textview);
    }
}
