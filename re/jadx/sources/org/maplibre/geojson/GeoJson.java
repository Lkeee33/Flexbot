package org.maplibre.geojson;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public interface GeoJson extends Serializable {
    BoundingBox bbox();

    String toJson();

    String type();
}
