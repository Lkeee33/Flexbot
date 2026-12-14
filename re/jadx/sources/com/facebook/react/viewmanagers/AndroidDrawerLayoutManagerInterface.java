package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface AndroidDrawerLayoutManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void closeDrawer(T t2);

    void openDrawer(T t2);

    void setDrawerBackgroundColor(T t2, @Nullable Integer num);

    void setDrawerLockMode(T t2, @Nullable String str);

    void setDrawerPosition(T t2, @Nullable String str);

    void setDrawerWidth(T t2, @Nullable Float f2);

    void setKeyboardDismissMode(T t2, @Nullable String str);

    void setStatusBarBackgroundColor(T t2, @Nullable Integer num);
}
