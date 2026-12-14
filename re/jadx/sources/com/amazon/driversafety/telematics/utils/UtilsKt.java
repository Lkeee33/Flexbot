package com.amazon.driversafety.telematics.utils;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a \u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"stringByAdding", "", "prefix", "suffix", "separator", "DriverSafetyTelemetryAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class UtilsKt {
    public static final String stringByAdding(String str, String suffix, String separator) {
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(separator, "separator");
        return str != null ? Exif$$ExternalSyntheticOutline0.m(str, separator, suffix) : suffix;
    }
}
