package org.maplibre.android.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import java.util.Arrays;
import org.maplibre.android.R$drawable;
import org.maplibre.android.R$styleable;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.utils.BitmapUtils;
import org.maplibre.android.utils.FontUtils;

/* JADX INFO: loaded from: classes21.dex */
public class MapLibreMapOptions implements Parcelable {
    public static final Parcelable.Creator<MapLibreMapOptions> CREATOR = new Parcelable.Creator<MapLibreMapOptions>() { // from class: org.maplibre.android.maps.MapLibreMapOptions.1
        @Override // android.os.Parcelable.Creator
        public final MapLibreMapOptions createFromParcel(@NonNull Parcel parcel) {
            MapLibreMapOptions mapLibreMapOptions = new MapLibreMapOptions();
            mapLibreMapOptions.compassEnabled = true;
            mapLibreMapOptions.fadeCompassFacingNorth = true;
            mapLibreMapOptions.compassGravity = 8388661;
            mapLibreMapOptions.logoEnabled = true;
            mapLibreMapOptions.logoGravity = 8388691;
            mapLibreMapOptions.attributionTintColor = -1;
            mapLibreMapOptions.attributionEnabled = true;
            mapLibreMapOptions.attributionGravity = 8388691;
            mapLibreMapOptions.minZoom = 0.0d;
            mapLibreMapOptions.maxZoom = 25.5d;
            mapLibreMapOptions.minPitch = 0.0d;
            mapLibreMapOptions.maxPitch = 60.0d;
            mapLibreMapOptions.rotateGesturesEnabled = true;
            mapLibreMapOptions.scrollGesturesEnabled = true;
            mapLibreMapOptions.horizontalScrollGesturesEnabled = true;
            mapLibreMapOptions.tiltGesturesEnabled = true;
            mapLibreMapOptions.zoomGesturesEnabled = true;
            mapLibreMapOptions.doubleTapGesturesEnabled = true;
            mapLibreMapOptions.quickZoomGesturesEnabled = true;
            mapLibreMapOptions.prefetchesTiles = true;
            mapLibreMapOptions.prefetchZoomDelta = 4;
            mapLibreMapOptions.zMediaOverlay = false;
            mapLibreMapOptions.localIdeographFontFamilyEnabled = true;
            mapLibreMapOptions.crossSourceCollisions = true;
            mapLibreMapOptions.actionJournalEnabled = false;
            mapLibreMapOptions.actionJournalPath = "";
            mapLibreMapOptions.actionJournalLogFileSize = 1048576L;
            mapLibreMapOptions.actionJournalLogFileCount = 5L;
            mapLibreMapOptions.actionJournalRenderingReportInterval = 60;
            mapLibreMapOptions.asyncRendererCleanup = false;
            mapLibreMapOptions.fastPFOREnabled = false;
            mapLibreMapOptions.cameraPosition = (CameraPosition) parcel.readParcelable(CameraPosition.class.getClassLoader());
            mapLibreMapOptions.debugActive = parcel.readByte() != 0;
            mapLibreMapOptions.compassEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.compassGravity = parcel.readInt();
            mapLibreMapOptions.compassMargins = parcel.createIntArray();
            mapLibreMapOptions.fadeCompassFacingNorth = parcel.readByte() != 0;
            Bitmap bitmap = (Bitmap) parcel.readParcelable(MapLibreMapOptions.class.getClassLoader());
            if (bitmap != null) {
                mapLibreMapOptions.compassImage = new BitmapDrawable(bitmap);
            }
            mapLibreMapOptions.logoEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.logoGravity = parcel.readInt();
            mapLibreMapOptions.logoMargins = parcel.createIntArray();
            mapLibreMapOptions.attributionEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.attributionGravity = parcel.readInt();
            mapLibreMapOptions.attributionMargins = parcel.createIntArray();
            mapLibreMapOptions.attributionTintColor = parcel.readInt();
            mapLibreMapOptions.minZoom = parcel.readDouble();
            mapLibreMapOptions.maxZoom = parcel.readDouble();
            mapLibreMapOptions.minPitch = parcel.readDouble();
            mapLibreMapOptions.maxPitch = parcel.readDouble();
            mapLibreMapOptions.rotateGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.scrollGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.horizontalScrollGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.tiltGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.zoomGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.doubleTapGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.quickZoomGesturesEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.apiBaseUri = parcel.readString();
            mapLibreMapOptions.textureMode = parcel.readByte() != 0;
            mapLibreMapOptions.translucentTextureSurface = parcel.readByte() != 0;
            mapLibreMapOptions.prefetchesTiles = parcel.readByte() != 0;
            mapLibreMapOptions.prefetchZoomDelta = parcel.readInt();
            mapLibreMapOptions.zMediaOverlay = parcel.readByte() != 0;
            mapLibreMapOptions.localIdeographFontFamilyEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.localIdeographFontFamily = parcel.readString();
            mapLibreMapOptions.localIdeographFontFamilies = parcel.createStringArray();
            mapLibreMapOptions.pixelRatio = parcel.readFloat();
            mapLibreMapOptions.foregroundLoadColor = parcel.readInt();
            mapLibreMapOptions.crossSourceCollisions = parcel.readByte() != 0;
            mapLibreMapOptions.actionJournalEnabled = parcel.readByte() != 0;
            mapLibreMapOptions.actionJournalPath = parcel.readString();
            mapLibreMapOptions.actionJournalLogFileSize = parcel.readLong();
            mapLibreMapOptions.actionJournalLogFileCount = parcel.readLong();
            mapLibreMapOptions.actionJournalRenderingReportInterval = parcel.readInt();
            mapLibreMapOptions.asyncRendererCleanup = parcel.readByte() != 0;
            mapLibreMapOptions.fastPFOREnabled = parcel.readByte() != 0;
            return mapLibreMapOptions;
        }

        @Override // android.os.Parcelable.Creator
        public final MapLibreMapOptions[] newArray(int i2) {
            return new MapLibreMapOptions[i2];
        }
    };
    private static final float FOUR_DP = 4.0f;
    private static final int LIGHT_GRAY = -988703;
    private static final float NINETY_TWO_DP = 92.0f;
    private static final int UNDEFINED_COLOR = -1;
    public String apiBaseUri;
    public int[] attributionMargins;
    public CameraPosition cameraPosition;
    public Drawable compassImage;
    public int[] compassMargins;
    public boolean debugActive;

