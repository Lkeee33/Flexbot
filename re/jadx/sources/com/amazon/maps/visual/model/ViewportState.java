package com.amazon.maps.visual.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.location.model.geofence.LatLng;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import com.google.protobuf.MessageSchema$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewportState.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006%"}, d2 = {"Lcom/amazon/maps/visual/model/ViewportState;", "Landroid/os/Parcelable;", "bearing", "", TypedValues.AttributesType.S_TARGET, "Lcom/amazon/location/model/geofence/LatLng;", "tilt", "zoom", "<init>", "(DLcom/amazon/location/model/geofence/LatLng;DD)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getBearing", "()D", "getTarget", "()Lcom/amazon/location/model/geofence/LatLng;", "getTilt", "getZoom", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ViewportState implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double bearing;
    private final LatLng target;
    private final double tilt;
    private final double zoom;

    /* JADX INFO: renamed from: com.amazon.maps.visual.model.ViewportState$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ViewportState.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/maps/visual/model/ViewportState$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/maps/visual/model/ViewportState;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/maps/visual/model/ViewportState;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ViewportState> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ViewportState createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ViewportState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ViewportState[] newArray(int size) {
            return new ViewportState[size];
        }
    }

    public ViewportState() {
        this(0.0d, null, 0.0d, 0.0d, 15, null);
    }

    public ViewportState(double d2, LatLng target, double d3, double d4) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.bearing = d2;
        this.target = target;
        this.tilt = d3;
        this.zoom = d4;
    }

    public /* synthetic */ ViewportState(double d2, LatLng latLng, double d3, double d4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? new LatLng(0.0d, 0.0d) : latLng, (i2 & 4) != 0 ? 0.0d : d3, (i2 & 8) != 0 ? 15.0d : d4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewportState(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        double d2 = parcel.readDouble();
        Parcelable parcelable = parcel.readParcelable(LatLng.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        this(d2, (LatLng) parcelable, parcel.readDouble(), parcel.readDouble());
    }

    public static /* synthetic */ ViewportState copy$default(ViewportState viewportState, double d2, LatLng latLng, double d3, double d4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = viewportState.bearing;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            latLng = viewportState.target;
        }
        LatLng latLng2 = latLng;
        if ((i2 & 4) != 0) {
            d3 = viewportState.tilt;
        }
        double d6 = d3;
        if ((i2 & 8) != 0) {
            d4 = viewportState.zoom;
        }
        return viewportState.copy(d5, latLng2, d6, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LatLng getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTilt() {
        return this.tilt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getZoom() {
        return this.zoom;
    }

    public final ViewportState copy(double bearing, LatLng target, double tilt, double zoom) {
        Intrinsics.checkNotNullParameter(target, "target");
        return new ViewportState(bearing, target, tilt, zoom);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewportState)) {
            return false;
        }
        ViewportState viewportState = (ViewportState) other;
        return Double.compare(this.bearing, viewportState.bearing) == 0 && Intrinsics.areEqual(this.target, viewportState.target) && Double.compare(this.tilt, viewportState.tilt) == 0 && Double.compare(this.zoom, viewportState.zoom) == 0;
    }

    public final double getBearing() {
        return this.bearing;
    }

    public final LatLng getTarget() {
        return this.target;
    }

    public final double getTilt() {
        return this.tilt;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return Double.hashCode(this.zoom) + ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.tilt, MessageSchema$$ExternalSyntheticOutline0.m(this.target, Double.hashCode(this.bearing) * 31, 31), 31);
    }

    public String toString() {
        double d2 = this.bearing;
        LatLng latLng = this.target;
        double d3 = this.tilt;
        double d4 = this.zoom;
        StringBuilder sb = new StringBuilder("ViewportState(bearing=");
        sb.append(d2);
        sb.append(", target=");
        sb.append(latLng);
        FtsTableInfo$$ExternalSyntheticOutline0.m(d3, ", tilt=", ", zoom=", sb);
        return zzbe$$ExternalSyntheticOutline0.m(sb, d4, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeDouble(this.bearing);
        parcel.writeParcelable(this.target, flags);
        parcel.writeDouble(this.tilt);
        parcel.writeDouble(this.zoom);
    }
}
