package com.amazon.meridian.compose.tokens.fundamental;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeridianElevation.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/amazon/meridian/compose/tokens/fundamental/MeridianElevation;", "", "()V", "background", "", "getBackground", "()I", "fixture", "getFixture", "foreground", "getForeground", "masthead", "getMasthead", "midground", "getMidground", "modal", "getModal", "popover", "getPopover", "sideMenu", "getSideMenu", "tooltip", "getTooltip", "MeridianTokensAndroid_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeridianElevation {
    public static final int $stable = 0;
    private static final int background = 0;
    public static final MeridianElevation INSTANCE = new MeridianElevation();
    private static final int midground = 10;
    private static final int foreground = 20;
    private static final int masthead = 30;
    private static final int fixture = 40;
    private static final int sideMenu = 50;
    private static final int modal = 60;
    private static final int popover = 70;
    private static final int tooltip = 80;

    private MeridianElevation() {
    }

    public final int getBackground() {
        return background;
    }

    public final int getFixture() {
        return fixture;
    }

    public final int getForeground() {
        return foreground;
    }

    public final int getMasthead() {
        return masthead;
    }

    public final int getMidground() {
        return midground;
    }

    public final int getModal() {
        return modal;
    }

    public final int getPopover() {
        return popover;
    }

    public final int getSideMenu() {
        return sideMenu;
    }

    public final int getTooltip() {
        return tooltip;
    }
}
