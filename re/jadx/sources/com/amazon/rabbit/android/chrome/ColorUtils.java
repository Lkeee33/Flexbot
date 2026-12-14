package com.amazon.rabbit.android.chrome;

import android.content.res.Resources;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorUtils.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/chrome/ColorUtils;", "", "resources", "Landroid/content/res/Resources;", "<init>", "(Landroid/content/res/Resources;)V", "applyScrim", "", "baseColor", "Companion", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorUtils {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_ALPHA = 255;
    private final Resources resources;

    /* JADX INFO: compiled from: ColorUtils.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/chrome/ColorUtils$Companion;", "", "<init>", "()V", "MAX_ALPHA", "", "RabbitAndroidChrome-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public ColorUtils(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.resources = resources;
    }

    @ColorInt
    public final int applyScrim(@ColorInt int baseColor) {
        int color = this.resources.getColor(R.color.background_scrim);
        return androidx.core.graphics.ColorUtils.blendARGB(baseColor, androidx.core.graphics.ColorUtils.setAlphaComponent(color, 255), Color.alpha(color) / 255);
    }
}
