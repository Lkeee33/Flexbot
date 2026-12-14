package org.maplibre.android.location;

import a.D$$ExternalSyntheticOutline1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.Arrays;
import org.apache.commons.math3.geometry.VectorFormat;
import org.maplibre.android.R$dimen;
import org.maplibre.android.R$style;
import org.maplibre.android.R$styleable;

/* JADX INFO: loaded from: classes21.dex */
public class LocationComponentOptions implements Parcelable {
    private static final float ACCURACY_ALPHA_DEFAULT = 0.15f;
    private static final float CIRCLE_PULSING_ALPHA_DEFAULT = 1.0f;
    private static final long CIRCLE_PULSING_DURATION_DEFAULT_MS = 2300;
    public static final float CIRCLE_PULSING_MAX_RADIUS_DEFAULT = 35.0f;
    private static final float MAX_ZOOM_ICON_SCALE_DEFAULT = 1.0f;
    private static final float MIN_ZOOM_ICON_SCALE_DEFAULT = 0.6f;
    private static final long STALE_STATE_DELAY_MS = 30000;
    private static final float TRACKING_ANIMATION_DURATION_MULTIPLIER_DEFAULT = 1.1f;
    public float accuracyAlpha;
    public boolean accuracyAnimationEnabled;
    public int accuracyColor;
    public int backgroundDrawable;
    public int backgroundDrawableStale;

    @Nullable
    public String backgroundName;

    @Nullable
    public String backgroundStaleName;

    @Nullable
    public Integer backgroundStaleTintColor;

    @Nullable
    public Integer backgroundTintColor;
    public int bearingDrawable;

    @Nullable
    public String bearingName;
    public boolean bearingOnTop;

    @Nullable
    public Integer bearingTintColor;
    public boolean compassAnimationEnabled;
    public float elevation;
    public boolean enableStaleState;
    public int foregroundDrawable;
    public int foregroundDrawableStale;

    @Nullable
    public String foregroundName;

    @Nullable
    public String foregroundStaleName;

    @Nullable
    public Integer foregroundStaleTintColor;

    @Nullable
    public Integer foregroundTintColor;
    public int gpsDrawable;

    @Nullable
    public String gpsName;
    public String layerAbove;
    public String layerBelow;
    public float maxZoomIconScale;
    public float minZoomIconScale;

    @Nullable
    public int[] padding;
    public float pulseAlpha;
    public Integer pulseColor;
    public Boolean pulseEnabled;
    public Boolean pulseFadeEnabled;
    public float pulseMaxRadius;
    public float pulseSingleDuration;
    public long staleStateTimeout;
    public float trackingAnimationDurationMultiplier;
    public boolean trackingGesturesManagement;
    public float trackingInitialMoveThreshold;
    public float trackingMultiFingerMoveThreshold;

    @Nullable
    public RectF trackingMultiFingerProtectedMoveArea;
    private static final int[] PADDING_DEFAULT = {0, 0, 0, 0};
    public static final Parcelable.Creator<LocationComponentOptions> CREATOR = new Parcelable.Creator<LocationComponentOptions>() { // from class: org.maplibre.android.location.LocationComponentOptions.1
        @Override // android.os.Parcelable.Creator
        public final LocationComponentOptions createFromParcel(Parcel parcel) {
            LocationComponentOptions locationComponentOptions = new LocationComponentOptions();
            locationComponentOptions.accuracyAlpha = parcel.readFloat();
            locationComponentOptions.accuracyColor = parcel.readInt();
            locationComponentOptions.backgroundDrawableStale = parcel.readInt();
            locationComponentOptions.backgroundStaleName = parcel.readString();
            locationComponentOptions.foregroundDrawableStale = parcel.readInt();
            locationComponentOptions.foregroundStaleName = parcel.readString();
            locationComponentOptions.gpsDrawable = parcel.readInt();
            locationComponentOptions.gpsName = parcel.readString();
            locationComponentOptions.foregroundDrawable = parcel.readInt();
            locationComponentOptions.foregroundName = parcel.readString();
            locationComponentOptions.backgroundDrawable = parcel.readInt();
            locationComponentOptions.backgroundName = parcel.readString();
            locationComponentOptions.bearingDrawable = parcel.readInt();
            locationComponentOptions.bearingName = parcel.readString();
            locationComponentOptions.bearingTintColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.foregroundTintColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.backgroundTintColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.foregroundStaleTintColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.backgroundStaleTintColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.elevation = parcel.readFloat();
            locationComponentOptions.enableStaleState = parcel.readByte() != 0;
            locationComponentOptions.staleStateTimeout = parcel.readLong();
            locationComponentOptions.padding = parcel.createIntArray();
            locationComponentOptions.maxZoomIconScale = parcel.readFloat();
            locationComponentOptions.minZoomIconScale = parcel.readFloat();
            locationComponentOptions.trackingGesturesManagement = parcel.readByte() != 0;
            locationComponentOptions.trackingInitialMoveThreshold = parcel.readFloat();
            locationComponentOptions.trackingMultiFingerMoveThreshold = parcel.readFloat();
            locationComponentOptions.trackingMultiFingerProtectedMoveArea = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
            locationComponentOptions.layerAbove = parcel.readString();
            locationComponentOptions.layerBelow = parcel.readString();
            locationComponentOptions.bearingOnTop = parcel.readByte() != 0;
            locationComponentOptions.trackingAnimationDurationMultiplier = parcel.readFloat();
            locationComponentOptions.compassAnimationEnabled = parcel.readByte() != 0;
            locationComponentOptions.accuracyAnimationEnabled = parcel.readByte() != 0;
            locationComponentOptions.pulseEnabled = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
            locationComponentOptions.pulseFadeEnabled = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
            locationComponentOptions.pulseColor = (Integer) parcel.readValue(Integer.class.getClassLoader());
            locationComponentOptions.pulseSingleDuration = parcel.readFloat();
            locationComponentOptions.pulseMaxRadius = parcel.readFloat();
            locationComponentOptions.pulseAlpha = parcel.readFloat();
            return locationComponentOptions;
        }

        @Override // android.os.Parcelable.Creator
        public final LocationComponentOptions[] newArray(int i2) {
            return new LocationComponentOptions[i2];
        }
    };

