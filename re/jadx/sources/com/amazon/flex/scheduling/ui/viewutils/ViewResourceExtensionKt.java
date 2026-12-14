package com.amazon.flex.scheduling.ui.viewutils;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.View;
import com.amazon.flex.scheduling.data.offer.model.DistanceUnit;
import com.amazon.rabbit.android.presentation.bulletlist.RDSBulletListKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewResourceExtension.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0016\u0010\u0007\u001a\u00020\b*\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\nH\u0000\u001a\u0014\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u000e"}, d2 = {"colorFromAttr", "", "Landroid/view/View;", "attr", "resourceFromAttr", "context", "Landroid/content/Context;", "applyRippleEffect", "", "isCircular", "", "getDistanceUnitString", "", "Lcom/amazon/flex/scheduling/data/offer/model/DistanceUnit;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewResourceExtensionKt {
    public static final void applyRippleEffect(View view, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GradientDrawable gradientDrawable = new GradientDrawable();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(RDSBulletListKt.themeColor(context, R.attr.colorControlHighlight));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(z2 ? Float.POSITIVE_INFINITY : view.getContext().getResources().getDimensionPixelSize(com.amazon.flex.scheduling.R.dimen.meridianButtonBorderRadius));
        view.setBackground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
    }

    public static /* synthetic */ void applyRippleEffect$default(View view, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        applyRippleEffect(view, z2);
    }

    public static final int colorFromAttr(View view, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        TypedValue typedValue = new TypedValue();
        view.getContext().getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.data;
    }

    public static final String getDistanceUnitString(DistanceUnit distanceUnit, Context context) {
        Intrinsics.checkNotNullParameter(distanceUnit, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(distanceUnit, DistanceUnit.Kilometers.INSTANCE)) {
            String string = context.getString(com.amazon.flex.scheduling.R.string.io_kilometer_distance_units);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (Intrinsics.areEqual(distanceUnit, DistanceUnit.Miles.INSTANCE)) {
            String string2 = context.getString(com.amazon.flex.scheduling.R.string.io_miles_distance_units);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (!Intrinsics.areEqual(distanceUnit, DistanceUnit.Meters.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(com.amazon.flex.scheduling.R.string.io_meters_distance_units);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public static final int resourceFromAttr(int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i2, typedValue, true);
        return typedValue.resourceId;
    }
}
