package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.uimanager.ViewManagerWithGeneratedInterface;

/* JADX INFO: loaded from: classes5.dex */
public interface RNWayfindingMapManagerInterface<T extends View> extends ViewManagerWithGeneratedInterface {
    void setBottomPadding(T t2, int i2);

    void setDestinationLatitude(T t2, double d2);

    void setDestinationLongitude(T t2, double d2);

    void setLatitude(T t2, double d2);

    void setLongitude(T t2, double d2);

    void setNavigating(T t2, boolean z2);

    void setShowRoutePreview(T t2, boolean z2);

    void setStops(T t2, Dynamic dynamic);

    void setZoomLevel(T t2, float f2);
}
