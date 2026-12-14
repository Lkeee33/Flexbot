package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes19.dex */
public final class C3009l0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lambda f4893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.ui.b f4894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f4895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z1 f4896f;

    public C3009l0(h layoutHelper, RelativeLayout container) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(container, "container");
        this.f4891a = layoutHelper;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        BarcodeCountViewDefaults.getExitButtonContentDescription();
        this.f4893c = C3006i0.f4884a;
        this.f4895e = BarcodeCountViewDefaults.getRedoScanButtonText();
        this.f4896f = new z1(container);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static final void a(C3009l0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4893c.invoke();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.ui.b bVar = this.f4894d;
        if (bVar != null) {
            bVar.setVisibility(!this.f4892b ? 4 : 0);
        }
        com.scandit.datacapture.barcode.internal.module.ui.b bVar2 = this.f4894d;
        if (bVar2 == null) {
            return;
        }
        bVar2.setLayoutParams(c());
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4896f.b(this.f4894d, new C3004h0(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4896f.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4891a;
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
