package org.maplibre.android.style.sources;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonObject;
import org.maplibre.android.LibraryLoader;
import org.maplibre.android.utils.ThreadUtils;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Source {
    private static final String TAG = "Mbgl-Source";
    protected boolean detached;

    @Keep
    private long nativePtr;

    static {
        LibraryLoader.load();
    }

    public Source() {
        checkThread();
    }

    @Keep
    public Source(long j2) {
        checkThread();
        this.nativePtr = j2;
    }

    public void checkThread() {
        ThreadUtils.checkThread(TAG);
    }

    @NonNull
    public String getAttribution() {
        checkThread();
        return nativeGetAttribution();
    }

    @NonNull
    public String getId() {
        checkThread();
        return nativeGetId();
    }

    @Nullable
    public Integer getMaxOverscaleFactorForParentTiles() {
        return nativeGetMaxOverscaleFactorForParentTiles();
    }

    @NonNull
    public Long getMinimumTileUpdateInterval() {
        return nativeGetMinimumTileUpdateInterval();
    }

    public long getNativePtr() {
        return this.nativePtr;
    }

    @Nullable
    public Integer getPrefetchZoomDelta() {
        return nativeGetPrefetchZoomDelta();
    }

    @NonNull
    public Boolean isVolatile() {
        return nativeIsVolatile();
    }

    @NonNull
    @Keep
    public native String nativeGetAttribution();

    @Nullable
    @Keep
    public native JsonObject nativeGetFeatureState(@Nullable String str, @NonNull String str2);

    @NonNull
    @Keep
    public native String nativeGetId();

    @NonNull
    @Keep
    public native Integer nativeGetMaxOverscaleFactorForParentTiles();

    @NonNull
    @Keep
    public native Long nativeGetMinimumTileUpdateInterval();

    @NonNull
    @Keep
    public native Integer nativeGetPrefetchZoomDelta();

    @NonNull
    @Keep
    public native Boolean nativeIsVolatile();

    @Keep
    public native boolean nativeRemoveFeatureState(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @Keep
    public native boolean nativeSetFeatureState(@Nullable String str, @NonNull String str2, @NonNull JsonObject jsonObject);

    @Keep
    public native void nativeSetMaxOverscaleFactorForParentTiles(@Nullable Integer num);

    @Keep
    public native void nativeSetMinimumTileUpdateInterval(@NonNull Long l2);

    @Keep
    public native void nativeSetPrefetchZoomDelta(@Nullable Integer num);

    @Keep
    public native void nativeSetVolatile(@NonNull Boolean bool);

    public void setDetached() {
        this.detached = true;
    }

    public void setMaxOverscaleFactorForParentTiles(@Nullable Integer num) {
        nativeSetMaxOverscaleFactorForParentTiles(num);
    }

    public void setMinimumTileUpdateInterval(Long l2) {
        nativeSetMinimumTileUpdateInterval(l2);
    }

    public void setPrefetchZoomDelta(@Nullable Integer num) {
        nativeSetPrefetchZoomDelta(num);
    }

    public void setVolatile(Boolean bool) {
        nativeSetVolatile(bool);
    }
}
