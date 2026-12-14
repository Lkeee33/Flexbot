package org.maplibre.android.annotations;

import android.os.Parcelable;
import org.maplibre.android.annotations.BaseMarkerOptions;
import org.maplibre.android.annotations.Marker;
import org.maplibre.android.geometry.LatLng;

/* JADX INFO: loaded from: classes21.dex */
@Deprecated
public abstract class BaseMarkerOptions<U extends Marker, T extends BaseMarkerOptions<U, T>> implements Parcelable {
    public Icon icon;
    public LatLng position;
    public String snippet;
    public String title;
}
