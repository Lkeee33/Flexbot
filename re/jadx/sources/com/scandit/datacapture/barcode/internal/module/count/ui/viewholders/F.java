package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.count.ui.overlay.r;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class F implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f4743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.ui.b f4744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z1 f4745e;

    public F(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4741a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4742b = NativeBarcodeCountViewDefaults.shouldShowListButton();
        Intrinsics.checkNotNullExpressionValue(NativeBarcodeCountViewDefaults.listButtonContentDescription(), "listButtonContentDescription(...)");
        this.f4743c = D.f4733a;
        this.f4745e = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(F this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4743c.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4744d;
        if (bVar != null) {
            bVar.setVisibility(!this.f4742b ? 4 : 0);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar2 = this.f4744d;
        if (bVar2 == null) {
            return;
        }
        bVar2.setLayoutParams(c());
    }

    public final void a(int i2, Function0 function0) {
        Unit unit;
        synchronized (this) {
            try {
                com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4744d;
                if (bVar == null || i2 != bVar.f5497a) {
                    if (bVar != null) {
                        this.f4745e.a(new E(this, i2, function0));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        function0.invoke();
                    }
                } else {
                    function0.invoke();
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4745e.b(this.f4744d, new r(this, 1));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4745e.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4741a;
        if (zA) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC2998b.f4829a, -2);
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
