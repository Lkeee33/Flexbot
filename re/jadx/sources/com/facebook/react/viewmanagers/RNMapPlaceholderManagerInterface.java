package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNMapPlaceholderManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setLatitude(T t2, double d2);

    void setLongitude(T t2, double d2);

    void setStopName(T t2, @Nullable String str);
}
