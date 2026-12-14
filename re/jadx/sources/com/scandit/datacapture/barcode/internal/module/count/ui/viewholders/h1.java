package com.scandit.datacapture.barcode.internal.module.count.ui.viewholders;

import android.content.SharedPreferences;
import android.widget.FrameLayout;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountToolbarSettings;
import com.scandit.datacapture.barcode.internal.module.count.ui.NativeBarcodeCountViewDefaults;
import com.scandit.datacapture.barcode.internal.module.count.ui.toolbar.BarcodeCountToolbarView;
import com.scandit.datacapture.barcode.internal.sdk.count.ui.BarcodeCountViewDefaults;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class h1 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f4877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.scandit.datacapture.barcode.internal.module.count.ui.handlers.y f4878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1 f4879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BarcodeCountToolbarSettings f4881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BarcodeCountToolbarView f4882f;

    public h1(FrameLayout container, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f4877a = sharedPreferences;
        this.f4879c = new z1(container);
        BarcodeCountViewDefaults.INSTANCE.getClass();
        this.f4880d = NativeBarcodeCountViewDefaults.shouldShowToolbar();
        this.f4881e = new BarcodeCountToolbarSettings();
    }

    public static String a(a1 a1Var) {
        int iOrdinal = a1Var.ordinal();
        if (iOrdinal == 0) {
            return "barcode_count_toolbar_audio_feedback_key";
        }
        if (iOrdinal == 1) {
            return "barcode_count_toolbar_haptic_feedback_key";
        }
        if (iOrdinal == 2) {
            return "barcode_count_toolbar_strap_mode_key";
        }
        if (iOrdinal == 3) {
            return "barcode_count_toolbar_color_scheme_key";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void a() {
        BarcodeCountToolbarView barcodeCountToolbarView;
        BarcodeCountToolbarView barcodeCountToolbarView2 = this.f4882f;
        if (barcodeCountToolbarView2 != null) {
            barcodeCountToolbarView2.setVisibility(this.f4880d ? 0 : 4);
        }
        if (!this.f4880d || (barcodeCountToolbarView = this.f4882f) == null) {
            return;
        }
        barcodeCountToolbarView.a$1();
    }

    @Override // com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.c
    public final void b() {
        this.f4879c.b(this.f4882f, new f1(this, 0));
        BarcodeCountToolbarView barcodeCountToolbarView = this.f4882f;
        if (barcodeCountToolbarView == null) {
            return;
        }
        barcodeCountToolbarView.setVisibility(4);
    }
}
