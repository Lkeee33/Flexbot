package com.amazon.meridian.toggle;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.core.content.ContextCompat;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianToggleShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/toggle/MeridianToggleShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianToggleShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianToggleShape.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/amazon/meridian/toggle/MeridianToggleShape$Companion;", "", "<init>", "()V", "thumbDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", "trackDrawable", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StateListDrawable thumbDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable2.setShape(1);
            gradientDrawable3.setShape(1);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridian_toggle_track_height);
            gradientDrawable.setSize(dimensionPixelSize, dimensionPixelSize);
            gradientDrawable2.setSize(dimensionPixelSize, dimensionPixelSize);
            gradientDrawable3.setSize(dimensionPixelSize, dimensionPixelSize);
            gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleBallBackgroundSelectedDefault));
            gradientDrawable2.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleBallBackgroundUnselectedDefault));
            gradientDrawable3.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleBallBackgroundUnselectedDisabled));
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridian_toggle_thumb_stroke), ContextCompat.getColor(context, R.color.meridianTransparent));
            gradientDrawable2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridian_toggle_thumb_stroke), ContextCompat.getColor(context, R.color.meridianTransparent));
            gradientDrawable3.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridian_toggle_thumb_stroke), ContextCompat.getColor(context, R.color.meridianTransparent));
            stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_enabled}, gradientDrawable2);
            stateListDrawable.addState(new int[]{-16842912, -16842910}, gradientDrawable3);
            return stateListDrawable;
        }

        public final StateListDrawable trackDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            GradientDrawable gradientDrawable6 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianToggleTrackBorderRadius);
            gradientDrawable.setCornerRadius(dimensionPixelSize);
            gradientDrawable2.setCornerRadius(dimensionPixelSize);
            gradientDrawable3.setCornerRadius(dimensionPixelSize);
            gradientDrawable4.setCornerRadius(dimensionPixelSize);
            gradientDrawable5.setCornerRadius(dimensionPixelSize);
            gradientDrawable6.setCornerRadius(dimensionPixelSize);
            gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundSelectedDisabled));
            gradientDrawable2.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundSelectedDefault));
            gradientDrawable3.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundSelectedPressed));
            gradientDrawable4.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundUnselectedDisabled));
            gradientDrawable5.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundUnselectedDefault));
            gradientDrawable6.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBackgroundUnselectedPressed));
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianToggleTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBorderUnselectedDisabled));
            gradientDrawable4.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianToggleTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBorderUnselectedDisabled));
            gradientDrawable5.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianToggleTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBorderUnselectedDefault));
            gradientDrawable6.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianToggleTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianToggleTrackBorderUnselectedDefault));
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, -16842910}, gradientDrawable);
            stateListDrawable.addState(new int[]{-16842912, -16842910}, gradientDrawable4);
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_pressed}, gradientDrawable6);
            stateListDrawable.addState(new int[]{-16842912}, gradientDrawable5);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable3);
            stateListDrawable.addState(new int[0], gradientDrawable2);
            return stateListDrawable;
        }
    }
}
