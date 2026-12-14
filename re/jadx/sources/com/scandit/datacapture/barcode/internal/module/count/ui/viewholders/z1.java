package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.amazon.rabbit.android.eventbus.base.MetricsEventBus$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f4975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f4976b;

    public z1(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4975a = container;
        this.f4976b = new Handler(Looper.getMainLooper());
    }

    public static final void a(Function1 action, z1 this$0) {
        Intrinsics.checkNotNullParameter(action, "$action");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        action.invoke(this$0.f4975a);
    }

    public final void a(View view, Function0 destructor) {
        Intrinsics.checkNotNullParameter(destructor, "destructor");
        if (view != null) {
            this.f4975a.removeView(view);
            destructor.invoke();
        }
    }

    public final void a(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f4976b.post(new MetricsEventBus$$ExternalSyntheticLambda0(action, this));
    }

    public final void b(View view, Function0 creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        ViewGroup viewGroup = this.f4975a;
        if (view == null) {
            View view2 = (View) creator.invoke();
            if (view2 != null) {
                viewGroup.addView(view2);
                return;
            }
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
        }
        viewGroup.addView(view);
    }
}
