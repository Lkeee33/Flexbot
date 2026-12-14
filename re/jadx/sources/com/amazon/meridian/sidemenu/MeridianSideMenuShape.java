package com.amazon.meridian.sidemenu;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.core.view.GravityCompat;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianSideMenuShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/sidemenu/MeridianSideMenuShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianSideMenuShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianSideMenuShape.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/meridian/sidemenu/MeridianSideMenuShape$Companion;", "", "<init>", "()V", "backgroundDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StateListDrawable backgroundDrawable(Context context) {
            LayerDrawable layerDrawable;
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            GradientDrawable gradientDrawable4 = new GradientDrawable();
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            StateListDrawable stateListDrawable = new StateListDrawable();
            LayerDrawable layerDrawable2 = new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2});
            LayerDrawable layerDrawable3 = new LayerDrawable(new GradientDrawable[]{gradientDrawable3, gradientDrawable4});
            gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSideMenuLinkBackgroundPressed));
            gradientDrawable3.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSideMenuLinkBackgroundSelected));
            gradientDrawable5.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSideMenuLinkBackgroundDefault));
            gradientDrawable2.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSideMenuLinkIndicatorPressed));
            gradientDrawable2.setCornerRadius(999.0f);
            layerDrawable2.setLayerGravity(1, GravityCompat.START);
            gradientDrawable4.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianSideMenuLinkIndicatorSelected));
            gradientDrawable4.setCornerRadius(999.0f);
            layerDrawable3.setLayerGravity(1, GravityCompat.START);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianSideMenuLinkIndicatorSpacing);
            if (context.getResources().getConfiguration().getLayoutDirection() == 0) {
                layerDrawable2.setLayerInset(1, dimensionPixelSize, dimensionPixelSize, 0, dimensionPixelSize);
                layerDrawable = layerDrawable3;
                layerDrawable.setLayerInset(1, dimensionPixelSize, dimensionPixelSize, 0, dimensionPixelSize);
            } else {
                layerDrawable2.setLayerInset(1, 0, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                layerDrawable = layerDrawable3;
                layerDrawable.setLayerInset(1, 0, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            }
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.meridianSideMenuLinkIndicatorWidth);
            gradientDrawable2.setSize(dimensionPixelSize2, 0);
            gradientDrawable4.setSize(dimensionPixelSize2, 0);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, layerDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_checked}, layerDrawable);
            stateListDrawable.addState(new int[0], gradientDrawable5);
            return stateListDrawable;
        }
    }
}
