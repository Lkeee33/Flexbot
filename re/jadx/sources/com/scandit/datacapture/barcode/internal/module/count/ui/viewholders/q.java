package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class q implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f4922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.count.ui.h f4923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f4924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1 f4925g;

    public q(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4919a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4920b = NativeBarcodeCountViewDefaults.shouldShowClearHighlightsButton();
        String strListButtonContentDescription = NativeBarcodeCountViewDefaults.listButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strListButtonContentDescription, "listButtonContentDescription(...)");
        this.f4921c = strListButtonContentDescription;
        this.f4922d = C3011n.f4900a;
        String strClearHighlightsButtonText = NativeBarcodeCountViewDefaults.clearHighlightsButtonText();
        Intrinsics.checkNotNullExpressionValue(strClearHighlightsButtonText, "clearHighlightsButtonText(...)");
        this.f4924f = strClearHighlightsButtonText;
        this.f4925g = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(q this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4922d.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.count.ui.h hVar;
        com.scandit.datacapture.barcode.internal.module.count.ui.h hVar2 = this.f4923e;
        if (hVar2 != null) {
            hVar2.setVisibility(this.f4920b ? 0 : 4);
        }
        boolean z2 = this.f4920b;
        z1 z1Var = this.f4925g;
        if (z2 && (hVar = this.f4923e) != null) {
            Context context = ((RelativeLayout) z1Var.f4975a).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            hVar.setRotation(com.scandit.datacapture.barcode.internal.module.extensions.b.a(context) ? 270.0f : 0.0f);
        }
        com.scandit.datacapture.barcode.internal.module.count.ui.h hVar3 = this.f4923e;
        if (hVar3 != null) {
            hVar3.setLayoutParams(c());
        }
        com.scandit.datacapture.barcode.internal.module.count.ui.h hVar4 = this.f4923e;
        if (hVar4 != null) {
            RelativeLayout.LayoutParams layoutParamsC = c();
            Context context2 = ((RelativeLayout) z1Var.f4975a).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            if (com.scandit.datacapture.barcode.internal.module.extensions.b.a(context2)) {
                layoutParamsC.setMarginEnd(layoutParamsC.getMarginEnd() - ((hVar4.getWidth() - hVar4.getHeight()) / 2));
            }
            hVar4.setLayoutParams(layoutParamsC);
        }
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4925g.b(this.f4923e, new C3010m(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4925g.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4919a;
        if (zA) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(15);
            layoutParams.addRule(21);
            layoutParams.setMarginEnd(hVar.i());
            return layoutParams;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = hVar.i();
        return layoutParams2;
    }
}
