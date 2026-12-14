package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017*\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u0006#"}, d2 = {"Lcom/scandit/datacapture/barcode/internal/sdk/count/ui/mapeditor/components/ToteView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "e", "Ljava/lang/String;", "getSubBarcode", "()Ljava/lang/String;", "setSubBarcode", "(Ljava/lang/String;)V", "subBarcode", "color", "getToteColor", "()I", "setToteColor", "(I)V", "toteColor", "<set-?>", "getSubColor", "setSubColor", "getSubColor$delegate", "(Lcom/scandit/datacapture/barcode/internal/sdk/count/ui/mapeditor/components/ToteView;)Ljava/lang/Object;", "subColor", "d", "getMainBarcode", "setMainBarcode", "mainBarcode", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class ToteView extends FrameLayout {

    @Deprecated
    public static final int MAX_TEXT_LENGTH = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ToteDrawable f5675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f5676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SubView f5677c;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public String subBarcode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToteView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToteView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToteView(Context context, AttributeSet attributeSet, @AttrRes int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        ToteDrawable toteDrawable = new ToteDrawable(context);
        this.f5675a = toteDrawable;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        int iPxFromDp = PixelExtensionsKt.pxFromDp(8, context);
        int iPxFromDp2 = PixelExtensionsKt.pxFromDp(2, context);
        textView.setPadding(iPxFromDp, iPxFromDp2, iPxFromDp, iPxFromDp2);
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(Typeface.create(null, 600, false));
        textView.setMaxLines(1);
        int color = toteDrawable.f5673i.getColor();
        MapEditorUtils.INSTANCE.getClass();
        textView.setTextColor(MapEditorUtils.uiElementColorOnBackground(color));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        addView(textView, layoutParams);
        this.f5676b = textView;
        SubView subView = new SubView(context, null, 6, 0);
        int iPxFromDp3 = (int) PixelExtensionsKt.pxFromDp(66.0f, context);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iPxFromDp3, iPxFromDp3);
        subView.setX(PixelExtensionsKt.pxFromDp(16.0f, context));
        subView.setY(PixelExtensionsKt.pxFromDp(30.0f, context));
        subView.setAlpha(0.0f);
        addView(subView, layoutParams2);
        this.f5677c = subView;
        setBackground(toteDrawable);
        setMinimumWidth(PixelExtensionsKt.pxFromDp(150, context));
        setMinimumHeight(PixelExtensionsKt.pxFromDp(120, context));
    }

    public /* synthetic */ ToteView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    public final void setMainBarcode(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MapEditorUtils.INSTANCE.getClass();
        this.f5676b.setText(MapEditorUtils.ellipsizeTextIfTooLong(6, value));
    }

    public final void setSubBarcode(String str) {
        this.subBarcode = str;
        SubView subView = this.f5677c;
        if (str == null || str.length() == 0) {
            subView.setText("");
            subView.setAlpha(0.0f);
        } else {
            subView.setText(str);
            subView.setAlpha(1.0f);
        }
    }

    public final void setSubColor(int i2) {
        this.f5677c.setColor(i2);
    }

    public final void setToteColor(int i2) {
        ToteDrawable toteDrawable = this.f5675a;
        toteDrawable.f5673i.setColor(i2);
        Drawable drawable = toteDrawable.f5674j;
        if (drawable != null) {
            MapEditorUtils.INSTANCE.getClass();
            drawable.setTint(MapEditorUtils.uiElementColorOnBackground(i2));
        }
        toteDrawable.invalidateSelf();
        MapEditorUtils.INSTANCE.getClass();
        this.f5676b.setTextColor(MapEditorUtils.uiElementColorOnBackground(i2));
    }
}
