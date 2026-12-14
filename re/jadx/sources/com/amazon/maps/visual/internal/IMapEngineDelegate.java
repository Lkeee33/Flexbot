package com.amazon.maps.visual.internal;

import android.content.Context;
import com.amazon.maps.visual.model.MapOptions;
import kotlin.Metadata;

/* JADX INFO: compiled from: IMapEngineDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/internal/IMapEngineDelegate;", "", "createMapControlView", "Lcom/amazon/maps/visual/internal/IMapViewDelegate;", "context", "Landroid/content/Context;", "options", "Lcom/amazon/maps/visual/model/MapOptions;", "bitmapDescriptorFactory", "Lcom/amazon/maps/visual/internal/IBitmapDescriptorFactoryDelegate;", "getBitmapDescriptorFactory", "()Lcom/amazon/maps/visual/internal/IBitmapDescriptorFactoryDelegate;", "cameraUpdateFactory", "Lcom/amazon/maps/visual/internal/ICameraUpdateFactoryDelegate;", "getCameraUpdateFactory", "()Lcom/amazon/maps/visual/internal/ICameraUpdateFactoryDelegate;", "buildingOutlineFactory", "Lcom/amazon/maps/visual/internal/IOutlineFactoryDelegate;", "getBuildingOutlineFactory", "()Lcom/amazon/maps/visual/internal/IOutlineFactoryDelegate;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMapEngineDelegate {
    IMapViewDelegate createMapControlView(Context context, MapOptions options);

    IBitmapDescriptorFactoryDelegate getBitmapDescriptorFactory();

    IOutlineFactoryDelegate getBuildingOutlineFactory();

    ICameraUpdateFactoryDelegate getCameraUpdateFactory();
}
