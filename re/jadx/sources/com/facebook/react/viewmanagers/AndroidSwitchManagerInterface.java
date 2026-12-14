package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface AndroidSwitchManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setDisabled(T t2, boolean z2);

    void setEnabled(T t2, boolean z2);

    void setNativeValue(T t2, boolean z2);

    void setOn(T t2, boolean z2);

    void setThumbColor(T t2, @Nullable Integer num);

    void setThumbTintColor(T t2, @Nullable Integer num);

    void setTrackColorForFalse(T t2, @Nullable Integer num);

    void setTrackColorForTrue(T t2, @Nullable Integer num);

    void setTrackTintColor(T t2, @Nullable Integer num);

    void setValue(T t2, boolean z2);
}
