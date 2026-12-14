package com.amazon.maps.visual.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapPaddings.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/amazon/maps/visual/model/MapPaddings;", "Landroid/os/Parcelable;", "buttonPadding", "Lcom/amazon/maps/visual/model/MapPadding;", "cameraPadding", "<init>", "(Lcom/amazon/maps/visual/model/MapPadding;Lcom/amazon/maps/visual/model/MapPadding;)V", ViewProps.PADDING, "(Lcom/amazon/maps/visual/model/MapPadding;)V", "getButtonPadding", "()Lcom/amazon/maps/visual/model/MapPadding;", "getCameraPadding", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapPaddings implements Parcelable {
    private final MapPadding buttonPadding;
    private final MapPadding cameraPadding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<MapPaddings> CREATOR = new Creator();

    /* JADX INFO: compiled from: MapPaddings.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J(\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0007¨\u0006\u000e"}, d2 = {"Lcom/amazon/maps/visual/model/MapPaddings$Companion;", "", "<init>", "()V", "fromSingleDouble", "Lcom/amazon/maps/visual/model/MapPaddings;", "px", "", "fromSingleIntSet", ViewProps.LEFT, "", ViewProps.TOP, ViewProps.RIGHT, ViewProps.BOTTOM, "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MapPaddings fromSingleDouble(double px) {
            MapPadding.Companion companion = MapPadding.INSTANCE;
            return new MapPaddings(companion.fromSingleDouble(px), companion.fromSingleDouble(px));
        }

        @JvmStatic
        public final MapPaddings fromSingleIntSet(int left, int top, int right, int bottom) {
            return new MapPaddings(new MapPadding(left, top, right, bottom));
        }
    }

    /* JADX INFO: compiled from: MapPaddings.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MapPaddings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapPaddings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Parcelable.Creator<MapPadding> creator = MapPadding.CREATOR;
            return new MapPaddings(creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MapPaddings[] newArray(int i2) {
            return new MapPaddings[i2];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapPaddings(MapPadding padding) {
        this(padding, padding);
        Intrinsics.checkNotNullParameter(padding, "padding");
    }

    public MapPaddings(MapPadding buttonPadding, MapPadding cameraPadding) {
        Intrinsics.checkNotNullParameter(buttonPadding, "buttonPadding");
        Intrinsics.checkNotNullParameter(cameraPadding, "cameraPadding");
        this.buttonPadding = buttonPadding;
        this.cameraPadding = cameraPadding;
    }

    public static /* synthetic */ MapPaddings copy$default(MapPaddings mapPaddings, MapPadding mapPadding, MapPadding mapPadding2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mapPadding = mapPaddings.buttonPadding;
        }
        if ((i2 & 2) != 0) {
            mapPadding2 = mapPaddings.cameraPadding;
        }
        return mapPaddings.copy(mapPadding, mapPadding2);
    }

    @JvmStatic
    public static final MapPaddings fromSingleDouble(double d2) {
        return INSTANCE.fromSingleDouble(d2);
    }

    @JvmStatic
    public static final MapPaddings fromSingleIntSet(int i2, int i3, int i4, int i5) {
        return INSTANCE.fromSingleIntSet(i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MapPadding getButtonPadding() {
        return this.buttonPadding;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MapPadding getCameraPadding() {
        return this.cameraPadding;
    }

    public final MapPaddings copy(MapPadding buttonPadding, MapPadding cameraPadding) {
        Intrinsics.checkNotNullParameter(buttonPadding, "buttonPadding");
        Intrinsics.checkNotNullParameter(cameraPadding, "cameraPadding");
        return new MapPaddings(buttonPadding, cameraPadding);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapPaddings)) {
            return false;
        }
        MapPaddings mapPaddings = (MapPaddings) other;
        return Intrinsics.areEqual(this.buttonPadding, mapPaddings.buttonPadding) && Intrinsics.areEqual(this.cameraPadding, mapPaddings.cameraPadding);
    }

    public final MapPadding getButtonPadding() {
        return this.buttonPadding;
    }

    public final MapPadding getCameraPadding() {
        return this.cameraPadding;
    }

    public int hashCode() {
        return this.cameraPadding.hashCode() + (this.buttonPadding.hashCode() * 31);
    }

    public String toString() {
        return "MapPaddings(buttonPadding=" + this.buttonPadding + ", cameraPadding=" + this.cameraPadding + CrashDetailKeys.CLOSED_PARENTHESIS;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.buttonPadding.writeToParcel(dest, flags);
        this.cameraPadding.writeToParcel(dest, flags);
    }
}
