package com.amazon.meridian.checkbox;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianCheckboxShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/checkbox/MeridianCheckboxShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianCheckboxShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianCheckboxShape.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/meridian/checkbox/MeridianCheckboxShape$Companion;", "", "<init>", "()V", "backgroundDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StateListDrawable backgroundDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianCheckboxBorderRadius);
            gradientDrawable.setCornerRadius(dimensionPixelSize);
            gradientDrawable2.setCornerRadius(dimensionPixelSize);
            gradientDrawable3.setCornerRadius(dimensionPixelSize);
            gradientDrawable4.setCornerRadius(dimensionPixelSize);
            gradientDrawable5.setCornerRadius(dimensionPixelSize);
            gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBackgroundSelectedDefault));
            gradientDrawable3.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBackgroundSelectedDisabled));
            gradientDrawable4.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBackgroundUnselectedDisabled));
            gradientDrawable5.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBackgroundSelectedPressed));
            gradientDrawable3.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianCheckboxBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBorderSelectedDisabled));
            gradientDrawable4.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianCheckboxBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBorderUnselectedDisabled));
            gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianCheckboxBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianCheckboxBorderUnselectedDefault));
            stateListDrawable.addState(new int[]{-16842912, -16842910}, gradientDrawable4);
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, -16842910}, gradientDrawable3);
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, -16842919}, gradientDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable5);
            stateListDrawable.addState(new int[0], gradientDrawable2);
            return stateListDrawable;
        }
    }
}
