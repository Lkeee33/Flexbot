package com.amazon.maps.visual.model;

import a.G$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapOptions.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 @2\u00020\u0001:\u0001@BY\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u000f\u0010\u0013J\u0018\u0010.\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00106\u001a\u00020\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00108\u001a\u00020\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010;\u001a\u00020\t2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0083\u0004J\n\u0010>\u001a\u000201HÖ\u0081\u0004J\n\u0010?\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017¨\u0006A"}, d2 = {"Lcom/amazon/maps/visual/model/MapOptions;", "Landroid/os/Parcelable;", "mapId", "", "initialCamera", "Lcom/amazon/maps/visual/model/ViewportState;", "mapScreenType", "Lcom/amazon/maps/visual/model/MapScreenType;", "textureModeEnabled", "", "customUserLocationDrawableOptions", "Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;", "pixelRatio", "", "actionJournalSubdir", "<init>", "(Ljava/lang/String;Lcom/amazon/maps/visual/model/ViewportState;Lcom/amazon/maps/visual/model/MapScreenType;ZLcom/amazon/maps/visual/model/UserLocationDrawableOptions;FLjava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getMapId", "()Ljava/lang/String;", "setMapId", "(Ljava/lang/String;)V", "getInitialCamera", "()Lcom/amazon/maps/visual/model/ViewportState;", "setInitialCamera", "(Lcom/amazon/maps/visual/model/ViewportState;)V", "getMapScreenType", "()Lcom/amazon/maps/visual/model/MapScreenType;", "setMapScreenType", "(Lcom/amazon/maps/visual/model/MapScreenType;)V", "getTextureModeEnabled", "()Z", "setTextureModeEnabled", "(Z)V", "getCustomUserLocationDrawableOptions", "()Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;", "setCustomUserLocationDrawableOptions", "(Lcom/amazon/maps/visual/model/UserLocationDrawableOptions;)V", "getPixelRatio", "()F", "setPixelRatio", "(F)V", "getActionJournalSubdir", "setActionJournalSubdir", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapOptions implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String actionJournalSubdir;
    private UserLocationDrawableOptions customUserLocationDrawableOptions;
    private ViewportState initialCamera;
    private String mapId;
    private MapScreenType mapScreenType;
    private float pixelRatio;
    private boolean textureModeEnabled;

    /* JADX INFO: renamed from: com.amazon.maps.visual.model.MapOptions$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapOptions.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/maps/visual/model/MapOptions$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/amazon/maps/visual/model/MapOptions;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", MetricsConfigurationConstants.SIZE_KEY, "", "(I)[Lcom/amazon/maps/visual/model/MapOptions;", "VisualMapsAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<MapOptions> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapOptions createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MapOptions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MapOptions[] newArray(int size) {
            return new MapOptions[size];
        }
    }

    public MapOptions() {
        this(null, null, null, false, null, 0.0f, null, 127, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapOptions(Parcel parcel) {
        this(parcel.readString(), (ViewportState) parcel.readParcelable(ViewportState.class.getClassLoader()), (MapScreenType) parcel.readParcelable(MapScreenType.class.getClassLoader()), parcel.readByte() != 0, null, 0.0f, parcel.readString(), 48, null);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public MapOptions(String str) {
        this(str, null, null, false, null, 0.0f, null, 126, null);
    }

    public MapOptions(String str, ViewportState viewportState) {
        this(str, viewportState, null, false, null, 0.0f, null, 124, null);
    }

    public MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType) {
        this(str, viewportState, mapScreenType, false, null, 0.0f, null, 120, null);
    }

    public MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2) {
        this(str, viewportState, mapScreenType, z2, null, 0.0f, null, 112, null);
    }

    public MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2, UserLocationDrawableOptions userLocationDrawableOptions) {
        this(str, viewportState, mapScreenType, z2, userLocationDrawableOptions, 0.0f, null, 96, null);
    }

    public MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2, UserLocationDrawableOptions userLocationDrawableOptions, float f2) {
        this(str, viewportState, mapScreenType, z2, userLocationDrawableOptions, f2, null, 64, null);
    }

    public MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2, UserLocationDrawableOptions userLocationDrawableOptions, float f2, String str2) {
        this.mapId = str;
        this.initialCamera = viewportState;
        this.mapScreenType = mapScreenType;
        this.textureModeEnabled = z2;
        this.customUserLocationDrawableOptions = userLocationDrawableOptions;
        this.pixelRatio = f2;
        this.actionJournalSubdir = str2;
    }

    public /* synthetic */ MapOptions(String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2, UserLocationDrawableOptions userLocationDrawableOptions, float f2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : viewportState, (i2 & 4) != 0 ? null : mapScreenType, (i2 & 8) != 0 ? false : z2, (i2 & 16) != 0 ? null : userLocationDrawableOptions, (i2 & 32) != 0 ? 0.0f : f2, (i2 & 64) != 0 ? null : str2);
    }

    public static /* synthetic */ MapOptions copy$default(MapOptions mapOptions, String str, ViewportState viewportState, MapScreenType mapScreenType, boolean z2, UserLocationDrawableOptions userLocationDrawableOptions, float f2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mapOptions.mapId;
        }
        if ((i2 & 2) != 0) {
            viewportState = mapOptions.initialCamera;
        }
        if ((i2 & 4) != 0) {
            mapScreenType = mapOptions.mapScreenType;
        }
        if ((i2 & 8) != 0) {
            z2 = mapOptions.textureModeEnabled;
        }
        if ((i2 & 16) != 0) {
            userLocationDrawableOptions = mapOptions.customUserLocationDrawableOptions;
        }
        if ((i2 & 32) != 0) {
            f2 = mapOptions.pixelRatio;
        }
        if ((i2 & 64) != 0) {
            str2 = mapOptions.actionJournalSubdir;
        }
        float f3 = f2;
        String str3 = str2;
        UserLocationDrawableOptions userLocationDrawableOptions2 = userLocationDrawableOptions;
        MapScreenType mapScreenType2 = mapScreenType;
        return mapOptions.copy(str, viewportState, mapScreenType2, z2, userLocationDrawableOptions2, f3, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ViewportState getInitialCamera() {
        return this.initialCamera;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MapScreenType getMapScreenType() {
        return this.mapScreenType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getTextureModeEnabled() {
        return this.textureModeEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UserLocationDrawableOptions getCustomUserLocationDrawableOptions() {
        return this.customUserLocationDrawableOptions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getActionJournalSubdir() {
        return this.actionJournalSubdir;
    }

    public final MapOptions copy(String mapId, ViewportState initialCamera, MapScreenType mapScreenType, boolean textureModeEnabled, UserLocationDrawableOptions customUserLocationDrawableOptions, float pixelRatio, String actionJournalSubdir) {
        return new MapOptions(mapId, initialCamera, mapScreenType, textureModeEnabled, customUserLocationDrawableOptions, pixelRatio, actionJournalSubdir);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapOptions)) {
            return false;
        }
        MapOptions mapOptions = (MapOptions) other;
        return Intrinsics.areEqual(this.mapId, mapOptions.mapId) && Intrinsics.areEqual(this.initialCamera, mapOptions.initialCamera) && this.mapScreenType == mapOptions.mapScreenType && this.textureModeEnabled == mapOptions.textureModeEnabled && Intrinsics.areEqual(this.customUserLocationDrawableOptions, mapOptions.customUserLocationDrawableOptions) && Float.compare(this.pixelRatio, mapOptions.pixelRatio) == 0 && Intrinsics.areEqual(this.actionJournalSubdir, mapOptions.actionJournalSubdir);
    }

    public final String getActionJournalSubdir() {
        return this.actionJournalSubdir;
    }

    public final UserLocationDrawableOptions getCustomUserLocationDrawableOptions() {
        return this.customUserLocationDrawableOptions;
    }

    public final ViewportState getInitialCamera() {
        return this.initialCamera;
    }

    public final String getMapId() {
        return this.mapId;
    }

    public final MapScreenType getMapScreenType() {
        return this.mapScreenType;
    }

    public final float getPixelRatio() {
        return this.pixelRatio;
    }

    public final boolean getTextureModeEnabled() {
        return this.textureModeEnabled;
    }

    public int hashCode() {
        String str = this.mapId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ViewportState viewportState = this.initialCamera;
        int iHashCode2 = (iHashCode + (viewportState == null ? 0 : viewportState.hashCode())) * 31;
        MapScreenType mapScreenType = this.mapScreenType;
        int iM = J$$ExternalSyntheticOutline0.m((iHashCode2 + (mapScreenType == null ? 0 : mapScreenType.hashCode())) * 31, 31, this.textureModeEnabled);
        UserLocationDrawableOptions userLocationDrawableOptions = this.customUserLocationDrawableOptions;
        int iM2 = MetricSchema$$ExternalSyntheticOutline1.m(this.pixelRatio, (iM + (userLocationDrawableOptions == null ? 0 : userLocationDrawableOptions.hashCode())) * 31, 31);
        String str2 = this.actionJournalSubdir;
        return iM2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setActionJournalSubdir(String str) {
        this.actionJournalSubdir = str;
    }

    public final void setCustomUserLocationDrawableOptions(UserLocationDrawableOptions userLocationDrawableOptions) {
        this.customUserLocationDrawableOptions = userLocationDrawableOptions;
    }

    public final void setInitialCamera(ViewportState viewportState) {
        this.initialCamera = viewportState;
    }

    public final void setMapId(String str) {
        this.mapId = str;
    }

    public final void setMapScreenType(MapScreenType mapScreenType) {
        this.mapScreenType = mapScreenType;
    }

    public final void setPixelRatio(float f2) {
        this.pixelRatio = f2;
    }

    public final void setTextureModeEnabled(boolean z2) {
        this.textureModeEnabled = z2;
    }

    public String toString() {
        String str = this.mapId;
        ViewportState viewportState = this.initialCamera;
        MapScreenType mapScreenType = this.mapScreenType;
        boolean z2 = this.textureModeEnabled;
        UserLocationDrawableOptions userLocationDrawableOptions = this.customUserLocationDrawableOptions;
        float f2 = this.pixelRatio;
        String str2 = this.actionJournalSubdir;
        StringBuilder sb = new StringBuilder("MapOptions(mapId=");
        sb.append(str);
        sb.append(", initialCamera=");
        sb.append(viewportState);
        sb.append(", mapScreenType=");
        sb.append(mapScreenType);
        sb.append(", textureModeEnabled=");
        sb.append(z2);
        sb.append(", customUserLocationDrawableOptions=");
        sb.append(userLocationDrawableOptions);
        sb.append(", pixelRatio=");
        sb.append(f2);
        sb.append(", actionJournalSubdir=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.mapId);
        parcel.writeParcelable(this.initialCamera, flags);
        parcel.writeParcelable(this.mapScreenType, flags);
        parcel.writeByte(this.textureModeEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.actionJournalSubdir);
    }
}
