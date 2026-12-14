package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class t0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f4938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.ui.b f4939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1 f4941g;

    public t0(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4935a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        BarcodeCountViewDefaults.getExitButtonContentDescription();
        this.f4938d = C3016q0.f4926a;
        this.f4940f = BarcodeCountViewDefaults.getRestartButtonText();
        this.f4941g = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(t0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4938d.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4939e;
        if (bVar != null) {
            bVar.setVisibility(!this.f4936b ? 4 : 0);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar2 = this.f4939e;
        if (bVar2 != null) {
            bVar2.setEnabled(this.f4937c);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar3 = this.f4939e;
        if (bVar3 == null) {
            return;
        }
        bVar3.setLayoutParams(c());
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4941g.b(this.f4939e, new C3013o0(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4941g.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4935a;
        if (zA) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC2998b.f4829a, AbstractC2998b.f4830b);
            layoutParams.addRule(11);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = hVar.f();
            layoutParams.setMarginEnd(hVar.a());
            return layoutParams;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(AbstractC2998b.f4829a, AbstractC2998b.f4830b);
        layoutParams2.addRule(9);
        layoutParams2.addRule(12);
        layoutParams2.setMarginStart(hVar.f());
        layoutParams2.bottomMargin = hVar.a();
        return layoutParams2;
    }
}
