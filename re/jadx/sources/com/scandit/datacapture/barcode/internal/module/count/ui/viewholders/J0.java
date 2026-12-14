package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountView$$ExternalSyntheticLambda1;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.utils.ObjectOverlayUtilsKt;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX INFO: loaded from: classes19.dex */
public final class J0 implements InterfaceC3024x0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4762m = PixelExtensionsKt.pxFromDp$default(112, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f4764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Lambda f4767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z1 f4768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z1 f4769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.count.ui.n f4770h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.count.ui.n f4771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Boolean f4772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f4774l;

    public J0(h layoutHelper, RelativeLayout shutterButtonContainer, FrameLayout floatingShutterButtonContainer) {
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        Intrinsics.checkNotNullParameter(shutterButtonContainer, "shutterButtonContainer");
        Intrinsics.checkNotNullParameter(floatingShutterButtonContainer, "floatingShutterButtonContainer");
        this.f4763a = layoutHelper;
        this.f4764b = floatingShutterButtonContainer;
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4765c = NativeBarcodeCountViewDefaults.shouldShowShutterButton();
        this.f4766d = NativeBarcodeCountViewDefaults.shouldShowFloatingShutterButton();
        Intrinsics.checkNotNullExpressionValue(NativeBarcodeCountViewDefaults.shutterButtonContentDescription(), "shutterButtonContentDescription(...)");
        Intrinsics.checkNotNullExpressionValue(NativeBarcodeCountViewDefaults.floatingShutterButtonContentDescription(), "floatingShutterButtonContentDescription(...)");
        this.f4767e = D0.f4734a;
        this.f4768f = new z1(shutterButtonContainer);
        this.f4769g = new z1(floatingShutterButtonContainer);
        this.f4774l = LazyKt.lazy(new com.scandit.datacapture.barcode.count.ui.overlay.q(this, 1));
    }

    public static final float a(J0 j0) {
        return j0.f4763a.f4873b.getWidth() - f4762m;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void a(J0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4773k = false;
        this$0.f4767e.invoke(Boolean.TRUE);
    }

    public static final float b(J0 j0) {
        return (float) ((((double) j0.f4763a.f4873b.getHeight()) * 0.6d) - ((double) (f4762m / 2)));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    public static final void b(J0 this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4773k = false;
        this$0.f4767e.invoke(Boolean.FALSE);
    }

    public static final void c(J0 this$0) {
        com.scandit.datacapture.barcode.internal.module.count.ui.n nVar;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f4766d && (nVar = this$0.f4771i) != null) {
            this$0.a(ObjectOverlayUtilsKt.getSize(this$0.f4769g.f4975a));
            com.scandit.datacapture.barcode.internal.module.count.ui.a aVar = (com.scandit.datacapture.barcode.internal.module.count.ui.a) this$0.f4774l.getValue();
            if (aVar != null) {
                int i2 = aVar.f4260c;
                SharedPreferences sharedPreferences = aVar.f4262e;
                nVar.f4640b.f4568c = aVar;
                nVar.setX(RangesKt___RangesKt.coerceAtMost(sharedPreferences.getFloat("barcode-count-floating-shutter-x-location", aVar.f4258a), aVar.f4261d.getWidth() - i2));
                nVar.setY(RangesKt___RangesKt.coerceAtMost(sharedPreferences.getFloat("barcode-count-floating-shutter-y-location", aVar.f4259b), aVar.f4261d.getHeight() - i2));
            }
        }
        com.scandit.datacapture.barcode.internal.module.count.ui.n nVar2 = this$0.f4770h;
        if (nVar2 == null) {
            return;
        }
        nVar2.setLayoutParams(this$0.c());
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        com.scandit.datacapture.barcode.internal.module.count.ui.n nVar = this.f4770h;
        if (nVar != null) {
            nVar.setVisibility(this.f4765c ? 0 : 4);
        }
        com.scandit.datacapture.barcode.internal.module.count.ui.n nVar2 = this.f4771i;
        if (nVar2 != null) {
            nVar2.setVisibility(this.f4766d ? 0 : 4);
        }
        Boolean bool = this.f4772j;
        if (bool != null) {
            AbstractC3019u0.a(this, bool.booleanValue());
        }
        this.f4764b.post(new BarcodeCountView$$ExternalSyntheticLambda1(this, 1));
    }

    public final void a(Size2 size2) {
        com.scandit.datacapture.barcode.internal.module.count.ui.a aVar;
        if (size2 == null || (aVar = (com.scandit.datacapture.barcode.internal.module.count.ui.a) this.f4774l.getValue()) == null) {
            return;
        }
        Size size = new Size((int) size2.getWidth(), (int) size2.getHeight());
        Intrinsics.checkNotNullParameter(size, "<set-?>");
        aVar.f4261d = size;
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4768f.b(this.f4770h, new com.scandit.datacapture.barcode.count.ui.overlay.o(this, 1));
        this.f4769g.b(this.f4771i, new C3026z0(this));
    }

    public final RelativeLayout.LayoutParams c() {
        Context context = ((RelativeLayout) this.f4768f.f4975a).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zA = com.scandit.datacapture.barcode.internal.module.extensions.b.a(context);
        h hVar = this.f4763a;
        if (zA) {
            int i2 = AbstractC2998b.f4831c;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
            layoutParams.addRule(15);
            layoutParams.addRule(21);
            layoutParams.setMarginEnd(hVar.c());
            return layoutParams;
        }
        int i3 = AbstractC2998b.f4831c;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = hVar.c();
        return layoutParams2;
    }
}
