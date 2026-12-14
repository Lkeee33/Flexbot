package com.facebook.react.viewmanagers;

import android.view.View;
import androidx.annotation.Nullable;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNSSplitHostManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setColumnMetrics(T t2, @Nullable ReadableMap readableMap);

    void setDisplayModeButtonVisibility(T t2, @Nullable String str);

    void setOrientation(T t2, @Nullable String str);

    void setPreferredDisplayMode(T t2, @Nullable String str);

    void setPreferredSplitBehavior(T t2, @Nullable String str);

    void setPresentsWithGesture(T t2, boolean z2);

    void setPrimaryBackgroundStyle(T t2, @Nullable String str);

    void setPrimaryEdge(T t2, @Nullable String str);

    void setShowInspector(T t2, boolean z2);

    void setShowSecondaryToggleButton(T t2, boolean z2);

    void setTopColumnForCollapsing(T t2, @Nullable String str);

    void showColumn(T t2, String str);
}
