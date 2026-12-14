package com.amazon.maps.visualnav;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.maps.visual.model.MapPadding;
import com.amazon.maps.visual.model.MapPaddings;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.citibox.devices.domain.models.BleState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualNavigationPaddings.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBQ\b\u0016\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006)"}, d2 = {"Lcom/amazon/maps/visualnav/VisualNavigationPaddings;", "Landroid/os/Parcelable;", "started", "Lcom/amazon/maps/visual/model/MapPaddings;", "displayingRoute", "navigating", "arriving", "postArrived", BleState.FINISHED, "<init>", "(Lcom/amazon/maps/visual/model/MapPaddings;Lcom/amazon/maps/visual/model/MapPaddings;Lcom/amazon/maps/visual/model/MapPaddings;Lcom/amazon/maps/visual/model/MapPaddings;Lcom/amazon/maps/visual/model/MapPaddings;Lcom/amazon/maps/visual/model/MapPaddings;)V", "Lcom/amazon/maps/visual/model/MapPadding;", "(Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;)V", "getStarted", "()Lcom/amazon/maps/visual/model/MapPaddings;", "getDisplayingRoute", "getNavigating", "getArriving", "getPostArrived", "getFinished", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "VisualNavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VisualNavigationPaddings implements Parcelable {
    public static final Parcelable.Creator<VisualNavigationPaddings> CREATOR = new Creator();
    private final MapPaddings arriving;
    private final MapPaddings displayingRoute;
    private final MapPaddings finished;
    private final MapPaddings navigating;
    private final MapPaddings postArrived;
    private final MapPaddings started;

    /* JADX INFO: compiled from: VisualNavigationPaddings.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<VisualNavigationPaddings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VisualNavigationPaddings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VisualNavigationPaddings((MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()), (MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()), (MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()), (MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()), (MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()), (MapPaddings) parcel.readParcelable(VisualNavigationPaddings.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VisualNavigationPaddings[] newArray(int i2) {
            return new VisualNavigationPaddings[i2];
        }
    }

    public VisualNavigationPaddings() {
        this((MapPaddings) null, (MapPaddings) null, (MapPaddings) null, (MapPaddings) null, (MapPaddings) null, (MapPaddings) null, 63, (DefaultConstructorMarker) null);
    }

    public VisualNavigationPaddings(MapPadding mapPadding, MapPadding mapPadding2, MapPadding mapPadding3, MapPadding mapPadding4, MapPadding mapPadding5, MapPadding mapPadding6) {
        this(mapPadding != null ? new MapPaddings(mapPadding) : null, mapPadding2 != null ? new MapPaddings(mapPadding2) : null, mapPadding3 != null ? new MapPaddings(mapPadding3) : null, mapPadding4 != null ? new MapPaddings(mapPadding4) : null, mapPadding5 != null ? new MapPaddings(mapPadding5) : null, mapPadding6 != null ? new MapPaddings(mapPadding6) : null);
    }

    public /* synthetic */ VisualNavigationPaddings(MapPadding mapPadding, MapPadding mapPadding2, MapPadding mapPadding3, MapPadding mapPadding4, MapPadding mapPadding5, MapPadding mapPadding6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mapPadding, (i2 & 2) != 0 ? null : mapPadding2, (i2 & 4) != 0 ? null : mapPadding3, (i2 & 8) != 0 ? null : mapPadding4, (i2 & 16) != 0 ? null : mapPadding5, (i2 & 32) != 0 ? null : mapPadding6);
    }

    public VisualNavigationPaddings(MapPaddings mapPaddings, MapPaddings mapPaddings2, MapPaddings mapPaddings3, MapPaddings mapPaddings4, MapPaddings mapPaddings5, MapPaddings mapPaddings6) {
        this.started = mapPaddings;
        this.displayingRoute = mapPaddings2;
        this.navigating = mapPaddings3;
        this.arriving = mapPaddings4;
        this.postArrived = mapPaddings5;
        this.finished = mapPaddings6;
    }

    public /* synthetic */ VisualNavigationPaddings(MapPaddings mapPaddings, MapPaddings mapPaddings2, MapPaddings mapPaddings3, MapPaddings mapPaddings4, MapPaddings mapPaddings5, MapPaddings mapPaddings6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mapPaddings, (i2 & 2) != 0 ? null : mapPaddings2, (i2 & 4) != 0 ? null : mapPaddings3, (i2 & 8) != 0 ? null : mapPaddings4, (i2 & 16) != 0 ? null : mapPaddings5, (i2 & 32) != 0 ? null : mapPaddings6);
    }

    public static /* synthetic */ VisualNavigationPaddings copy$default(VisualNavigationPaddings visualNavigationPaddings, MapPaddings mapPaddings, MapPaddings mapPaddings2, MapPaddings mapPaddings3, MapPaddings mapPaddings4, MapPaddings mapPaddings5, MapPaddings mapPaddings6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mapPaddings = visualNavigationPaddings.started;
        }
        if ((i2 & 2) != 0) {
            mapPaddings2 = visualNavigationPaddings.displayingRoute;
        }
        if ((i2 & 4) != 0) {
            mapPaddings3 = visualNavigationPaddings.navigating;
        }
        if ((i2 & 8) != 0) {
            mapPaddings4 = visualNavigationPaddings.arriving;
        }
        if ((i2 & 16) != 0) {
            mapPaddings5 = visualNavigationPaddings.postArrived;
        }
        if ((i2 & 32) != 0) {
            mapPaddings6 = visualNavigationPaddings.finished;
        }
        MapPaddings mapPaddings7 = mapPaddings5;
        MapPaddings mapPaddings8 = mapPaddings6;
        return visualNavigationPaddings.copy(mapPaddings, mapPaddings2, mapPaddings3, mapPaddings4, mapPaddings7, mapPaddings8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MapPaddings getStarted() {
        return this.started;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MapPaddings getDisplayingRoute() {
        return this.displayingRoute;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MapPaddings getNavigating() {
        return this.navigating;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MapPaddings getArriving() {
        return this.arriving;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MapPaddings getPostArrived() {
        return this.postArrived;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MapPaddings getFinished() {
        return this.finished;
    }

    public final VisualNavigationPaddings copy(MapPaddings started, MapPaddings displayingRoute, MapPaddings navigating, MapPaddings arriving, MapPaddings postArrived, MapPaddings finished) {
        return new VisualNavigationPaddings(started, displayingRoute, navigating, arriving, postArrived, finished);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualNavigationPaddings)) {
            return false;
        }
        VisualNavigationPaddings visualNavigationPaddings = (VisualNavigationPaddings) other;
        return Intrinsics.areEqual(this.started, visualNavigationPaddings.started) && Intrinsics.areEqual(this.displayingRoute, visualNavigationPaddings.displayingRoute) && Intrinsics.areEqual(this.navigating, visualNavigationPaddings.navigating) && Intrinsics.areEqual(this.arriving, visualNavigationPaddings.arriving) && Intrinsics.areEqual(this.postArrived, visualNavigationPaddings.postArrived) && Intrinsics.areEqual(this.finished, visualNavigationPaddings.finished);
    }

    public final MapPaddings getArriving() {
        return this.arriving;
    }

    public final MapPaddings getDisplayingRoute() {
        return this.displayingRoute;
    }

    public final MapPaddings getFinished() {
        return this.finished;
    }

    public final MapPaddings getNavigating() {
        return this.navigating;
    }

    public final MapPaddings getPostArrived() {
        return this.postArrived;
    }

    public final MapPaddings getStarted() {
        return this.started;
    }

    public int hashCode() {
        MapPaddings mapPaddings = this.started;
        int iHashCode = (mapPaddings == null ? 0 : mapPaddings.hashCode()) * 31;
        MapPaddings mapPaddings2 = this.displayingRoute;
        int iHashCode2 = (iHashCode + (mapPaddings2 == null ? 0 : mapPaddings2.hashCode())) * 31;
        MapPaddings mapPaddings3 = this.navigating;
        int iHashCode3 = (iHashCode2 + (mapPaddings3 == null ? 0 : mapPaddings3.hashCode())) * 31;
        MapPaddings mapPaddings4 = this.arriving;
        int iHashCode4 = (iHashCode3 + (mapPaddings4 == null ? 0 : mapPaddings4.hashCode())) * 31;
        MapPaddings mapPaddings5 = this.postArrived;
        int iHashCode5 = (iHashCode4 + (mapPaddings5 == null ? 0 : mapPaddings5.hashCode())) * 31;
        MapPaddings mapPaddings6 = this.finished;
        return iHashCode5 + (mapPaddings6 != null ? mapPaddings6.hashCode() : 0);
    }

    public String toString() {
        return "VisualNavigationPaddings(started=" + this.started + ", displayingRoute=" + this.displayingRoute + ", navigating=" + this.navigating + ", arriving=" + this.arriving + ", postArrived=" + this.postArrived + ", finished=" + this.finished + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.started, flags);
        dest.writeParcelable(this.displayingRoute, flags);
        dest.writeParcelable(this.navigating, flags);
        dest.writeParcelable(this.arriving, flags);
        dest.writeParcelable(this.postArrived, flags);
        dest.writeParcelable(this.finished, flags);
    }
}
