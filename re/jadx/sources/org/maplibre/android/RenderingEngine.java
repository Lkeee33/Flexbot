package org.maplibre.android;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes21.dex */
@Keep
public final class RenderingEngine {
    private static volatile Type currentType = Type.OPENGL;

    public enum Type {
        OPENGL,
        VULKAN
    }

    private RenderingEngine() {
    }

    @NonNull
    public static Type getCurrentType() {
        return currentType;
    }

    @NonNull
    public static Type getDefaultRenderingEngine(@NonNull Context context) {
        return Type.OPENGL;
    }

    public static void setCurrentType(@NonNull Type type) {
        if (MapLibre.hasInstance()) {
            throw new IllegalStateException("RenderingEngine.setCurrentType() must be called before MapLibre.getInstance().");
        }
        Type type2 = Type.OPENGL;
        if (type == type2) {
            currentType = type;
            return;
        }
        throw new UnsupportedOperationException("This MapLibre Android build supports only " + type2 + ". Use the multiBackend flavor to switch backends at runtime.");
    }
}