    public static class Builder {
        public Float accuracyAlpha;
        public Boolean accuracyAnimationEnabled;
        public Integer accuracyColor;
        public Integer backgroundDrawable;
        public Integer backgroundDrawableStale;

        @Nullable
        public String backgroundName;

        @Nullable
        public String backgroundStaleName;

        @Nullable
        public Integer backgroundStaleTintColor;

        @Nullable
        public Integer backgroundTintColor;
        public Integer bearingDrawable;

        @Nullable
        public String bearingName;
        public boolean bearingOnTop;

        @Nullable
        public Integer bearingTintColor;
        public Boolean compassAnimationEnabled;
        public Float elevation;
        public Boolean enableStaleState;
        public Integer foregroundDrawable;
        public Integer foregroundDrawableStale;

        @Nullable
        public String foregroundName;

        @Nullable
        public String foregroundStaleName;

        @Nullable
        public Integer foregroundStaleTintColor;

        @Nullable
        public Integer foregroundTintColor;
        public Integer gpsDrawable;

        @Nullable
        public String gpsName;
        public String layerAbove;
        public String layerBelow;
        public Float maxZoomIconScale;
        public Float minZoomIconScale;

        @Nullable
        public int[] padding;
        public float pulseAlpha;
        public int pulseColor;
        public Boolean pulseEnabled;
        public Boolean pulseFadeEnabled;
        public float pulseMaxRadius;
        public float pulseSingleDuration;
        public Long staleStateTimeout;
        public Float trackingAnimationDurationMultiplier;
        public Boolean trackingGesturesManagement;
        public Float trackingInitialMoveThreshold;
        public Float trackingMultiFingerMoveThreshold;
        public RectF trackingMultiFingerProtectedMoveArea;

