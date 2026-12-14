package com.amazon.rabbit.lapin.presentation.view;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewUtils.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/lapin/presentation/view/ViewUtils;", "", "<init>", "()V", "resolveColor", "", "context", "Landroid/content/Context;", "attrRes", "resolveAttribute", "Landroid/util/TypedValue;", "getViewHeight", "view", "Landroid/view/View;", "width", "dimensionValue", "", "dim", "showOne", "", "flag", "", "trueView", "falseView", "createOvalShape", "Landroid/graphics/drawable/GradientDrawable;", "color", "radius", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ViewUtils {
    public static final int $stable = 0;
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    public final GradientDrawable createOvalShape(int color, float radius) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(radius);
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    public final float dimensionValue(Context context, int dim) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDimension(dim);
    }

    public final int getViewHeight(View view, int width) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        view.measure(View.MeasureSpec.makeMeasureSpec((width - layoutParams2.leftMargin) - layoutParams2.rightMargin, 1073741824), 0);
        return view.getMeasuredHeight();
    }

    public final TypedValue resolveAttribute(Context context, int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(attrRes, typedValue, true);
        return typedValue;
    }

    public final int resolveColor(Context context, @AttrRes int attrRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        return resolveAttribute(context, attrRes).data;
    }

    public final void showOne(boolean flag, View trueView, View falseView) {
        Intrinsics.checkNotNullParameter(trueView, "trueView");
        Intrinsics.checkNotNullParameter(falseView, "falseView");
        ViewUtilsKt.setVisibleOrGone(trueView, flag);
        ViewUtilsKt.setVisibleOrGone(falseView, !flag);
    }
}