    @ColorInt
    public int foregroundLoadColor;
    public String[] localIdeographFontFamilies;
    public String localIdeographFontFamily;
    public int[] logoMargins;
    public float pixelRatio;
    public boolean textureMode;
    public boolean translucentTextureSurface;
    public boolean compassEnabled = true;
    public boolean fadeCompassFacingNorth = true;
    public int compassGravity = 8388661;
    public boolean logoEnabled = true;
    public int logoGravity = 8388691;

    @ColorInt
    public int attributionTintColor = -1;
    public boolean attributionEnabled = true;
    public int attributionGravity = 8388691;
    public double minZoom = 0.0d;
    public double maxZoom = 25.5d;
    public double minPitch = 0.0d;
    public double maxPitch = 60.0d;
    public boolean rotateGesturesEnabled = true;
    public boolean scrollGesturesEnabled = true;
    public boolean horizontalScrollGesturesEnabled = true;
    public boolean tiltGesturesEnabled = true;
    public boolean zoomGesturesEnabled = true;
    public boolean doubleTapGesturesEnabled = true;
    public boolean quickZoomGesturesEnabled = true;
    public boolean prefetchesTiles = true;
    public int prefetchZoomDelta = 4;
    public boolean zMediaOverlay = false;
    public boolean localIdeographFontFamilyEnabled = true;
    public boolean crossSourceCollisions = true;
    public boolean actionJournalEnabled = false;
    public String actionJournalPath = "";
    public long actionJournalLogFileSize = 1048576;
    public long actionJournalLogFileCount = 5;
    public int actionJournalRenderingReportInterval = 60;
    public boolean asyncRendererCleanup = false;
    public boolean fastPFOREnabled = false;

