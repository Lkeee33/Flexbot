package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSSearchBarManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void blur(T t2);

    void cancelSearch(T t2);

    void clearText(T t2);

    void focus(T t2);

    void setAllowToolbarIntegration(T t2, boolean z2);

    void setAutoCapitalize(T t2, @Nullable String str);

    void setAutoFocus(T t2, boolean z2);

    void setBarTintColor(T t2, @Nullable Integer num);

    void setCancelButtonText(T t2, @Nullable String str);

    void setDisableBackButtonOverride(T t2, boolean z2);

    void setHeaderIconColor(T t2, @Nullable Integer num);

    void setHideNavigationBar(T t2, @Nullable String str);

    void setHideWhenScrolling(T t2, boolean z2);

    void setHintTextColor(T t2, @Nullable Integer num);

    void setInputType(T t2, @Nullable String str);

    void setObscureBackground(T t2, @Nullable String str);

    void setPlaceholder(T t2, @Nullable String str);

    void setPlacement(T t2, @Nullable String str);

    void setShouldShowHintSearchIcon(T t2, boolean z2);

    void setText(T t2, String str);

    void setTextColor(T t2, @Nullable Integer num);

    void setTintColor(T t2, @Nullable Integer num);

    void toggleCancelButton(T t2, boolean z2);
}
