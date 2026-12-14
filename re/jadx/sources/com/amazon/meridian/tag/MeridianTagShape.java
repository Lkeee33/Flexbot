package com.amazon.meridian.tag;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.amazon.meridian.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeridianTagShape.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/meridian/tag/MeridianTagShape;", "", "<init>", "()V", "Companion", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MeridianTagShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MeridianTagShape.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/amazon/meridian/tag/MeridianTagShape$Companion;", "", "<init>", "()V", "indicatorDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "type", "Lcom/amazon/meridian/tag/MeridianTag$Type;", "backgroundDrawable", "Landroid/graphics/drawable/GradientDrawable;", "RDSMeridianAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GradientDrawable backgroundDrawable(Context context, MeridianTag.Type type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            int color = MeridianTagShapeKt.getColor(context, type);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianBoxBorderWidth);
            GradientDrawable gradientDrawable = new GradientDrawable();
            float dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.meridianTagBorderRadius);
            gradientDrawable.setCornerRadii(new float[]{dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2});
            gradientDrawable.setStroke(dimensionPixelSize, color);
            return gradientDrawable;
        }

        public final Drawable indicatorDrawable(Context context, MeridianTag.Type type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            int color = MeridianTagShapeKt.getColor(context, type);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(color);
            return gradientDrawable;
        }
    }
}
