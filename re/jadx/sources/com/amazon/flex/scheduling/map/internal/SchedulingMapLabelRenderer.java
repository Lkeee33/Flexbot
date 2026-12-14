package com.amazon.flex.scheduling.map.internal;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.R;
import com.amazon.meridian.text.MeridianText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingMapLabelRenderer.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/amazon/flex/scheduling/map/internal/SchedulingMapLabelRenderer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "render", "Landroid/graphics/Bitmap;", "text", "", "inflate", "Lcom/amazon/meridian/text/MeridianText;", "inflate$FlexScheduling_Kotlin_release", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SchedulingMapLabelRenderer {
    public static final float MAXIMUM_FONT_SCALE = 1.5f;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SchedulingMapLabelRenderer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/map/internal/SchedulingMapLabelRenderer$Companion;", "", "<init>", "()V", "MAXIMUM_FONT_SCALE", "", "labelContext", "Landroid/content/Context;", "context", "labelContext$FlexScheduling_Kotlin_release", "accentColor", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @ColorInt
        public final int accentColor(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            TypedValue typedValue = new TypedValue();
            labelContext$FlexScheduling_Kotlin_release(context).getTheme().resolveAttribute(R.attr.meridianThemeBorderAccentDefault, typedValue, true);
            return typedValue.data;
        }

        @VisibleForTesting
        public final Context labelContext$FlexScheduling_Kotlin_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.fontScale = Math.min(configuration.fontScale, 1.5f);
            configuration.uiMode = (configuration.uiMode & (-49)) | 16;
            return new ContextThemeWrapper(context.createConfigurationContext(configuration), R.style.MeridianTheme_Light_Rabbit_NoActionBar);
        }
    }

    public SchedulingMapLabelRenderer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @VisibleForTesting
    public final MeridianText inflate$FlexScheduling_Kotlin_release(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Context contextLabelContext$FlexScheduling_Kotlin_release = INSTANCE.labelContext$FlexScheduling_Kotlin_release(this.context);
        View viewInflate = LayoutInflater.from(contextLabelContext$FlexScheduling_Kotlin_release).inflate(R.layout.scheduling_map_label, (ViewGroup) new FrameLayout(contextLabelContext$FlexScheduling_Kotlin_release), false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.amazon.meridian.text.MeridianText");
        MeridianText meridianText = (MeridianText) viewInflate;
        meridianText.setText(text);
        meridianText.setContentDescription(text);
        return meridianText;
    }

    public final Bitmap render(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        MeridianText meridianTextInflate$FlexScheduling_Kotlin_release = inflate$FlexScheduling_Kotlin_release(text);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        meridianTextInflate$FlexScheduling_Kotlin_release.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        meridianTextInflate$FlexScheduling_Kotlin_release.layout(0, 0, meridianTextInflate$FlexScheduling_Kotlin_release.getMeasuredWidth(), meridianTextInflate$FlexScheduling_Kotlin_release.getMeasuredHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(1, meridianTextInflate$FlexScheduling_Kotlin_release.getMeasuredWidth()), Math.max(1, meridianTextInflate$FlexScheduling_Kotlin_release.getMeasuredHeight()), Bitmap.Config.ARGB_8888);
        meridianTextInflate$FlexScheduling_Kotlin_release.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }
}
