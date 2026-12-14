package com.scandit.datacapture.barcode.internal.module.ui.viewpositioner;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f5596e = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f5597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lambda f5598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f5599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewGroup f5600d;

    /* JADX WARN: Multi-variable type inference failed */
    public f(d positioner, Function1 factory) {
        Intrinsics.checkNotNullParameter(positioner, "positioner");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.f5597a = positioner;
        this.f5598b = (Lambda) factory;
    }

    public final ViewGroup a() {
        ViewGroup viewGroup = this.f5600d;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parent");
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public final void a(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view = (View) this.f5598b.invoke(context);
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f5599c = view;
        parent.addView(b());
        Intrinsics.checkNotNullParameter(parent, "<set-?>");
        this.f5600d = parent;
        this.f5597a.a(b(), a());
    }

    public final View b() {
        View view = this.f5599c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }
}
