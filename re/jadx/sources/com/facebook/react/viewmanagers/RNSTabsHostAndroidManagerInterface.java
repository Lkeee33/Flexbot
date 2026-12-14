package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSTabsHostAndroidManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColorScheme(T t2, @Nullable String str);

    void setNativeContainerBackgroundColor(T t2, @Nullable Integer num);

    void setNavStateRequest(T t2, @Nullable ReadableMap readableMap);

    void setRejectStaleNavStateUpdates(T t2, boolean z2);

    void setTabBarHidden(T t2, boolean z2);

    void setTabBarRespectsIMEInsets(T t2, boolean z2);
}