        @NonNull
        public final LocationComponentOptions build() {
            String strM = this.accuracyAlpha == null ? " accuracyAlpha" : "";
            if (this.accuracyColor == null) {
                strM = strM.concat(" accuracyColor");
            }
            if (this.backgroundDrawableStale == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " backgroundDrawableStale");
            }
            if (this.foregroundDrawableStale == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " foregroundDrawableStale");
            }
            if (this.gpsDrawable == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " gpsDrawable");
            }
            if (this.foregroundDrawable == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " foregroundDrawable");
            }
            if (this.backgroundDrawable == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " backgroundDrawable");
            }
            if (this.bearingDrawable == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " bearingDrawable");
            }
            if (this.elevation == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " elevation");
            }
            if (this.enableStaleState == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " enableStaleState");
            }
            if (this.staleStateTimeout == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " staleStateTimeout");
            }
            if (this.padding == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " padding");
            }
            if (this.maxZoomIconScale == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " maxZoomIconScale");
            }
            if (this.minZoomIconScale == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " minZoomIconScale");
            }
            if (this.trackingGesturesManagement == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " trackingGesturesManagement");
            }
            if (this.trackingInitialMoveThreshold == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " trackingInitialMoveThreshold");
            }
            if (this.trackingMultiFingerMoveThreshold == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " trackingMultiFingerMoveThreshold");
            }
            if (this.trackingAnimationDurationMultiplier == null) {
                strM = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, " trackingAnimationDurationMultiplier");
            }
            if (!strM.isEmpty()) {
                throw new IllegalStateException("Missing required properties:".concat(strM));
            }
            float fFloatValue = this.accuracyAlpha.floatValue();
            int iIntValue = this.accuracyColor.intValue();
            int iIntValue2 = this.backgroundDrawableStale.intValue();
            String str = this.backgroundStaleName;
            int iIntValue3 = this.foregroundDrawableStale.intValue();
            String str2 = this.foregroundStaleName;
            int iIntValue4 = this.gpsDrawable.intValue();
            String str3 = this.gpsName;
            int iIntValue5 = this.foregroundDrawable.intValue();
            String str4 = this.foregroundName;
            int iIntValue6 = this.backgroundDrawable.intValue();
            String str5 = this.backgroundName;
            int iIntValue7 = this.bearingDrawable.intValue();
            String str6 = this.bearingName;
            Integer num = this.bearingTintColor;
            Integer num2 = this.foregroundTintColor;
            Integer num3 = this.backgroundTintColor;
            Integer num4 = this.foregroundStaleTintColor;
            Integer num5 = this.backgroundStaleTintColor;
            float fFloatValue2 = this.elevation.floatValue();
            boolean zBooleanValue = this.enableStaleState.booleanValue();
            long jLongValue = this.staleStateTimeout.longValue();
            int[] iArr = this.padding;
            float fFloatValue3 = this.maxZoomIconScale.floatValue();
            float fFloatValue4 = this.minZoomIconScale.floatValue();
            boolean zBooleanValue2 = this.trackingGesturesManagement.booleanValue();
            float fFloatValue5 = this.trackingInitialMoveThreshold.floatValue();
            float fFloatValue6 = this.trackingMultiFingerMoveThreshold.floatValue();
            RectF rectF = this.trackingMultiFingerProtectedMoveArea;
            String str7 = this.layerAbove;
            String str8 = this.layerBelow;
            boolean z2 = this.bearingOnTop;
            float fFloatValue7 = this.trackingAnimationDurationMultiplier.floatValue();
            boolean zBooleanValue3 = this.compassAnimationEnabled.booleanValue();
            boolean zBooleanValue4 = this.accuracyAnimationEnabled.booleanValue();
            Boolean bool = this.pulseEnabled;
            Boolean bool2 = this.pulseFadeEnabled;
            Integer numValueOf = Integer.valueOf(this.pulseColor);
            float f2 = this.pulseSingleDuration;
            float f3 = this.pulseMaxRadius;
            float f4 = this.pulseAlpha;
            LocationComponentOptions locationComponentOptions = new LocationComponentOptions();
            locationComponentOptions.accuracyAlpha = fFloatValue;
            locationComponentOptions.accuracyColor = iIntValue;
            locationComponentOptions.backgroundDrawableStale = iIntValue2;
            locationComponentOptions.backgroundStaleName = str;
            locationComponentOptions.foregroundDrawableStale = iIntValue3;
            locationComponentOptions.foregroundStaleName = str2;
            locationComponentOptions.gpsDrawable = iIntValue4;
            locationComponentOptions.gpsName = str3;
            locationComponentOptions.foregroundDrawable = iIntValue5;
            locationComponentOptions.foregroundName = str4;
            locationComponentOptions.backgroundDrawable = iIntValue6;
            locationComponentOptions.backgroundName = str5;
            locationComponentOptions.bearingDrawable = iIntValue7;
            locationComponentOptions.bearingName = str6;
            locationComponentOptions.bearingTintColor = num;
            locationComponentOptions.foregroundTintColor = num2;
            locationComponentOptions.backgroundTintColor = num3;
            locationComponentOptions.foregroundStaleTintColor = num4;
            locationComponentOptions.backgroundStaleTintColor = num5;
            locationComponentOptions.elevation = fFloatValue2;
            locationComponentOptions.enableStaleState = zBooleanValue;
            locationComponentOptions.staleStateTimeout = jLongValue;
            if (iArr == null) {
                throw new NullPointerException("Null padding");
            }
            locationComponentOptions.padding = iArr;
            locationComponentOptions.maxZoomIconScale = fFloatValue3;
            locationComponentOptions.minZoomIconScale = fFloatValue4;
            locationComponentOptions.trackingGesturesManagement = zBooleanValue2;
            locationComponentOptions.trackingInitialMoveThreshold = fFloatValue5;
            locationComponentOptions.trackingMultiFingerMoveThreshold = fFloatValue6;
            locationComponentOptions.trackingMultiFingerProtectedMoveArea = rectF;
            locationComponentOptions.layerAbove = str7;
            locationComponentOptions.layerBelow = str8;
            locationComponentOptions.bearingOnTop = z2;
            locationComponentOptions.trackingAnimationDurationMultiplier = fFloatValue7;
            locationComponentOptions.compassAnimationEnabled = zBooleanValue3;
            locationComponentOptions.accuracyAnimationEnabled = zBooleanValue4;
            locationComponentOptions.pulseEnabled = bool;
            locationComponentOptions.pulseFadeEnabled = bool2;
            locationComponentOptions.pulseColor = numValueOf;
            locationComponentOptions.pulseSingleDuration = f2;
            locationComponentOptions.pulseMaxRadius = f3;
            locationComponentOptions.pulseAlpha = f4;
            if (fFloatValue < 0.0f || fFloatValue > 1.0f) {
                throw new IllegalArgumentException("Accuracy alpha value must be between 0.0 and 1.0.");
            }
            if (fFloatValue2 < 0.0f) {
                throw new IllegalArgumentException("Invalid shadow size " + fFloatValue2 + ". Must be >= 0");
            }
            if (str7 != null && str8 != null) {
                throw new IllegalArgumentException("You cannot set both layerAbove and layerBelow options. Choose one or the other.");
            }
            if (bool == null) {
                String strConcat = (bool2 != null ? " pulseFadeEnabled" : "").concat(" pulseColor");
                if (f2 > 0.0f) {
                    strConcat = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strConcat, " pulseSingleDuration");
                }
                if (f3 > 0.0f) {
                    strConcat = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strConcat, " pulseMaxRadius");
                }
                if (f4 >= 0.0f && f4 <= 1.0f) {
                    strConcat = JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strConcat, " pulseAlpha");
                }
                if (!strConcat.isEmpty()) {
                    throw new IllegalStateException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("You've set up the following pulsing circle options but have not enabled the pulsing circle via the LocationComponentOptions builder:", strConcat, ". Enable the pulsing circle if you're going to set pulsing options."));
                }
            }
            return locationComponentOptions;
        }
    }

    @NonNull
    public static Builder builder(@NonNull Context context) {
        return createFromAttributes(context, R$style.maplibre_LocationComponent).toBuilder();
    }

    @NonNull
    public static LocationComponentOptions createFromAttributes(@NonNull Context context, @StyleRes int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, R$styleable.maplibre_LocationComponent);
        Builder builder = new Builder();
        builder.enableStaleState = Boolean.TRUE;
        builder.staleStateTimeout = 30000L;
        builder.maxZoomIconScale = Float.valueOf(1.0f);
        builder.minZoomIconScale = Float.valueOf(0.6f);
        int[] iArr = PADDING_DEFAULT;
        if (iArr == null) {
            throw new NullPointerException("Null padding");
        }
        builder.padding = iArr;
        builder.foregroundDrawable = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_foregroundDrawable, -1));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_foregroundTintColor)) {
            builder.foregroundTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_foregroundTintColor, -1));
        }
        builder.backgroundDrawable = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_backgroundDrawable, -1));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_backgroundTintColor)) {
            builder.backgroundTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_backgroundTintColor, -1));
        }
        builder.foregroundDrawableStale = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_foregroundDrawableStale, -1));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_foregroundStaleTintColor)) {
            builder.foregroundStaleTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_foregroundStaleTintColor, -1));
        }
        builder.backgroundDrawableStale = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_backgroundDrawableStale, -1));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_backgroundStaleTintColor)) {
            builder.backgroundStaleTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_backgroundStaleTintColor, -1));
        }
        builder.bearingDrawable = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_bearingDrawable, -1));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_bearingTintColor)) {
            builder.bearingTintColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_bearingTintColor, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_enableStaleState)) {
            builder.enableStaleState = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_enableStaleState, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_staleStateTimeout)) {
            builder.staleStateTimeout = Long.valueOf(typedArrayObtainStyledAttributes.getInteger(R$styleable.maplibre_LocationComponent_maplibre_staleStateTimeout, 30000));
        }
        builder.gpsDrawable = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R$styleable.maplibre_LocationComponent_maplibre_gpsDrawable, -1));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_LocationComponent_maplibre_elevation, 0.0f);
        builder.accuracyColor = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_accuracyColor, -1));
        builder.accuracyAlpha = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_accuracyAlpha, 0.15f));
        builder.elevation = Float.valueOf(dimension);
        builder.trackingGesturesManagement = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_trackingGesturesManagement, false));
        builder.trackingInitialMoveThreshold = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_LocationComponent_maplibre_trackingInitialMoveThreshold, context.getResources().getDimension(R$dimen.maplibre_locationComponentTrackingInitialMoveThreshold)));
        builder.trackingMultiFingerMoveThreshold = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(R$styleable.maplibre_LocationComponent_maplibre_trackingMultiFingerMoveThreshold, context.getResources().getDimension(R$dimen.maplibre_locationComponentTrackingMultiFingerMoveThreshold)));
        builder.padding = new int[]{typedArrayObtainStyledAttributes.getInt(R$styleable.maplibre_LocationComponent_maplibre_iconPaddingLeft, 0), typedArrayObtainStyledAttributes.getInt(R$styleable.maplibre_LocationComponent_maplibre_iconPaddingTop, 0), typedArrayObtainStyledAttributes.getInt(R$styleable.maplibre_LocationComponent_maplibre_iconPaddingRight, 0), typedArrayObtainStyledAttributes.getInt(R$styleable.maplibre_LocationComponent_maplibre_iconPaddingBottom, 0)};
        builder.layerAbove = typedArrayObtainStyledAttributes.getString(R$styleable.maplibre_LocationComponent_maplibre_layer_above);
        builder.layerBelow = typedArrayObtainStyledAttributes.getString(R$styleable.maplibre_LocationComponent_maplibre_layer_below);
        builder.bearingOnTop = typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_bearing_on_top, true);
        float f2 = typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_minZoomIconScale, 0.6f);
        float f3 = typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_maxZoomIconScale, 1.0f);
        builder.minZoomIconScale = Float.valueOf(f2);
        builder.maxZoomIconScale = Float.valueOf(f3);
        builder.trackingAnimationDurationMultiplier = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_trackingAnimationDurationMultiplier, 1.1f));
        builder.compassAnimationEnabled = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_compassAnimationEnabled, true));
        builder.accuracyAnimationEnabled = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_accuracyAnimationEnabled, true));
        builder.pulseEnabled = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleEnabled, false));
        builder.pulseFadeEnabled = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleFadeEnabled, true));
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleColor)) {
            builder.pulseColor = typedArrayObtainStyledAttributes.getColor(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleColor, -1);
        }
        builder.pulseSingleDuration = typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleDuration, 2300.0f);
        builder.pulseMaxRadius = typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleRadius, 35.0f);
        builder.pulseAlpha = typedArrayObtainStyledAttributes.getFloat(R$styleable.maplibre_LocationComponent_maplibre_pulsingLocationCircleAlpha, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        return builder.build();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LocationComponentOptions locationComponentOptions = (LocationComponentOptions) obj;
        String str = locationComponentOptions.layerBelow;
        Integer num = locationComponentOptions.pulseColor;
        String str2 = locationComponentOptions.layerAbove;
        Integer num2 = locationComponentOptions.backgroundStaleTintColor;
        Integer num3 = locationComponentOptions.foregroundStaleTintColor;
        Integer num4 = locationComponentOptions.backgroundTintColor;
        Integer num5 = locationComponentOptions.foregroundTintColor;
        Integer num6 = locationComponentOptions.bearingTintColor;
        String str3 = locationComponentOptions.bearingName;
        String str4 = locationComponentOptions.backgroundName;
        String str5 = locationComponentOptions.foregroundName;
        String str6 = locationComponentOptions.gpsName;
        String str7 = locationComponentOptions.foregroundStaleName;
        String str8 = locationComponentOptions.backgroundStaleName;
        RectF rectF = locationComponentOptions.trackingMultiFingerProtectedMoveArea;
        if (Float.compare(locationComponentOptions.accuracyAlpha, this.accuracyAlpha) != 0 || this.accuracyColor != locationComponentOptions.accuracyColor || this.backgroundDrawableStale != locationComponentOptions.backgroundDrawableStale || this.foregroundDrawableStale != locationComponentOptions.foregroundDrawableStale || this.gpsDrawable != locationComponentOptions.gpsDrawable || this.foregroundDrawable != locationComponentOptions.foregroundDrawable || this.backgroundDrawable != locationComponentOptions.backgroundDrawable || this.bearingDrawable != locationComponentOptions.bearingDrawable || Float.compare(locationComponentOptions.elevation, this.elevation) != 0 || this.enableStaleState != locationComponentOptions.enableStaleState || this.staleStateTimeout != locationComponentOptions.staleStateTimeout || Float.compare(locationComponentOptions.maxZoomIconScale, this.maxZoomIconScale) != 0 || Float.compare(locationComponentOptions.minZoomIconScale, this.minZoomIconScale) != 0 || this.trackingGesturesManagement != locationComponentOptions.trackingGesturesManagement || Float.compare(locationComponentOptions.trackingInitialMoveThreshold, this.trackingInitialMoveThreshold) != 0 || Float.compare(locationComponentOptions.trackingMultiFingerMoveThreshold, this.trackingMultiFingerMoveThreshold) != 0 || Float.compare(locationComponentOptions.trackingAnimationDurationMultiplier, this.trackingAnimationDurationMultiplier) != 0) {
            return false;
        }
        RectF rectF2 = this.trackingMultiFingerProtectedMoveArea;
        if (rectF2 == null ? rectF != null : !rectF2.equals(rectF)) {
            return false;
        }
        if (this.compassAnimationEnabled != locationComponentOptions.compassAnimationEnabled || this.accuracyAnimationEnabled != locationComponentOptions.accuracyAnimationEnabled) {
            return false;
        }
        String str9 = this.backgroundStaleName;
        if (str9 == null ? str8 != null : !str9.equals(str8)) {
            return false;
        }
        String str10 = this.foregroundStaleName;
        if (str10 == null ? str7 != null : !str10.equals(str7)) {
            return false;
        }
        String str11 = this.gpsName;
        if (str11 == null ? str6 != null : !str11.equals(str6)) {
            return false;
        }
        String str12 = this.foregroundName;
        if (str12 == null ? str5 != null : !str12.equals(str5)) {
            return false;
        }
        String str13 = this.backgroundName;
        if (str13 == null ? str4 != null : !str13.equals(str4)) {
            return false;
        }
        String str14 = this.bearingName;
        if (str14 == null ? str3 != null : !str14.equals(str3)) {
            return false;
        }
        Integer num7 = this.bearingTintColor;
        if (num7 == null ? num6 != null : !num7.equals(num6)) {
            return false;
        }
        Integer num8 = this.foregroundTintColor;
        if (num8 == null ? num5 != null : !num8.equals(num5)) {
            return false;
        }
        Integer num9 = this.backgroundTintColor;
        if (num9 == null ? num4 != null : !num9.equals(num4)) {
            return false;
        }
        Integer num10 = this.foregroundStaleTintColor;
        if (num10 == null ? num3 != null : !num10.equals(num3)) {
            return false;
        }
        Integer num11 = this.backgroundStaleTintColor;
        if (num11 == null ? num2 != null : !num11.equals(num2)) {
            return false;
        }
        if (!Arrays.equals(this.padding, locationComponentOptions.padding)) {
            return false;
        }
        String str15 = this.layerAbove;
        if (str15 == null ? str2 != null : !str15.equals(str2)) {
            return false;
        }
        if (this.bearingOnTop != locationComponentOptions.bearingOnTop || this.pulseEnabled != locationComponentOptions.pulseEnabled || this.pulseFadeEnabled != locationComponentOptions.pulseFadeEnabled) {
            return false;
        }
        Integer num12 = this.pulseColor;
        if (num12 == null ? num != null : !num12.equals(num)) {
            return false;
        }
        if (Float.compare(locationComponentOptions.pulseSingleDuration, this.pulseSingleDuration) != 0 || Float.compare(locationComponentOptions.pulseMaxRadius, this.pulseMaxRadius) != 0 || Float.compare(locationComponentOptions.pulseAlpha, this.pulseAlpha) != 0) {
            return false;
        }
        String str16 = this.layerBelow;
        if (str16 != null) {
            return str16.equals(str);
        }
        return str == null;
    }

    public final int hashCode() {
        float f2 = this.accuracyAlpha;
        int iFloatToIntBits = (((((f2 != 0.0f ? Float.floatToIntBits(f2) : 0) * 31) + this.accuracyColor) * 31) + this.backgroundDrawableStale) * 31;
        String str = this.backgroundStaleName;
        int iHashCode = (((iFloatToIntBits + (str != null ? str.hashCode() : 0)) * 31) + this.foregroundDrawableStale) * 31;
        String str2 = this.foregroundStaleName;
        int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.gpsDrawable) * 31;
        String str3 = this.gpsName;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.foregroundDrawable) * 31;
        String str4 = this.foregroundName;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.backgroundDrawable) * 31;
        String str5 = this.backgroundName;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.bearingDrawable) * 31;
        String str6 = this.bearingName;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Integer num = this.bearingTintColor;
        int iHashCode7 = (iHashCode6 + (num != null ? num.hashCode() : 0)) * 31;
        Integer num2 = this.foregroundTintColor;
        int iHashCode8 = (iHashCode7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Integer num3 = this.backgroundTintColor;
        int iHashCode9 = (iHashCode8 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Integer num4 = this.foregroundStaleTintColor;
        int iHashCode10 = (iHashCode9 + (num4 != null ? num4.hashCode() : 0)) * 31;
        Integer num5 = this.backgroundStaleTintColor;
        int iHashCode11 = (iHashCode10 + (num5 != null ? num5.hashCode() : 0)) * 31;
        float f3 = this.elevation;
        int iFloatToIntBits2 = (((iHashCode11 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31) + (this.enableStaleState ? 1 : 0)) * 31;
        long j2 = this.staleStateTimeout;
        int iHashCode12 = (Arrays.hashCode(this.padding) + ((iFloatToIntBits2 + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31;
        float f4 = this.maxZoomIconScale;
        int iFloatToIntBits3 = (iHashCode12 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.minZoomIconScale;
        int iFloatToIntBits4 = (((iFloatToIntBits3 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31) + (this.trackingGesturesManagement ? 1 : 0)) * 31;
        float f6 = this.trackingInitialMoveThreshold;
        int iFloatToIntBits5 = (iFloatToIntBits4 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
        float f7 = this.trackingMultiFingerMoveThreshold;
        int iFloatToIntBits6 = (iFloatToIntBits5 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
        RectF rectF = this.trackingMultiFingerProtectedMoveArea;
        int iHashCode13 = (iFloatToIntBits6 + (rectF != null ? rectF.hashCode() : 0)) * 31;
        String str7 = this.layerAbove;
        int iHashCode14 = (iHashCode13 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.layerBelow;
        int iHashCode15 = (((iHashCode14 + (str8 != null ? str8.hashCode() : 0)) * 31) + (this.bearingOnTop ? 1 : 0)) * 31;
        float f8 = this.trackingAnimationDurationMultiplier;
        int iFloatToIntBits7 = ((this.pulseFadeEnabled.booleanValue() ? 1 : 0) + (((this.pulseEnabled.booleanValue() ? 1 : 0) + ((((((iHashCode15 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31) + (this.compassAnimationEnabled ? 1 : 0)) * 31) + (this.accuracyAnimationEnabled ? 1 : 0)) * 31)) * 31)) * 31;
        Integer num6 = this.pulseColor;
        int iHashCode16 = (iFloatToIntBits7 + (num6 != null ? num6.hashCode() : 0)) * 31;
        float f9 = this.pulseSingleDuration;
        int iFloatToIntBits8 = (iHashCode16 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
        float f10 = this.pulseMaxRadius;
        int iFloatToIntBits9 = (iFloatToIntBits8 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.pulseAlpha;
        return iFloatToIntBits9 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
    }

    @NonNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.accuracyAlpha = Float.valueOf(this.accuracyAlpha);
        builder.accuracyColor = Integer.valueOf(this.accuracyColor);
        builder.backgroundDrawableStale = Integer.valueOf(this.backgroundDrawableStale);
        builder.backgroundStaleName = this.backgroundStaleName;
        builder.foregroundDrawableStale = Integer.valueOf(this.foregroundDrawableStale);
        builder.foregroundStaleName = this.foregroundStaleName;
        builder.gpsDrawable = Integer.valueOf(this.gpsDrawable);
        builder.gpsName = this.gpsName;
        builder.foregroundDrawable = Integer.valueOf(this.foregroundDrawable);
        builder.foregroundName = this.foregroundName;
        builder.backgroundDrawable = Integer.valueOf(this.backgroundDrawable);
        builder.backgroundName = this.backgroundName;
        builder.bearingDrawable = Integer.valueOf(this.bearingDrawable);
        builder.bearingName = this.bearingName;
        builder.bearingTintColor = this.bearingTintColor;
        builder.foregroundTintColor = this.foregroundTintColor;
        builder.backgroundTintColor = this.backgroundTintColor;
        builder.foregroundStaleTintColor = this.foregroundStaleTintColor;
        builder.backgroundStaleTintColor = this.backgroundStaleTintColor;
        builder.elevation = Float.valueOf(this.elevation);
        builder.enableStaleState = Boolean.valueOf(this.enableStaleState);
        builder.staleStateTimeout = Long.valueOf(this.staleStateTimeout);
        builder.padding = this.padding;
        builder.maxZoomIconScale = Float.valueOf(this.maxZoomIconScale);
        builder.minZoomIconScale = Float.valueOf(this.minZoomIconScale);
        builder.trackingGesturesManagement = Boolean.valueOf(this.trackingGesturesManagement);
        builder.trackingInitialMoveThreshold = Float.valueOf(this.trackingInitialMoveThreshold);
        builder.trackingMultiFingerMoveThreshold = Float.valueOf(this.trackingMultiFingerMoveThreshold);
        builder.trackingMultiFingerProtectedMoveArea = this.trackingMultiFingerProtectedMoveArea;
        builder.layerAbove = this.layerAbove;
        builder.layerBelow = this.layerBelow;
        builder.bearingOnTop = this.bearingOnTop;
        builder.trackingAnimationDurationMultiplier = Float.valueOf(this.trackingAnimationDurationMultiplier);
        builder.compassAnimationEnabled = Boolean.valueOf(this.compassAnimationEnabled);
        builder.accuracyAnimationEnabled = Boolean.valueOf(this.accuracyAnimationEnabled);
        builder.pulseEnabled = this.pulseEnabled;
        builder.pulseFadeEnabled = this.pulseFadeEnabled;
        builder.pulseColor = this.pulseColor.intValue();
        builder.pulseSingleDuration = this.pulseSingleDuration;
        builder.pulseMaxRadius = this.pulseMaxRadius;
        builder.pulseAlpha = this.pulseAlpha;
        return builder;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationComponentOptions{accuracyAlpha=");
        sb.append(this.accuracyAlpha);
        sb.append(", accuracyColor=");
        sb.append(this.accuracyColor);
        sb.append(", backgroundDrawableStale=");
        sb.append(this.backgroundDrawableStale);
        sb.append(", backgroundStaleName=");
        sb.append(this.backgroundStaleName);
        sb.append(", foregroundDrawableStale=");
        sb.append(this.foregroundDrawableStale);
        sb.append(", foregroundStaleName=");
        sb.append(this.foregroundStaleName);
        sb.append(", gpsDrawable=");
        sb.append(this.gpsDrawable);
        sb.append(", gpsName=");
        sb.append(this.gpsName);
        sb.append(", foregroundDrawable=");
        sb.append(this.foregroundDrawable);
        sb.append(", foregroundName=");
        sb.append(this.foregroundName);
        sb.append(", backgroundDrawable=");
        sb.append(this.backgroundDrawable);
        sb.append(", backgroundName=");
        sb.append(this.backgroundName);
        sb.append(", bearingDrawable=");
        sb.append(this.bearingDrawable);
        sb.append(", bearingName=");
        sb.append(this.bearingName);
        sb.append(", bearingTintColor=");
        sb.append(this.bearingTintColor);
        sb.append(", foregroundTintColor=");
        sb.append(this.foregroundTintColor);
        sb.append(", backgroundTintColor=");
        sb.append(this.backgroundTintColor);
        sb.append(", foregroundStaleTintColor=");
        sb.append(this.foregroundStaleTintColor);
        sb.append(", backgroundStaleTintColor=");
        sb.append(this.backgroundStaleTintColor);
        sb.append(", elevation=");
        sb.append(this.elevation);
        sb.append(", enableStaleState=");
        sb.append(this.enableStaleState);
        sb.append(", staleStateTimeout=");
        sb.append(this.staleStateTimeout);
        sb.append(", padding=");
        sb.append(Arrays.toString(this.padding));
        sb.append(", maxZoomIconScale=");
        sb.append(this.maxZoomIconScale);
        sb.append(", minZoomIconScale=");
        sb.append(this.minZoomIconScale);
        sb.append(", trackingGesturesManagement=");
        sb.append(this.trackingGesturesManagement);
        sb.append(", trackingInitialMoveThreshold=");
        sb.append(this.trackingInitialMoveThreshold);
        sb.append(", trackingMultiFingerMoveThreshold=");
        sb.append(this.trackingMultiFingerMoveThreshold);
        sb.append(", trackingMultiFingerProtectedMoveArea=");
        sb.append(this.trackingMultiFingerProtectedMoveArea);
        sb.append(", layerAbove=");
        sb.append(this.layerAbove);
        sb.append("layerBelow=");
        sb.append(this.layerBelow);
        sb.append("bearingOnTop=");
        sb.append(this.bearingOnTop);
        sb.append("trackingAnimationDurationMultiplier=");
        sb.append(this.trackingAnimationDurationMultiplier);
        sb.append("pulseEnabled=");
        sb.append(this.pulseEnabled);
        sb.append("pulseFadeEnabled=");
        sb.append(this.pulseFadeEnabled);
        sb.append("pulseColor=");
        sb.append(this.pulseColor);
        sb.append("pulseSingleDuration=");
        sb.append(this.pulseSingleDuration);
        sb.append("pulseMaxRadius=");
        sb.append(this.pulseMaxRadius);
        sb.append("pulseAlpha=");
        return D$$ExternalSyntheticOutline1.m(sb, VectorFormat.DEFAULT_SUFFIX, this.pulseAlpha);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.accuracyAlpha);
        parcel.writeInt(this.accuracyColor);
        parcel.writeInt(this.backgroundDrawableStale);
        parcel.writeString(this.backgroundStaleName);
        parcel.writeInt(this.foregroundDrawableStale);
        parcel.writeString(this.foregroundStaleName);
        parcel.writeInt(this.gpsDrawable);
        parcel.writeString(this.gpsName);
        parcel.writeInt(this.foregroundDrawable);
        parcel.writeString(this.foregroundName);
        parcel.writeInt(this.backgroundDrawable);
        parcel.writeString(this.backgroundName);
        parcel.writeInt(this.bearingDrawable);
        parcel.writeString(this.bearingName);
        parcel.writeValue(this.bearingTintColor);
        parcel.writeValue(this.foregroundTintColor);
        parcel.writeValue(this.backgroundTintColor);
        parcel.writeValue(this.foregroundStaleTintColor);
        parcel.writeValue(this.backgroundStaleTintColor);
        parcel.writeFloat(this.elevation);
        parcel.writeByte(this.enableStaleState ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.staleStateTimeout);
        parcel.writeIntArray(this.padding);
        parcel.writeFloat(this.maxZoomIconScale);
        parcel.writeFloat(this.minZoomIconScale);
        parcel.writeByte(this.trackingGesturesManagement ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.trackingInitialMoveThreshold);
        parcel.writeFloat(this.trackingMultiFingerMoveThreshold);
        parcel.writeParcelable(this.trackingMultiFingerProtectedMoveArea, i2);
        parcel.writeString(this.layerAbove);
        parcel.writeString(this.layerBelow);
        parcel.writeByte(this.bearingOnTop ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.trackingAnimationDurationMultiplier);
        parcel.writeByte(this.compassAnimationEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.accuracyAnimationEnabled ? (byte) 1 : (byte) 0);
        parcel.writeValue(this.pulseEnabled);
        parcel.writeValue(this.pulseFadeEnabled);
        parcel.writeValue(this.pulseColor);
        parcel.writeFloat(this.pulseSingleDuration);
        parcel.writeFloat(this.pulseMaxRadius);
        parcel.writeFloat(this.pulseAlpha);
    }
}
