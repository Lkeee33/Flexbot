package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSScreenStackHeaderSubviewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setHidesSharedBackground(T t2, boolean z2);

    void setSynchronousShadowStateUpdatesEnabled(T t2, boolean z2);

    void setType(T t2, @Nullable String str);
}
