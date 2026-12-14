package com.amazon.maps.engagement.model;

import com.amazon.location.model.geofence.LatLng;
import kotlin.Metadata;

/* JADX INFO: compiled from: MapsFeedbackFeatureMetadata.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DEFAULT_LAT_LNG", "Lcom/amazon/location/model/geofence/LatLng;", "getDEFAULT_LAT_LNG", "()Lcom/amazon/location/model/geofence/LatLng;", "DEFAULT_FEEDBACK_TYPE", "Lcom/amazon/maps/engagement/model/MapsFeedbackType;", "getDEFAULT_FEEDBACK_TYPE", "()Lcom/amazon/maps/engagement/model/MapsFeedbackType;", "DEFAULT_FEEDBACK_STRING", "", "MapsEngagementAndroidModel_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MapsFeedbackFeatureMetadataKt {
    public static final String DEFAULT_FEEDBACK_STRING = "Attribute is not populated";
    private static final LatLng DEFAULT_LAT_LNG = new LatLng(0.0d, 0.0d);
    private static final MapsFeedbackType DEFAULT_FEEDBACK_TYPE = MapsFeedbackType.UNKNOWN;

    public static final MapsFeedbackType getDEFAULT_FEEDBACK_TYPE() {
        return DEFAULT_FEEDBACK_TYPE;
    }

    public static final LatLng getDEFAULT_LAT_LNG() {
        return DEFAULT_LAT_LNG;
    }
}
