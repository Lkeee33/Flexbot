package com.amazon.maps.visual.model;

import com.amazon.location.model.geofence.LatLng;
import com.amazon.maps.visual.BitmapDescriptor;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* JADX INFO: compiled from: Marker.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u00108\u001a\u000209H&J\u0018\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0003H&J\u0012\u0010=\u001a\u0002092\b\u00106\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020@H&J\u0018\u0010A\u001a\u0002092\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\u0003H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0019X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0005\"\u0004\b \u0010\u0007R\u0018\u0010!\u001a\u00020\"X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0018\u0010'\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0005\"\u0004\b)\u0010\u0007R\u001a\u0010*\u001a\u0004\u0018\u00010\u0013X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R\u001a\u0010-\u001a\u0004\u0018\u00010\u0013X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u0012\u00100\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0015R\u0012\u00102\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0005R\u0012\u00104\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0005R\u0014\u00106\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0015¨\u0006DÀ\u0006\u0003"}, d2 = {"Lcom/amazon/maps/visual/model/Marker;", "", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", "iconScale", "getIconScale", "()Ljava/lang/Double;", "setIconScale", "(Ljava/lang/Double;)V", "isVisible", "", "()Z", "setVisible", "(Z)V", "label", "", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "labelColor", "", "getLabelColor", "()I", "setLabelColor", "(I)V", "labelFontSize", "getLabelFontSize", "setLabelFontSize", ViewProps.POSITION, "Lcom/amazon/location/model/geofence/LatLng;", "getPosition", "()Lcom/amazon/location/model/geofence/LatLng;", "setPosition", "(Lcom/amazon/location/model/geofence/LatLng;)V", "rotation", "getRotation", "setRotation", "snippet", "getSnippet", "setSnippet", "title", "getTitle", "setTitle", "id", "getId", "labelOffsetX", "getLabelOffsetX", "labelOffsetY", "getLabelOffsetY", "clusterGroup", "getClusterGroup", "remove", "", "setAnchor", "anchorU", "anchorV", "setClusterGroup", "setIcon", ExtendedNewsfeedRow.ICON, "Lcom/amazon/maps/visual/BitmapDescriptor;", "setLabelOffset", "x", "y", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Marker {
    double getAlpha();

    String getClusterGroup();

    Double getIconScale();

    String getId();

    String getLabel();

    int getLabelColor();

    double getLabelFontSize();

    double getLabelOffsetX();

    double getLabelOffsetY();

    LatLng getPosition();

    double getRotation();

    String getSnippet();

    String getTitle();

    boolean isVisible();

    void remove();

    void setAlpha(double d2);

    void setAnchor(double anchorU, double anchorV);

    void setClusterGroup(String clusterGroup);

    void setIcon(BitmapDescriptor icon);

    void setIconScale(Double d2);

    void setLabel(String str);

    void setLabelColor(int i2);

    void setLabelFontSize(double d2);

    void setLabelOffset(double x2, double y2);

    void setPosition(LatLng latLng);

    void setRotation(double d2);

    void setSnippet(String str);

    void setTitle(String str);

    void setVisible(boolean z2);
}
