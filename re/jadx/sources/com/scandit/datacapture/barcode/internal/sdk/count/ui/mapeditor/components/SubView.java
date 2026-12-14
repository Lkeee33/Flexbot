package com.scandit.datacapture.barcode.internal.sdk.count.ui.mapeditor.components;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import com.scandit.datacapture.core.internal.sdk.utils.PixelExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/scandit/datacapture/barcode/internal/sdk/count/ui/mapeditor/components/SubView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "getColor", "()I", "setColor", "(I)V", "", "value", "c", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "text", "scandit-barcode-capture"}, k = 1, mv = {1, 9, 0})
public final class SubView extends FrameLayout {

    @Deprecated
    public static final int MAX_TEXT_LENGTH = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SubDrawable f5663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f5664b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubView(Context context, AttributeSet attributeSet, @AttrRes int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        SubDrawable subDrawable = new SubDrawable(context);
        this.f5663a = subDrawable;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        int iPxFromDp = PixelExtensionsKt.pxFromDp(8, context);
        int iPxFromDp2 = PixelExtensionsKt.pxFromDp(2, context);
        textView.setPadding(iPxFromDp, iPxFromDp2, iPxFromDp, iPxFromDp2);
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(Typeface.create(null, 600, false));
        textView.setMaxLines(1);
        int color = subDrawable.f5661d.getColor();
        MapEditorUtils.INSTANCE.getClass();
        textView.setTextColor(MapEditorUtils.uiElementColorOnBackground(color));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        addView(textView, layoutParams);
        this.f5664b = textView;
        setBackground(subDrawable);
        int iPxFromDp3 = (int) PixelExtensionsKt.pxFromDp(66.0f, context);
        setMinimumWidth(iPxFromDp3);
        setMinimumHeight(iPxFromDp3);
    }

    public /* synthetic */ SubView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    public final void setColor(int i2) {
        SubDrawable subDrawable = this.f5663a;
        subDrawable.f5661d.setColor(i2);
        Drawable drawable = subDrawable.f5662e;
        if (drawable != null) {
            MapEditorUtils.INSTANCE.getClass();
            drawable.setTint(MapEditorUtils.uiElementColorOnBackground(i2));
        }
        subDrawable.invalidateSelf();
        MapEditorUtils.INSTANCE.getClass();
        this.f5664b.setTextColor(MapEditorUtils.uiElementColorOnBackground(i2));
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MapEditorUtils.INSTANCE.getClass();
        this.f5664b.setText(MapEditorUtils.ellipsizeTextIfTooLong(4, value));
    }
}
