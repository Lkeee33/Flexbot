package org.maplibre.android.style.layers;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import org.maplibre.android.LibraryLoader;
import org.maplibre.android.style.expressions.Expression;
import org.maplibre.android.style.types.Formatted;
import org.maplibre.android.utils.ThreadUtils;

/* JADX INFO: loaded from: classes21.dex */
public abstract class Layer {
    private static final String TAG = "Mbgl-Layer";
    public boolean detached;

    @Keep
    private boolean invalidated;

    @Keep
    private long nativePtr;

    static {
        LibraryLoader.load();
    }

    public Layer() {
        checkThread();
    }

    @Keep
    public Layer(long j2) {
        checkThread();
        this.nativePtr = j2;
    }

    public static void checkThread() {
        ThreadUtils.checkThread(TAG);
    }

    @Keep
    public native void finalize() throws Throwable;

    @NonNull
    public final String getId() {
        checkThread();
        return nativeGetId();
    }

    public final long getNativePtr() {
        return this.nativePtr;
    }

    @Nullable
    @Keep
    public native JsonElement nativeGetFilter();

    @NonNull
    @Keep
    public native String nativeGetId();

    @Keep
    public native float nativeGetMaxZoom();

    @Keep
    public native float nativeGetMinZoom();

    @NonNull
    @Keep
    public native String nativeGetSourceId();

    @NonNull
    @Keep
    public native String nativeGetSourceLayer();

    @NonNull
    @Keep
    public native Object nativeGetVisibility();

    @Keep
    public native void nativeSetFilter(Object[] objArr);

    @Keep
    public native void nativeSetLayoutProperty(String str, Object obj);

    @Keep
    public native void nativeSetMaxZoom(float f2);

    @Keep
    public native void nativeSetMinZoom(float f2);

    @Keep
    public native void nativeSetPaintProperty(String str, Object obj);

    @Keep
    public native void nativeSetSourceLayer(String str);

    public final void setMaxZoom(float f2) {
        checkThread();
        nativeSetMaxZoom(f2);
    }

    public final void setMinZoom(float f2) {
        checkThread();
        nativeSetMinZoom(f2);
    }

    public final void setProperties(@NonNull PropertyValue<?>... propertyValueArr) {
        if (this.detached) {
            return;
        }
        checkThread();
        if (propertyValueArr.length == 0) {
            return;
        }
        for (PropertyValue<?> propertyValue : propertyValueArr) {
            Object array = propertyValue.value;
            String str = propertyValue.name;
            if (array instanceof Expression) {
                array = ((Expression) array).toArray();
            } else if (array instanceof Formatted) {
                array = ((Formatted) array).toArray();
            }
            if (propertyValue instanceof PaintPropertyValue) {
                nativeSetPaintProperty(str, array);
            } else {
                nativeSetLayoutProperty(str, array);
            }
        }
    }
}
