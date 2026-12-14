package org.maplibre.android.http;

import androidx.annotation.NonNull;
import com.amazon.coral.profiler.ProfilerCategory;
import com.amazon.device.crashmanager.processor.JavaCrashArtifactProcessor$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes21.dex */
public class HttpRequestUrl {
    private HttpRequestUrl() {
    }

    public static String buildResourceUrl(@NonNull String str, String str2, int i2, boolean z2) {
        if (!isValidMapboxEndpoint(str)) {
            return str2;
        }
        String strM = i2 == 0 ? JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str2, ProfilerCategory.UNKNOWN) : JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(str2, "&");
        return z2 ? JavaCrashArtifactProcessor$$ExternalSyntheticOutline0.m(strM, "offline=true") : strM;
    }

    private static boolean isValidMapboxEndpoint(String str) {
        return str.equals("mapbox.com") || str.endsWith(".mapbox.com") || str.equals("mapbox.cn") || str.endsWith(".mapbox.cn");
    }
}
