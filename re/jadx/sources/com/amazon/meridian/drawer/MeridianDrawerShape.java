package com.amazon.meridian.drawer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.amazon.meridian.R;
import com.amazon.meridian.theme.MeridianThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianDrawerShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/drawer/MeridianDrawerShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianDrawerShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianDrawerShape.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/meridian/drawer/MeridianDrawerShape$Companion;", "", "<init>", "()V", "backgroundDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "isHeader", "", "iconShape", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Drawable backgroundDrawable(Context context, boolean isHeader) {
            int iThemeColor;
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (isHeader) {
                float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianInputBorderRadius);
                gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, 0.0f, 0.0f, 0.0f, 0.0f});
            }
            if (isHeader) {
                iThemeColor = MeridianThemeKt.themeColor(context, R.attr.meridianDrawerHandleBackground);
            } else {
                if (isHeader) {
                    throw new NoWhenBranchMatchedException();
                }
                iThemeColor = MeridianThemeKt.themeColor(context, R.attr.meridianDrawerBodyBackground);
            }
            gradientDrawable.setColor(iThemeColor);
            gradientDrawable.setStroke(context.getResources().getDimensionPixelSize(R.dimen.meridianDrawerBorderWidth), MeridianThemeKt.themeColor(context, R.attr.meridianDrawerBorder));
            return gradientDrawable;
        }

        public final Drawable iconShape(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(context.getResources().getDimensionPixelSize(R.dimen.meridianSideMenuLinkIndicatorBorderRadius));
            gradientDrawable.setColor(MeridianThemeKt.themeColor(context, R.attr.meridianDrawerHandleIcon));
            return gradientDrawable;
        }
    }
}
