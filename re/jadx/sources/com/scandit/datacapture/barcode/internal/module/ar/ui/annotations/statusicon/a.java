package com.scandit.datacapture.barcode.internal.module.ar.ui.annotations.statusicon;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.scandit.datacapture.barcode.R$id;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f4113a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4114c;

    public a() {
        TextView textView = new TextView(null);
        ImageView iconView = new ImageView(null);
        Intrinsics.checkNotNullParameter(null, "context");
        Intrinsics.checkNotNullParameter(null, OptionalModuleUtils.BARCODE);
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        super(null);
        this.f4113a = textView;
        this.f4114c = true;
        setId(R$id.sc_ar_status_icon_text_container);
        setOrientation(0);
        setGravity(17);
        setElevation(((Number) l.f4125a.getValue()).floatValue());
        getResources();
        throw null;
    }

    public static final void a(a this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = this$0.f4113a.getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        this$0.f4113a.requestLayout();
    }
}
