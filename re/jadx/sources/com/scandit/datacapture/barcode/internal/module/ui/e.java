package com.scandit.datacapture.barcode.internal.module.ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.scandit.datacapture.barcode.R$string;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes19.dex */
public final class e extends LinearLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Lazy f5502g = LazyKt.lazy(c.f5501a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ProgressBar f5507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f5508f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5505c = -449920562;
        this.f5506d = -443031322;
        setOrientation(0);
        setGravity(16);
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(false);
        progressBar.setLayoutParams(new LinearLayout.LayoutParams(-1, PixelExtensionsKt.pxFromDp$default(7, (Context) null, 1, (Object) null), 1.0f));
        progressBar.setProgressDrawable(a());
        progressBar.setImportantForAccessibility(2);
        addView(progressBar);
        this.f5507e = progressBar;
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(PixelExtensionsKt.pxFromDp$default(36, (Context) null, 1, (Object) null), -2);
        layoutParams.leftMargin = PixelExtensionsKt.pxFromDp$default(8, (Context) null, 1, (Object) null);
        textView.setLayoutParams(layoutParams);
        textView.setGravity(GravityCompat.END);
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        addView(textView);
        this.f5508f = textView;
    }

    public final LayerDrawable a() {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = ((Number) f5502g.getValue()).floatValue();
        }
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(872415231);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{this.f5505c, this.f5506d});
        gradientDrawable.setCornerRadius(((Number) f5502g.getValue()).floatValue());
        gradientDrawable.setGradientType(0);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, new ScaleDrawable(gradientDrawable, GravityCompat.START, 1.0f, -1.0f)});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.progress);
        return layerDrawable;
    }

    public final void b() {
        LayerDrawable layerDrawableA = a();
        ProgressBar progressBar = this.f5507e;
        progressBar.setProgressDrawable(layerDrawableA);
        progressBar.setMax(this.f5504b);
        progressBar.setProgress(this.f5503a, true);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getContext().getString(R$string.sc_progressbar_count_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.f5503a), Integer.valueOf(this.f5504b)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.f5508f.setText(str);
        setContentDescription(getResources().getString(R$string.sc_progress_bar_content_description, Integer.valueOf(this.f5503a), Integer.valueOf(this.f5504b)));
    }
}
