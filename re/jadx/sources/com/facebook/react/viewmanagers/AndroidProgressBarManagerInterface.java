package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface AndroidProgressBarManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setAnimating(T t2, boolean z2);

    void setColor(T t2, @Nullable Integer num);

    void setIndeterminate(T t2, boolean z2);

    void setProgress(T t2, double d2);

    void setStyleAttr(T t2, @Nullable String str);

    void setTestID(T t2, @Nullable String str);

    void setTypeAttr(T t2, @Nullable String str);
}
