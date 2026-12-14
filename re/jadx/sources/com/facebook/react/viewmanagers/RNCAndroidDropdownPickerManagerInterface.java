package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNCAndroidDropdownPickerManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void blur(T t2);

    void focus(T t2);

    void setBackgroundColor(T t2, int i2);

    void setColor(T t2, @Nullable Integer num);

    void setDropdownIconColor(T t2, int i2);

    void setDropdownIconRippleColor(T t2, int i2);

    void setEnabled(T t2, boolean z2);

    void setItems(T t2, @Nullable ReadableArray readableArray);

    void setNativeSelected(T t2, int i2);

    void setNumberOfLines(T t2, int i2);

    void setPrompt(T t2, @Nullable String str);

    void setSelected(T t2, int i2);
}
