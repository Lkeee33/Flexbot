package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface ActivityIndicatorViewManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAnimating(T t2, boolean z2);

    void setColor(T t2, @Nullable Integer num);

    void setHidesWhenStopped(T t2, boolean z2);

    void setSize(T t2, @Nullable String str);
}
