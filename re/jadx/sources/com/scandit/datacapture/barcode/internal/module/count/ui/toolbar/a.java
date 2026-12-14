package com.scandit.datacapture.barcode.internal.module.count.ui.toolbar;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.amazon.rabbit.android.scanner.scannerview.ScanConstantsKt;
import com.scandit.datacapture.barcode.R$id;
import com.scandit.datacapture.barcode.R$layout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public final class a extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4720f = Color.parseColor("#FBC02C");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f4721g = Color.parseColor(ScanConstantsKt.COLOR_WHITE_HEX);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f4722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f4723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f4725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4726e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4724c = "";
        this.f4725d = "";
        View viewInflate = View.inflate(context, R$layout.sc_barcode_count_toolbar_item, this);
        View viewFindViewById = viewInflate.findViewById(R$id.icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.f4722a = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f4723b = (TextView) viewFindViewById2;
    }

    public final void a() {
        boolean z2 = this.f4726e;
        TextView textView = this.f4723b;
        ImageView imageView = this.f4722a;
        if (z2) {
            imageView.setSelected(true);
            int i2 = f4720f;
            imageView.setColorFilter(i2);
            textView.setTextColor(i2);
            textView.setText(this.f4724c);
            return;
        }
        imageView.setSelected(false);
        int i3 = f4721g;
        imageView.setColorFilter(i3);
        textView.setTextColor(i3);
        textView.setText(this.f4725d);
    }
}
