package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3023x implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f4960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.ui.b f4961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1 f4964g;

    public C3023x(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4958a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4959b = NativeBarcodeCountViewDefaults.shouldShowExitButton();
        BarcodeCountViewDefaults.getExitButtonContentDescription();
        this.f4960c = C3018u.f4942a;
        String strExitButtonText = NativeBarcodeCountViewDefaults.exitButtonText();
        Intrinsics.checkNotNullExpressionValue(strExitButtonText, "exitButtonText(...)");
        this.f4962e = strExitButtonText;
        this.f4963f = true;
        this.f4964g = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(C3023x this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4960c.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4961d;
        if (bVar != null) {
            bVar.setVisibility(!this.f4959b ? 4 : 0);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar2 = this.f4961d;
        if (bVar2 != null) {
            bVar2.setLayoutParams(c());
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar3 = this.f4961d;
        if (bVar3 == null) {
            return;
        }
        bVar3.a(this.f4963f);
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4964g.b(this.f4961d, new t(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4964g.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4958a;
        if (zA) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC2998b.f4829a, AbstractC2998b.f4830b);
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = hVar.f();
            layoutParams.setMarginEnd(hVar.a());
            return layoutParams;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(AbstractC2998b.f4829a, AbstractC2998b.f4830b);
        layoutParams2.addRule(11);
        layoutParams2.addRule(12);
        layoutParams2.setMarginEnd(hVar.f());
        layoutParams2.bottomMargin = hVar.a();
        return layoutParams2;
    }
}
