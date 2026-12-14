package com.swmansion.rnscreens.gamma.stack.header.config;

import android.graphics.drawable.Drawable;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubview;

/* JADX INFO: compiled from: StackHeaderConfigProviding.kt */
/* JADX INFO: loaded from: classes19.dex */
public interface StackHeaderConfigProviding {
    boolean getBackButtonHidden();

    Drawable getBackButtonIcon();

    Integer getBackButtonTintColor();

    /* JADX INFO: renamed from: getBackgroundSubview$1 */
    StackHeaderSubview getBackgroundSubview();

    /* JADX INFO: renamed from: getCenterSubview$1 */
    StackHeaderSubview getCenterSubview();

    boolean getHidden();

    /* JADX INFO: renamed from: getLeadingSubview$1 */
    StackHeaderSubview getLeadingSubview();

    boolean getScrollFlagEnterAlways();

    boolean getScrollFlagEnterAlwaysCollapsed();

    boolean getScrollFlagExitUntilCollapsed();

    boolean getScrollFlagScroll();

    boolean getScrollFlagSnap();

    String getTitle();

    /* JADX INFO: renamed from: getTrailingSubview$1 */
    StackHeaderSubview getTrailingSubview();

    boolean getTransparent();

    StackHeaderType getType();

    boolean isRTL();

    void setOnConfigChangeListener(OnHeaderConfigChangeListener onHeaderConfigChangeListener);

    void updateHeaderFrame(int i2, int i3, int i4);
}
