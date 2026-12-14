package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes19.dex */
public final class O0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f4789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.count.ui.o f4790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z1 f4791f;

    public O0(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4786a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4787b = NativeBarcodeCountViewDefaults.shouldShowExitButton();
        String strSingleScanButtonContentDescription = NativeBarcodeCountViewDefaults.singleScanButtonContentDescription();
        Intrinsics.checkNotNullExpressionValue(strSingleScanButtonContentDescription, "singleScanButtonContentDescription(...)");
        this.f4788c = strSingleScanButtonContentDescription;
        this.f4789d = N0.f4785a;
        this.f4791f = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(O0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4789d.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.count.ui.o oVar;
        com.scandit.datacapture.barcode.internal.module.count.ui.o oVar2 = this.f4790e;
        if (oVar2 != null) {
            oVar2.setVisibility(this.f4787b ? 0 : 4);
        }
        if (this.f4787b && (oVar = this.f4790e) != null) {
            oVar.setLayoutParams(c());
        }
        com.scandit.datacapture.barcode.internal.module.count.ui.o oVar3 = this.f4790e;
        if (oVar3 == null) {
            return;
        }
        oVar3.setLayoutParams(c());
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4791f.b(this.f4790e, new M0(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4791f.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4786a;
        if (zA) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(12);
            layoutParams.bottomMargin = hVar.g();
            layoutParams.addRule(21);
            layoutParams.setMarginEnd(hVar.i());
            return layoutParams;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(20);
        layoutParams2.setMarginStart(AbstractC2998b.f4832d);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = hVar.i();
        return layoutParams2;
    }
}
