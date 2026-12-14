package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;

/* JADX INFO: compiled from: ResourceReader.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public final class MissingResourceException extends Exception {
    public static final int $stable = 8;

    public MissingResourceException(String str) {
        super(CursorUtil$$ExternalSyntheticOutline0.m(str, RabbitGeoStudioLaunchContext.PARAM_PATH, "Missing resource with path: ", str));
    }
}
