package com.scandit.datacapture.core.internal.module.ui.control;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.amazon.rds.bottomsheet.RDSBottomSheet$$ExternalSyntheticLambda5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class ToggleImageButton extends ImageButton {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Lazy f6785d = LazyKt.lazy(a.f6790a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Lazy f6786e = LazyKt.lazy(b.f6791a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f6787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Lambda f6788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f6789c;

    public ToggleImageButton(Context context) {
        Lazy lazy = f6785d;
        ViewGroup.LayoutParams initialParams = new ViewGroup.LayoutParams(((Number) lazy.getValue()).intValue(), ((Number) lazy.getValue()).intValue());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initialParams, "initialParams");
        super(context);
        setLayoutParams(initialParams);
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setBackground(new ColorDrawable(0));
        setPadding(0, 0, 0, 0);
        setOnClickListener(new RDSBottomSheet$$ExternalSyntheticLambda5(this, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(ToggleImageButton this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ?? r0 = this$0.f6789c;
        if (r0 != 0) {
            r0.invoke();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0 && !this.f6787a) {
            this.f6787a = true;
            ?? r0 = this.f6788b;
            if (r0 != 0) {
                r0.invoke();
            }
        } else if ((event.getAction() == 1 || event.getAction() == 3) && this.f6787a) {
            this.f6787a = false;
            ?? r1 = this.f6788b;
            if (r1 != 0) {
                r1.invoke();
            }
        }
        return super.onTouchEvent(event);
    }
}
