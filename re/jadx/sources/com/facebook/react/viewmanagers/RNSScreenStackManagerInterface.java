package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSScreenStackManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setIosPreventReattachmentOfDismissedModals(T t2, boolean z2);

    void setIosPreventReattachmentOfDismissedScreens(T t2, boolean z2);

    void setNativeContainerBackgroundColor(T t2, @Nullable Integer num);
}
