package com.amazon.maps.visual.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.ColorInt;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.maps.visual.BitmapDescriptor;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarkerOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010Q\u001a\u00020\u00002\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bJ\u0016\u0010T\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\bJ\u000e\u0010,\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-J\u0010\u00102\u001a\u00020\u00002\b\b\u0001\u00102\u001a\u00020\"J\u000e\u00106\u001a\u00020\u00002\u0006\u00106\u001a\u00020\bJ\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010H\u001a\u00020\u00002\u0006\u0010H\u001a\u00020IJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\bJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"J\u0010\u00109\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010:J\u0010\u0010B\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010:J\u0010\u0010E\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010:J\u0010\u0010N\u001a\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010:J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\bJ\u0018\u0010W\u001a\u00020X2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020\"H\u0016J\b\u0010Z\u001a\u00020\"H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001a\u0010\u001c\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR\u001e\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\nR\u001e\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\"@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\n\"\u0004\b(\u0010\fR\u001a\u0010)\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\n\"\u0004\b+\u0010\fR\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u00020\"8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010%\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\n\"\u0004\b8\u0010\fR\u001c\u00109\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010?\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\u001c\u0010B\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010<\"\u0004\bD\u0010>R\u001c\u0010E\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R\u001a\u0010H\u001a\u00020IX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010<\"\u0004\bP\u0010>¨\u0006\\"}, d2 = {"Lcom/amazon/maps/visual/model/MarkerOptions;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", "anchorU", "getAnchorU", "setAnchorU", "anchorV", "getAnchorV", "setAnchorV", ExtendedNewsfeedRow.ICON, "Lcom/amazon/maps/visual/BitmapDescriptor;", "getIcon", "()Lcom/amazon/maps/visual/BitmapDescriptor;", "setIcon", "(Lcom/amazon/maps/visual/BitmapDescriptor;)V", "iconScale", "getIconScale", "setIconScale", "rotation", "getRotation", "setRotation", "value", "labelFontSize", "getLabelFontSize", "", "labelColor", "getLabelColor", "()I", "labelOffsetX", "getLabelOffsetX", "setLabelOffsetX", "labelOffsetY", "getLabelOffsetY", "setLabelOffsetY", "labelHideAtLowZoom", "", "getLabelHideAtLowZoom", "()Z", "setLabelHideAtLowZoom", "(Z)V", "labelHaloColor", "getLabelHaloColor", "setLabelHaloColor", "(I)V", "labelHaloWidth", "getLabelHaloWidth", "setLabelHaloWidth", "snippet", "", "getSnippet", "()Ljava/lang/String;", "setSnippet", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "label", "getLabel", "setLabel", "clusterGroup", "getClusterGroup", "setClusterGroup", ViewProps.POSITION, "Lcom/amazon/location/model/geofence/LatLng;", "getPosition", "()Lcom/amazon/location/model/geofence/LatLng;", "setPosition", "(Lcom/amazon/location/model/geofence/LatLng;)V", "info", "getInfo", "setInfo", "anchor", "u", "v", "labelOffset", "x", "y", "writeToParcel", "", "flags", "describeContents", "CREATOR", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MarkerOptions implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private double alpha;
    private double anchorU;
    private double anchorV;
    private String clusterGroup;
    private BitmapDescriptor icon;
    private double iconScale;
    private String info;
    private String label;

    @ColorInt
    private int labelColor;
    private double labelFontSize;

    @ColorInt
    private int labelHaloColor;
    private double labelHaloWidth;
    private boolean labelHideAtLowZoom;
    private double labelOffsetX;
    private double labelOffsetY;
    private LatLng position;
    private double rotation;
    private String snippet;
    private String title;

    /* JADX INFO: renamed from: com.amazon.maps.visual.model.MarkerOptions$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MarkerOptions.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/maps/visual/model/MarkerOptions$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/maps/visual/model/MarkerOptions;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/maps/visual/model/MarkerOptions;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<MarkerOptions> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MarkerOptions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MarkerOptions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MarkerOptions[] newArray(int size) {
            return new MarkerOptions[size];
        }
    }

    public MarkerOptions() {
        this.alpha = 1.0d;
        this.anchorU = 0.5d;
        this.anchorV = 1.0d;
        this.iconScale = 1.0d;
        this.labelFontSize = 16.0d;
        this.labelColor = -16777216;
        this.position = new LatLng(0.0d, 0.0d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MarkerOptions(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.alpha = parcel.readDouble();
        this.anchorU = parcel.readDouble();
        this.anchorV = parcel.readDouble();
        this.iconScale = parcel.readDouble();
        this.rotation = parcel.readDouble();
        this.labelOffsetX = parcel.readDouble();
        this.labelOffsetY = parcel.readDouble();
        this.labelHideAtLowZoom = parcel.readByte() != 0;
        this.labelHaloColor = parcel.readInt();
        this.labelHaloWidth = parcel.readDouble();
        this.snippet = parcel.readString();
        this.title = parcel.readString();
        this.label = parcel.readString();
        this.clusterGroup = parcel.readString();
        Parcelable parcelable = parcel.readParcelable(LatLng.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this.position = (LatLng) parcelable;
    }

    public final MarkerOptions alpha(double alpha) {
        this.alpha = alpha;
        return this;
    }

    public final MarkerOptions anchor(double u2, double v2) {
        this.anchorU = u2;
        this.anchorV = v2;
        return this;
    }

    public final MarkerOptions clusterGroup(String clusterGroup) {
        this.clusterGroup = clusterGroup;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final double getAlpha() {
        return this.alpha;
    }

    public final double getAnchorU() {
        return this.anchorU;
    }

    public final double getAnchorV() {
        return this.anchorV;
    }

    public final String getClusterGroup() {
        return this.clusterGroup;
    }

    public final BitmapDescriptor getIcon() {
        return this.icon;
    }

    public final double getIconScale() {
        return this.iconScale;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getLabel() {
        return this.label;
    }

    @ColorInt
    public final int getLabelColor() {
        return this.labelColor;
    }

    public final double getLabelFontSize() {
        return this.labelFontSize;
    }

    public final int getLabelHaloColor() {
        return this.labelHaloColor;
    }

    public final double getLabelHaloWidth() {
        return this.labelHaloWidth;
    }

    public final boolean getLabelHideAtLowZoom() {
        return this.labelHideAtLowZoom;
    }

    public final double getLabelOffsetX() {
        return this.labelOffsetX;
    }

    public final double getLabelOffsetY() {
        return this.labelOffsetY;
    }

    public final LatLng getPosition() {
        return this.position;
    }

    public final double getRotation() {
        return this.rotation;
    }

    public final String getSnippet() {
        return this.snippet;
    }

    public final String getTitle() {
        return this.title;
    }

    public final MarkerOptions icon(BitmapDescriptor icon) {
        this.icon = icon;
        return this;
    }

    public final MarkerOptions iconScale(double iconScale) {
        this.iconScale = iconScale;
        return this;
    }

    public final MarkerOptions info(String info) {
        this.info = info;
        return this;
    }

    public final MarkerOptions label(String label) {
        this.label = label;
        return this;
    }

    public final MarkerOptions labelColor(int labelColor) {
        this.labelColor = labelColor;
        return this;
    }

    public final MarkerOptions labelFontSize(double labelFontSize) {
        this.labelFontSize = labelFontSize;
        return this;
    }

    public final MarkerOptions labelHaloColor(@ColorInt int labelHaloColor) {
        this.labelHaloColor = labelHaloColor;
        return this;
    }

    public final MarkerOptions labelHaloWidth(double labelHaloWidth) {
        this.labelHaloWidth = labelHaloWidth;
        return this;
    }

    public final MarkerOptions labelHideAtLowZoom(boolean labelHideAtLowZoom) {
        this.labelHideAtLowZoom = labelHideAtLowZoom;
        return this;
    }

    public final MarkerOptions labelOffset(double x2, double y2) {
        this.labelOffsetX = x2;
        this.labelOffsetY = y2;
        return this;
    }

    public final MarkerOptions position(LatLng position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.position = position;
        return this;
    }

    public final MarkerOptions rotation(double rotation) {
        this.rotation = rotation;
        return this;
    }

    public final void setAlpha(double d2) {
        this.alpha = d2;
    }

    public final void setAnchorU(double d2) {
        this.anchorU = d2;
    }

    public final void setAnchorV(double d2) {
        this.anchorV = d2;
    }

    public final void setClusterGroup(String str) {
        this.clusterGroup = str;
    }

    public final void setIcon(BitmapDescriptor bitmapDescriptor) {
        this.icon = bitmapDescriptor;
    }

    public final void setIconScale(double d2) {
        this.iconScale = d2;
    }

    public final void setInfo(String str) {
        this.info = str;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setLabelHaloColor(int i2) {
        this.labelHaloColor = i2;
    }

    public final void setLabelHaloWidth(double d2) {
        this.labelHaloWidth = d2;
    }

    public final void setLabelHideAtLowZoom(boolean z2) {
        this.labelHideAtLowZoom = z2;
    }

    public final void setLabelOffsetX(double d2) {
        this.labelOffsetX = d2;
    }

    public final void setLabelOffsetY(double d2) {
        this.labelOffsetY = d2;
    }

    public final void setPosition(LatLng latLng) {
        Intrinsics.checkNotNullParameter(latLng, "<set-?>");
        this.position = latLng;
    }

    public final void setRotation(double d2) {
        this.rotation = d2;
    }

    public final void setSnippet(String str) {
        this.snippet = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final MarkerOptions snippet(String snippet) {
        this.snippet = snippet;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeDouble(this.alpha);
        parcel.writeDouble(this.anchorU);
        parcel.writeDouble(this.anchorV);
        parcel.writeDouble(this.iconScale);
        parcel.writeDouble(this.rotation);
        parcel.writeDouble(this.labelOffsetX);
        parcel.writeDouble(this.labelOffsetY);
        parcel.writeByte(this.labelHideAtLowZoom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.labelHaloColor);
        parcel.writeDouble(this.labelHaloWidth);
        parcel.writeString(this.snippet);
        parcel.writeString(this.title);
        parcel.writeString(this.label);
        parcel.writeString(this.clusterGroup);
        parcel.writeParcelable(this.position, flags);
    }
}
