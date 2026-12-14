package com.amazon.meridian.swipebutton;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianSwipeButtonShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/swipebutton/MeridianSwipeButtonShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianSwipeButtonShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianSwipeButtonShape.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/amazon/meridian/swipebutton/MeridianSwipeButtonShape$Companion;", "", "<init>", "()V", "trackDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", "trackFillDrawable", "Landroid/graphics/drawable/Drawable;", "thumbDrawable", "trackShape", "Landroid/graphics/drawable/GradientDrawable;", "thumbShape", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final GradientDrawable thumbShape(Context context) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianSwipeButtonButtonBorderRadius);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize});
            return gradientDrawable;
        }

        private final GradientDrawable trackShape(Context context) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianSwipeButtonTrackBorderRadius);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize});
            return gradientDrawable;
        }

        public final StateListDrawable thumbDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawableThumbShape = thumbShape(context);
            GradientDrawable gradientDrawableThumbShape2 = thumbShape(context);
            GradientDrawable gradientDrawableThumbShape3 = thumbShape(context);
            StateListDrawable stateListDrawable = new StateListDrawable();
            gradientDrawableThumbShape.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonButtonBackgroundPrimaryDisabled));
            gradientDrawableThumbShape3.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonButtonBackgroundPrimaryDefault));
            gradientDrawableThumbShape2.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonButtonBackgroundPrimaryPressed));
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawableThumbShape);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawableThumbShape2);
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableThumbShape3);
            return stateListDrawable;
        }

        public final StateListDrawable trackDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawableTrackShape = trackShape(context);
            GradientDrawable gradientDrawableTrackShape2 = trackShape(context);
            StateListDrawable stateListDrawable = new StateListDrawable();
            gradientDrawableTrackShape.setColor(0);
            gradientDrawableTrackShape2.setColor(0);
            gradientDrawableTrackShape.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSwipeButtonTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonTrackBorderPrimaryDisabled));
            gradientDrawableTrackShape2.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSwipeButtonTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonTrackBorderPrimaryDefault));
            stateListDrawable.addState(new int[]{android.R.attr.state_enabled}, gradientDrawableTrackShape2);
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawableTrackShape);
            return stateListDrawable;
        }

        public final Drawable trackFillDrawable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawableTrackShape = trackShape(context);
            gradientDrawableTrackShape.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonTrackBackgroundCompleted));
            gradientDrawableTrackShape.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianSwipeButtonTrackBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianSwipeButtonTrackBorderPrimaryDefault));
            return gradientDrawableTrackShape;
        }
    }
}
