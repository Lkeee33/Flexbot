package com.amazon.rds.toggleiconbutton;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.amazon.rds.R;
import com.amazon.rds.RDSExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RDSToggleIconButtonShape.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amazon/rds/toggleiconbutton/RDSToggleIconButtonShape;", "", "<init>", "()V", "Companion", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RDSToggleIconButtonShape {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RDSToggleIconButtonShape.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rds/toggleiconbutton/RDSToggleIconButtonShape$Companion;", "", "<init>", "()V", "backgroundDrawable", "Landroid/graphics/drawable/StateListDrawable;", "context", "Landroid/content/Context;", "RDSCustomComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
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
            StateListDrawable stateListDrawable = new StateListDrawable();
            float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.meridianButtonBorderRadius);
            gradientDrawable.setCornerRadius(dimensionPixelSize);
            gradientDrawable2.setCornerRadius(dimensionPixelSize);
            gradientDrawable.setColor(RDSExtensionsKt.themeColor(context, R.attr.meridianButtonBackgroundTertiaryDefault));
            gradientDrawable2.setColor(RDSExtensionsKt.themeColor(context, R.attr.meridianThemeBackgroundTertiaryHover));
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable);
            return stateListDrawable;
        }
    }
}
