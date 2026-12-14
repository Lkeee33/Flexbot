package com.scandit.datacapture.barcode.internal.module.count.ui.toolbar;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.amazon.rabbitmessagebroker.RabbitMqttManager$$ExternalSyntheticLambda2;
import com.amazon.visualnav.internal.ui.NavigationViewV2$$ExternalSyntheticLambda45;
import com.amazon.visualnav.internal.ui.NavigationViewV2$$ExternalSyntheticLambda46;
import com.amazon.visualnav.internal.ui.NavigationViewV2$$ExternalSyntheticLambda47;
import com.scandit.datacapture.barcode.R$drawable;
import com.scandit.datacapture.barcode.R$id;
import com.scandit.datacapture.barcode.R$layout;
import com.scandit.datacapture.barcode.R$string;
import com.scandit.datacapture.barcode.count.ui.overlay.j;
import com.scandit.datacapture.barcode.count.ui.overlay.k;
import com.scandit.datacapture.barcode.count.ui.overlay.l;
import com.scandit.datacapture.barcode.count.ui.overlay.m;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountToolbarDefaults;
import com.scandit.datacapture.barcode.count.ui.view.BarcodeCountToolbarSettings;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.d1;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class BarcodeCountToolbarView extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f4701p = PixelExtensionsKt.pxFromDp$default(30, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f4702q = PixelExtensionsKt.pxFromDp$default(16, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f4703r = PixelExtensionsKt.pxFromDp$default(8, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f4704s = PixelExtensionsKt.pxFromDp$default(36, (Context) null, 1, (Object) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d1 f4705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f4707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayout f4708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f4710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f4712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4714j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4715k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final BarcodeCountToolbarDefaults f4719o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarcodeCountToolbarView(Context context, c initialState) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.f4714j = initialState.f4727a;
        this.f4715k = initialState.f4728b;
        this.f4716l = initialState.f4729c;
        this.f4717m = initialState.f4730d;
        this.f4719o = new BarcodeCountToolbarDefaults();
        View viewInflate = View.inflate(context, R$layout.sc_barcode_count_toolbar, this);
        View viewFindViewById = viewInflate.findViewById(R$id.expand_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f4706b = viewFindViewById;
        a$1();
        viewFindViewById.setOnClickListener(new NavigationViewV2$$ExternalSyntheticLambda45(this, 2));
        View viewFindViewById2 = viewInflate.findViewById(R$id.collapse_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f4707c = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new NavigationViewV2$$ExternalSyntheticLambda46(this, 3));
        View viewFindViewById3 = viewInflate.findViewById(R$id.button_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f4708d = (LinearLayout) viewFindViewById3;
        int i2 = R$drawable.sc_ic_audio_feedback_selector;
        String string = context.getString(R$string.sc_barcodeCount_toolbar_audio_off);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R$string.sc_barcodeCount_toolbar_audio_on);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f4709e = a(context, i2, string, string2, this.f4714j, new j(this, 1));
        int i3 = R$drawable.sc_ic_haptic_feedback_selector;
        String string3 = context.getString(R$string.sc_barcodeCount_toolbar_haptic_off);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(R$string.sc_barcodeCount_toolbar_haptic_on);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.f4710f = a(context, i3, string3, string4, this.f4715k, new k(this, 1));
        int i4 = R$drawable.sc_ic_strap_mode;
        String string5 = context.getString(R$string.sc_barcodeCount_toolbar_strap_mode);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.f4711g = a(context, i4, string5, string5, this.f4716l, new l(this, 1));
        int i5 = R$drawable.sc_ic_color_filter;
        String string6 = context.getString(R$string.sc_barcodeCount_toolbar_color_filter);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.f4712h = a(context, i5, string6, string6, this.f4717m, new m(this, 1));
        post(new RabbitMqttManager$$ExternalSyntheticLambda2(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(BarcodeCountToolbarView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4713i = true;
        this$0.post(new RabbitMqttManager$$ExternalSyntheticLambda2(this$0, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Function0 onClick, View view) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(BarcodeCountToolbarView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4713i = false;
        this$0.post(new RabbitMqttManager$$ExternalSyntheticLambda2(this$0, 3));
    }

    public static final void e(BarcodeCountToolbarView barcodeCountToolbarView) {
        barcodeCountToolbarView.getClass();
        barcodeCountToolbarView.post(new RabbitMqttManager$$ExternalSyntheticLambda2(barcodeCountToolbarView, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(BarcodeCountToolbarView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f4706b.setVisibility(this$0.f4713i ? 8 : 0);
        this$0.f4707c.setVisibility(this$0.f4713i ? 0 : 8);
        this$0.f4708d.setVisibility(this$0.f4713i ? 0 : 8);
        a aVar = this$0.f4709e;
        aVar.f4726e = this$0.f4714j;
        aVar.a();
        a aVar2 = this$0.f4710f;
        aVar2.f4726e = this$0.f4715k;
        aVar2.a();
        a aVar3 = this$0.f4711g;
        aVar3.f4726e = this$0.f4716l;
        aVar3.a();
        a aVar4 = this$0.f4712h;
        aVar4.f4726e = this$0.f4717m;
        aVar4.a();
    }

    public final a a(Context context, int i2, String value, String value2, boolean z2, Function0 function0) {
        a aVar = new a(context);
        aVar.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        aVar.f4722a.setImageResource(i2);
        aVar.a();
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.f4724c = value;
        aVar.a();
        Intrinsics.checkNotNullParameter(value2, "value");
        aVar.f4725d = value2;
        aVar.a();
        aVar.f4726e = z2;
        aVar.a();
        aVar.setOnClickListener(new NavigationViewV2$$ExternalSyntheticLambda47(function0));
        this.f4708d.addView(aVar);
        return aVar;
    }

    public final void a(BarcodeCountToolbarSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        settings.getClass();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BarcodeCountToolbarDefaults barcodeCountToolbarDefaults = this.f4719o;
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        String value = context.getString(R$string.sc_barcodeCount_toolbar_audio_on);
        Intrinsics.checkNotNullExpressionValue(value, "getString(...)");
        a aVar = this.f4709e;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        aVar.f4724c = value;
        aVar.a();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        String value2 = context2.getString(R$string.sc_barcodeCount_toolbar_audio_off);
        Intrinsics.checkNotNullExpressionValue(value2, "getString(...)");
        Intrinsics.checkNotNullParameter(value2, "value");
        aVar.f4725d = value2;
        aVar.a();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        String string = context3.getString(R$string.sc_barcodeCount_toolbar_audio_content_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVar.setContentDescription(string);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context4, "context");
        String value3 = context4.getString(R$string.sc_barcodeCount_toolbar_haptic_on);
        Intrinsics.checkNotNullExpressionValue(value3, "getString(...)");
        a aVar2 = this.f4710f;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(value3, "value");
        aVar2.f4724c = value3;
        aVar2.a();
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context5, "context");
        String value4 = context5.getString(R$string.sc_barcodeCount_toolbar_haptic_off);
        Intrinsics.checkNotNullExpressionValue(value4, "getString(...)");
        Intrinsics.checkNotNullParameter(value4, "value");
        aVar2.f4725d = value4;
        aVar2.a();
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context6, "context");
        String string2 = context6.getString(R$string.sc_barcodeCount_toolbar_haptic_content_description);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        aVar2.setContentDescription(string2);
        Context context7 = getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context7, "context");
        String value5 = context7.getString(R$string.sc_barcodeCount_toolbar_strap_mode);
        Intrinsics.checkNotNullExpressionValue(value5, "getString(...)");
        a aVar3 = this.f4711g;
        aVar3.getClass();
        Intrinsics.checkNotNullParameter(value5, "value");
        aVar3.f4724c = value5;
        aVar3.a();
        Context context8 = getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context8, "context");
        String value6 = context8.getString(R$string.sc_barcodeCount_toolbar_strap_mode);
        Intrinsics.checkNotNullExpressionValue(value6, "getString(...)");
        Intrinsics.checkNotNullParameter(value6, "value");
        aVar3.f4725d = value6;
        aVar3.a();
        Context context9 = getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context9, "context");
        String string3 = context9.getString(R$string.sc_barcodeCount_toolbar_strap_mode_content_description);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        aVar3.setContentDescription(string3);
        Context context10 = getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context10, "context");
        String value7 = context10.getString(R$string.sc_barcodeCount_toolbar_color_filter);
        Intrinsics.checkNotNullExpressionValue(value7, "getString(...)");
        a aVar4 = this.f4712h;
        aVar4.getClass();
        Intrinsics.checkNotNullParameter(value7, "value");
        aVar4.f4724c = value7;
        aVar4.a();
        Context context11 = getContext();
        Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context11, "context");
        String value8 = context11.getString(R$string.sc_barcodeCount_toolbar_color_filter);
        Intrinsics.checkNotNullExpressionValue(value8, "getString(...)");
        Intrinsics.checkNotNullParameter(value8, "value");
        aVar4.f4725d = value8;
        aVar4.a();
        Context context12 = getContext();
        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
        barcodeCountToolbarDefaults.getClass();
        Intrinsics.checkNotNullParameter(context12, "context");
        String string4 = context12.getString(R$string.sc_barcodeCount_toolbar_color_filter_content_description);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        aVar4.setContentDescription(string4);
        new BarcodeCountToolbarDefaults();
        Context context13 = getContext();
        Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
        Intrinsics.checkNotNullParameter(context13, "context");
        String string5 = context13.getString(R$string.sc_barcodeCount_toolbar_disclose_content_description);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (string5 == null) {
            Context context14 = getContext();
            Intrinsics.checkNotNullExpressionValue(context14, "getContext(...)");
            barcodeCountToolbarDefaults.getClass();
            Intrinsics.checkNotNullParameter(context14, "context");
            string5 = context14.getString(R$string.sc_barcodeCount_toolbar_disclose_content_description);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        }
        this.f4706b.setContentDescription(string5);
        this.f4707c.setContentDescription(string5);
    }

    public final void a$1() {
        int i2 = f4701p;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = this.f4718n ? f4704s : f4703r;
        layoutParams.bottomMargin = f4702q;
        this.f4706b.setLayoutParams(layoutParams);
    }
}
