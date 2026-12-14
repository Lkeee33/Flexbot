package com.amazon.rabbit.android.presentation.core;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraPermissionHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/core/CameraPermissionHelper;", "", "<init>", "()V", "shouldGrantCameraPermission", "", "origin", "Landroid/net/Uri;", "permittedHosts", "", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CameraPermissionHelper {
    public static final int $stable = 0;
    public static final CameraPermissionHelper INSTANCE = new CameraPermissionHelper();

    private CameraPermissionHelper() {
    }

    public final boolean shouldGrantCameraPermission(Uri origin, Set<String> permittedHosts) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(permittedHosts, "permittedHosts");
        String host = origin.getHost();
        String scheme = origin.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return host != null && Intrinsics.areEqual(lowerCase, "https") && permittedHosts.contains(host);
    }
}
