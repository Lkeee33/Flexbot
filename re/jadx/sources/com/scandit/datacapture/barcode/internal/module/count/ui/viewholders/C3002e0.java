package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import com.scandit.datacapture.core.internal.module.ui.hint.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3002e0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f4850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.ui.b f4851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z1 f4853f;

    public C3002e0(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4848a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        BarcodeCountViewDefaults.getExitButtonContentDescription();
        this.f4850c = b0.f4840a;
        this.f4852e = BarcodeCountViewDefaults.getNextButtonText();
        this.f4853f = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(C3002e0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4850c.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4851d;
        if (bVar != null) {
            bVar.setVisibility(!this.f4849b ? 4 : 0);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar2 = this.f4851d;
        if (bVar2 == null) {
            return;
        }
        bVar2.setLayoutParams(c());
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4853f.b(this.f4851d, new l(this, 1));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4853f.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4848a;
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