    @Deprecated
    public MapLibreMapOptions() {
    }

    @NonNull
    public static MapLibreMapOptions createFromAttributes(@NonNull Context context) {
        return createFromAttributes(context, null);
    }

    @NonNull
    public static MapLibreMapOptions createFromAttributes(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        return createFromAttributes(new MapLibreMapOptions(), context, context.obtainStyledAttributes(attributeSet, R$styleable.maplibre_MapView, 0, 0));
    }

    @VisibleForTesting
    public static MapLibreMapOptions createFromAttributes(@NonNull MapLibreMapOptions mapLibreMapOptions, @NonNull Context context, @Nullable TypedArray typedArray) {
        float f2 = context.getResources().getDisplayMetrics().density;
        mapLibreMapOptions.actionJournalPath = context.getFilesDir().getAbsolutePath();
        try {
            mapLibreMapOptions.cameraPosition = new CameraPosition.Builder(typedArray).build();
            mapLibreMapOptions.apiBaseUri = typedArray.getString(R$styleable.maplibre_MapView_maplibre_apiBaseUrl);
            String string = typedArray.getString(R$styleable.maplibre_MapView_maplibre_apiBaseUri);
            if (!TextUtils.isEmpty(string)) {
                mapLibreMapOptions.apiBaseUri = string;
            }
            mapLibreMapOptions.zoomGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiZoomGestures, true);
            mapLibreMapOptions.scrollGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiScrollGestures, true);
            mapLibreMapOptions.horizontalScrollGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiHorizontalScrollGestures, true);
            mapLibreMapOptions.rotateGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiRotateGestures, true);
            mapLibreMapOptions.tiltGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiTiltGestures, true);
            mapLibreMapOptions.doubleTapGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiDoubleTapGestures, true);
            mapLibreMapOptions.quickZoomGesturesEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiQuickZoomGestures, true);
            mapLibreMapOptions.maxZoom = typedArray.getFloat(R$styleable.maplibre_MapView_maplibre_cameraZoomMax, 25.5f);
            mapLibreMapOptions.minZoom = typedArray.getFloat(R$styleable.maplibre_MapView_maplibre_cameraZoomMin, 0.0f);
            mapLibreMapOptions.maxPitch = typedArray.getFloat(R$styleable.maplibre_MapView_maplibre_cameraPitchMax, 60.0f);
            mapLibreMapOptions.minPitch = typedArray.getFloat(R$styleable.maplibre_MapView_maplibre_cameraPitchMin, 0.0f);
            mapLibreMapOptions.compassEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiCompass, true);
            mapLibreMapOptions.compassGravity = typedArray.getInt(R$styleable.maplibre_MapView_maplibre_uiCompassGravity, 8388661);
            float f3 = 4.0f * f2;
            mapLibreMapOptions.compassMargins = new int[]{(int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiCompassMarginLeft, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiCompassMarginTop, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiCompassMarginRight, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiCompassMarginBottom, f3)};
            mapLibreMapOptions.fadeCompassFacingNorth = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiCompassFadeFacingNorth, true);
            Drawable drawable = typedArray.getDrawable(R$styleable.maplibre_MapView_maplibre_uiCompassDrawable);
            if (drawable == null) {
                drawable = ResourcesCompat.getDrawable(context.getResources(), R$drawable.maplibre_compass_icon, null);
            }
            mapLibreMapOptions.compassImage = drawable;
            mapLibreMapOptions.logoEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiLogo, true);
            mapLibreMapOptions.logoGravity = typedArray.getInt(R$styleable.maplibre_MapView_maplibre_uiLogoGravity, 8388691);
            mapLibreMapOptions.logoMargins = new int[]{(int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiLogoMarginLeft, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiLogoMarginTop, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiLogoMarginRight, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiLogoMarginBottom, f3)};
            mapLibreMapOptions.attributionTintColor = typedArray.getColor(R$styleable.maplibre_MapView_maplibre_uiAttributionTintColor, -1);
            mapLibreMapOptions.attributionEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_uiAttribution, true);
            mapLibreMapOptions.attributionGravity = typedArray.getInt(R$styleable.maplibre_MapView_maplibre_uiAttributionGravity, 8388691);
            mapLibreMapOptions.attributionMargins = new int[]{(int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiAttributionMarginLeft, f2 * NINETY_TWO_DP), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiAttributionMarginTop, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiAttributionMarginRight, f3), (int) typedArray.getDimension(R$styleable.maplibre_MapView_maplibre_uiAttributionMarginBottom, f3)};
            mapLibreMapOptions.textureMode = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_renderTextureMode, false);
            mapLibreMapOptions.translucentTextureSurface = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_renderTextureTranslucentSurface, false);
            mapLibreMapOptions.prefetchesTiles = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_enableTilePrefetch, true);
            mapLibreMapOptions.prefetchZoomDelta = typedArray.getInt(R$styleable.maplibre_MapView_maplibre_prefetchZoomDelta, 4);
            mapLibreMapOptions.zMediaOverlay = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_enableZMediaOverlay, false);
            mapLibreMapOptions.localIdeographFontFamilyEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_localIdeographEnabled, true);
            int resourceId = typedArray.getResourceId(R$styleable.maplibre_MapView_maplibre_localIdeographFontFamilies, 0);
            if (resourceId != 0) {
                mapLibreMapOptions.localIdeographFontFamily = FontUtils.extractValidFont(context.getResources().getStringArray(resourceId));
            } else {
                String string2 = typedArray.getString(R$styleable.maplibre_MapView_maplibre_localIdeographFontFamily);
                if (string2 == null) {
                    string2 = "sans-serif";
                }
                mapLibreMapOptions.localIdeographFontFamily = FontUtils.extractValidFont(string2);
            }
            mapLibreMapOptions.pixelRatio = typedArray.getFloat(R$styleable.maplibre_MapView_maplibre_pixelRatio, 0.0f);
            mapLibreMapOptions.foregroundLoadColor = typedArray.getInt(R$styleable.maplibre_MapView_maplibre_foregroundLoadColor, LIGHT_GRAY);
            mapLibreMapOptions.crossSourceCollisions = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_cross_source_collisions, true);
            mapLibreMapOptions.actionJournalEnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_actionJournalEnabled, false);
            mapLibreMapOptions.actionJournalLogFileSize = typedArray.getInteger(R$styleable.maplibre_MapView_maplibre_actionJournalLogFileSize, 1048576);
            mapLibreMapOptions.actionJournalLogFileCount = typedArray.getInteger(R$styleable.maplibre_MapView_maplibre_actionJournalLogFileCount, 5);
            mapLibreMapOptions.actionJournalRenderingReportInterval = typedArray.getInteger(R$styleable.maplibre_MapView_maplibre_actionJournalRenderingReportInterval, 60);
            mapLibreMapOptions.asyncRendererCleanup = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_asyncRendererCleanup, false);
            mapLibreMapOptions.fastPFOREnabled = typedArray.getBoolean(R$styleable.maplibre_MapView_maplibre_fastPFOREnabled, false);
            return mapLibreMapOptions;
        } finally {
            typedArray.recycle();
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MapLibreMapOptions mapLibreMapOptions = (MapLibreMapOptions) obj;
            if (this.debugActive != mapLibreMapOptions.debugActive || this.compassEnabled != mapLibreMapOptions.compassEnabled || this.fadeCompassFacingNorth != mapLibreMapOptions.fadeCompassFacingNorth) {
                return false;
            }
            Drawable drawable = this.compassImage;
            if (drawable == null ? mapLibreMapOptions.compassImage != null : !drawable.equals(mapLibreMapOptions.compassImage)) {
                return false;
            }
            if (this.compassGravity != mapLibreMapOptions.compassGravity || this.logoEnabled != mapLibreMapOptions.logoEnabled || this.logoGravity != mapLibreMapOptions.logoGravity || this.attributionTintColor != mapLibreMapOptions.attributionTintColor || this.attributionEnabled != mapLibreMapOptions.attributionEnabled || this.attributionGravity != mapLibreMapOptions.attributionGravity || Double.compare(mapLibreMapOptions.minZoom, this.minZoom) != 0 || Double.compare(mapLibreMapOptions.maxZoom, this.maxZoom) != 0 || Double.compare(mapLibreMapOptions.minPitch, this.minPitch) != 0 || Double.compare(mapLibreMapOptions.maxPitch, this.maxPitch) != 0 || this.rotateGesturesEnabled != mapLibreMapOptions.rotateGesturesEnabled || this.scrollGesturesEnabled != mapLibreMapOptions.scrollGesturesEnabled || this.horizontalScrollGesturesEnabled != mapLibreMapOptions.horizontalScrollGesturesEnabled || this.tiltGesturesEnabled != mapLibreMapOptions.tiltGesturesEnabled || this.zoomGesturesEnabled != mapLibreMapOptions.zoomGesturesEnabled || this.doubleTapGesturesEnabled != mapLibreMapOptions.doubleTapGesturesEnabled || this.quickZoomGesturesEnabled != mapLibreMapOptions.quickZoomGesturesEnabled) {
                return false;
            }
            CameraPosition cameraPosition = this.cameraPosition;
            if (cameraPosition == null ? mapLibreMapOptions.cameraPosition != null : !cameraPosition.equals(mapLibreMapOptions.cameraPosition)) {
                return false;
            }
            if (!Arrays.equals(this.compassMargins, mapLibreMapOptions.compassMargins) || !Arrays.equals(this.logoMargins, mapLibreMapOptions.logoMargins) || !Arrays.equals(this.attributionMargins, mapLibreMapOptions.attributionMargins)) {
                return false;
            }
            String str = this.apiBaseUri;
            if (str == null ? mapLibreMapOptions.apiBaseUri != null : !str.equals(mapLibreMapOptions.apiBaseUri)) {
                return false;
            }
            if (this.prefetchesTiles != mapLibreMapOptions.prefetchesTiles || this.prefetchZoomDelta != mapLibreMapOptions.prefetchZoomDelta || this.zMediaOverlay != mapLibreMapOptions.zMediaOverlay || this.localIdeographFontFamilyEnabled != mapLibreMapOptions.localIdeographFontFamilyEnabled || !this.localIdeographFontFamily.equals(mapLibreMapOptions.localIdeographFontFamily) || !Arrays.equals(this.localIdeographFontFamilies, mapLibreMapOptions.localIdeographFontFamilies) || this.pixelRatio != mapLibreMapOptions.pixelRatio || this.crossSourceCollisions != mapLibreMapOptions.crossSourceCollisions || this.actionJournalEnabled != mapLibreMapOptions.actionJournalEnabled) {
                return false;
            }
            this.actionJournalPath.equals(mapLibreMapOptions.actionJournalPath);
        }
        return false;
    }

    public final int hashCode() {
        CameraPosition cameraPosition = this.cameraPosition;
        int iHashCode = (((((((((cameraPosition != null ? cameraPosition.hashCode() : 0) * 31) + (this.debugActive ? 1 : 0)) * 31) + (this.compassEnabled ? 1 : 0)) * 31) + (this.fadeCompassFacingNorth ? 1 : 0)) * 31) + this.compassGravity) * 31;
        Drawable drawable = this.compassImage;
        int iHashCode2 = Arrays.hashCode(this.attributionMargins) + ((((((((Arrays.hashCode(this.logoMargins) + ((((((Arrays.hashCode(this.compassMargins) + ((iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31)) * 31) + (this.logoEnabled ? 1 : 0)) * 31) + this.logoGravity) * 31)) * 31) + this.attributionTintColor) * 31) + (this.attributionEnabled ? 1 : 0)) * 31) + this.attributionGravity) * 31);
        long jDoubleToLongBits = Double.doubleToLongBits(this.minZoom);
        int i2 = (iHashCode2 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.maxZoom);
        int i3 = (i2 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.minPitch);
        int i4 = (i3 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.maxPitch);
        int i5 = ((((((((((((((((i4 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31) + (this.rotateGesturesEnabled ? 1 : 0)) * 31) + (this.scrollGesturesEnabled ? 1 : 0)) * 31) + (this.horizontalScrollGesturesEnabled ? 1 : 0)) * 31) + (this.tiltGesturesEnabled ? 1 : 0)) * 31) + (this.zoomGesturesEnabled ? 1 : 0)) * 31) + (this.doubleTapGesturesEnabled ? 1 : 0)) * 31) + (this.quickZoomGesturesEnabled ? 1 : 0)) * 31;
        String str = this.apiBaseUri;
        int iHashCode3 = (((((((((((((i5 + (str != null ? str.hashCode() : 0)) * 31) + (this.textureMode ? 1 : 0)) * 31) + (this.translucentTextureSurface ? 1 : 0)) * 31) + (this.prefetchesTiles ? 1 : 0)) * 31) + this.prefetchZoomDelta) * 31) + (this.zMediaOverlay ? 1 : 0)) * 31) + (this.localIdeographFontFamilyEnabled ? 1 : 0)) * 31;
        String str2 = this.localIdeographFontFamily;
        int iHashCode4 = (((((((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.localIdeographFontFamilies)) * 31) + ((int) this.pixelRatio)) * 31) + (this.crossSourceCollisions ? 1 : 0)) * 31) + (this.actionJournalEnabled ? 1 : 0)) * 31;
        String str3 = this.actionJournalPath;
        return ((((((((((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + ((int) this.actionJournalLogFileSize)) * 31) + ((int) this.actionJournalLogFileCount)) * 31) + this.actionJournalRenderingReportInterval) * 31) + (this.asyncRendererCleanup ? 1 : 0)) * 31) + (this.fastPFOREnabled ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i2) {
        parcel.writeParcelable(this.cameraPosition, i2);
        parcel.writeByte(this.debugActive ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.compassEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.compassGravity);
        parcel.writeIntArray(this.compassMargins);
        parcel.writeByte(this.fadeCompassFacingNorth ? (byte) 1 : (byte) 0);
        Drawable drawable = this.compassImage;
        parcel.writeParcelable(drawable != null ? BitmapUtils.getBitmapFromDrawable(drawable) : null, i2);
        parcel.writeByte(this.logoEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.logoGravity);
        parcel.writeIntArray(this.logoMargins);
        parcel.writeByte(this.attributionEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.attributionGravity);
        parcel.writeIntArray(this.attributionMargins);
        parcel.writeInt(this.attributionTintColor);
        parcel.writeDouble(this.minZoom);
        parcel.writeDouble(this.maxZoom);
        parcel.writeDouble(this.minPitch);
        parcel.writeDouble(this.maxPitch);
        parcel.writeByte(this.rotateGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.scrollGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.horizontalScrollGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.tiltGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.zoomGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.doubleTapGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.quickZoomGesturesEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.apiBaseUri);
        parcel.writeByte(this.textureMode ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.translucentTextureSurface ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.prefetchesTiles ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.prefetchZoomDelta);
        parcel.writeByte(this.zMediaOverlay ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.localIdeographFontFamilyEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.localIdeographFontFamily);
        parcel.writeStringArray(this.localIdeographFontFamilies);
        parcel.writeFloat(this.pixelRatio);
        parcel.writeInt(this.foregroundLoadColor);
        parcel.writeByte(this.crossSourceCollisions ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.actionJournalEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.actionJournalPath);
        parcel.writeLong(this.actionJournalLogFileSize);
        parcel.writeLong(this.actionJournalLogFileCount);
        parcel.writeInt(this.actionJournalRenderingReportInterval);
        parcel.writeByte(this.asyncRendererCleanup ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fastPFOREnabled ? (byte) 1 : (byte) 0);
    }
}
