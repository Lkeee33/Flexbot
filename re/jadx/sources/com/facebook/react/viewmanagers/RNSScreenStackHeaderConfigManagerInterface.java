package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSScreenStackHeaderConfigManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBackButtonDisplayMode(T t2, @Nullable String str);

    void setBackButtonInCustomView(T t2, boolean z2);

    void setBackTitle(T t2, @Nullable String str);

    void setBackTitleFontFamily(T t2, @Nullable String str);

    void setBackTitleFontSize(T t2, int i2);

    void setBackTitleVisible(T t2, boolean z2);

    void setBackgroundColor(T t2, @Nullable Integer num);

    void setBlurEffect(T t2, @Nullable String str);

    void setColor(T t2, @Nullable Integer num);

    void setConsumeTopInset(T t2, boolean z2);

    void setDirection(T t2, @Nullable String str);

    void setDisableBackButtonMenu(T t2, boolean z2);

    void setHeaderLeftBarButtonItems(T t2, @Nullable ReadableArray readableArray);

    void setHeaderRightBarButtonItems(T t2, @Nullable ReadableArray readableArray);

    void setHidden(T t2, boolean z2);

    void setHideBackButton(T t2, boolean z2);

    void setHideShadow(T t2, boolean z2);

    void setLargeTitle(T t2, boolean z2);

    void setLargeTitleBackgroundColor(T t2, @Nullable Integer num);

    void setLargeTitleColor(T t2, @Nullable Integer num);

    void setLargeTitleFontFamily(T t2, @Nullable String str);

    void setLargeTitleFontSize(T t2, int i2);

    void setLargeTitleFontWeight(T t2, @Nullable String str);

    void setLargeTitleHideShadow(T t2, boolean z2);

    void setLegacyTopInsetBehavior(T t2, boolean z2);

    void setSynchronousShadowStateUpdatesEnabled(T t2, boolean z2);

    void setTitle(T t2, @Nullable String str);

    void setTitleColor(T t2, @Nullable Integer num);

    void setTitleFontFamily(T t2, @Nullable String str);

    void setTitleFontSize(T t2, int i2);

    void setTitleFontWeight(T t2, @Nullable String str);

    void setTopInsetEnabled(T t2, boolean z2);

    void setTranslucent(T t2, boolean z2);

    void setUserInterfaceStyle(T t2, @Nullable String str);
}
