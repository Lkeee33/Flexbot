package com.amazon.rabbit.android.onroad.core.containers;

import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import com.amazon.rabbit.android.onroad.core.R;
import com.eze.api.EzeAPIConstants;
import com.facebook.common.util.UriUtil;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* JADX INFO: compiled from: ContainerColor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor;", "", "drawableRes", "", "tintColorRes", "<init>", "(Ljava/lang/String;III)V", "getDrawableRes", "()I", "getTintColorRes", "BLACK", "RED", "NAVY", "YELLOW", "GRAY", "WHITE", "BROWN", "ORANGE", "PURPLE", EzeAPIConstants.KEY_APP_MODE_GREEN, "PINK", "toDrawable", "Landroid/graphics/drawable/Drawable;", UriUtil.LOCAL_RESOURCE_SCHEME, "Landroid/content/res/Resources;", "Companion", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ContainerColor {
    BLACK(R.drawable.container_color_indicator_basic, R.color.container_black),
    RED(R.drawable.container_color_indicator_basic, R.color.container_red),
    NAVY(R.drawable.container_color_indicator_basic, R.color.container_navy),
    YELLOW(R.drawable.container_color_indicator_basic, R.color.container_yellow),
    GRAY(R.drawable.container_color_indicator_basic, R.color.container_gray),
    WHITE(R.drawable.container_color_indicator_white, 0),
    BROWN(R.drawable.container_color_indicator_basic, R.color.container_brown),
    ORANGE(R.drawable.container_color_indicator_basic, R.color.container_orange),
    PURPLE(R.drawable.container_color_indicator_basic, R.color.container_purple),
    GREEN(R.drawable.container_color_indicator_basic, R.color.container_green),
    PINK(R.drawable.container_color_indicator_basic, R.color.container_pink);

    private final int drawableRes;
    private final int tintColorRes;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ContainerColor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor$Companion;", "", "<init>", "()V", "fromContainerName", "Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor;", "name", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        public final ContainerColor fromContainerName(String name) {
            String upperCase;
            String strTakeLast;
            if (name == null || (strTakeLast = StringsKt___StringsKt.takeLast(name, 3)) == null) {
                upperCase = null;
            } else {
                upperCase = strTakeLast.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (upperCase == null) {
                return null;
            }
            switch (upperCase.hashCode()) {
                case 65857:
                    if (upperCase.equals("BLK")) {
                        return ContainerColor.BLACK;
                    }
                    return null;
                case 66047:
                    if (upperCase.equals("BRO")) {
                        return ContainerColor.BROWN;
                    }
                    return null;
                case 70851:
                    if (upperCase.equals("GRN")) {
                        return ContainerColor.GREEN;
                    }
                    return null;
                case 70862:
                    if (upperCase.equals("GRY")) {
                        return ContainerColor.GRAY;
                    }
                    return null;
                case 77713:
                    if (upperCase.equals("NVY")) {
                        return ContainerColor.NAVY;
                    }
                    return null;
                case 78532:
                    if (upperCase.equals("ORG")) {
                        return ContainerColor.ORANGE;
                    }
                    return null;
                case 79373:
                    if (upperCase.equals("PNK")) {
                        return ContainerColor.PINK;
                    }
                    return null;
                case 79502:
                    if (upperCase.equals("PRP")) {
                        return ContainerColor.PURPLE;
                    }
                    return null;
                case 81009:
                    if (upperCase.equals("RED")) {
                        return ContainerColor.RED;
                    }
                    return null;
                case 85923:
                    if (upperCase.equals("WHT")) {
                        return ContainerColor.WHITE;
                    }
                    return null;
                case 87964:
                    if (upperCase.equals("YLO")) {
                        return ContainerColor.YELLOW;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    ContainerColor(int i2, int i3) {
        this.drawableRes = i2;
        this.tintColorRes = i3;
    }

    @JvmStatic
    public static final ContainerColor fromContainerName(String str) {
        return INSTANCE.fromContainerName(str);
    }

    public static EnumEntries<ContainerColor> getEntries() {
        return $ENTRIES;
    }

    public final int getDrawableRes() {
        return this.drawableRes;
    }

    public final int getTintColorRes() {
        return this.tintColorRes;
    }

    public final Drawable toDrawable(Resources res) {
        Intrinsics.checkNotNullParameter(res, "res");
        int i2 = this.drawableRes;
        if (i2 == 0) {
            return null;
        }
        Drawable drawable = res.getDrawable(i2);
        int i3 = this.tintColorRes;
        if (i3 != 0) {
            drawable.mutate().setColorFilter(res.getColor(i3), PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }
}
