package com.amazon.visualnav.internal.ui.views;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.appcompat.view.ContextThemeWrapper;
import com.amazon.geo.routing.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationBannerTheme.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/visualnav/internal/ui/views/NavigationBannerTheme;", "", "<init>", "()V", "wrap", "Landroid/content/Context;", "context", "dark", "", "resolveColor", "", "attr", "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationBannerTheme {
    public static final NavigationBannerTheme INSTANCE = new NavigationBannerTheme();

    private NavigationBannerTheme() {
    }

    @ColorInt
    public final int resolveColor(Context context, @AttrRes int attr) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(attr, typedValue, true);
        return typedValue.data;
    }

    public final Context wrap(Context context, boolean dark) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextThemeWrapper(context, dark ? R.style.ThemeOverlay_NavigationBanner_Dark : R.style.ThemeOverlay_NavigationBanner_Light);
    }
}
