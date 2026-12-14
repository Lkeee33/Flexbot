package com.google.android.play.core.appupdate;

import android.content.Context;
import com.scandit.datacapture.barcode.internal.module.ar.ui.NativeBarcodeArViewSettings;
import com.scandit.datacapture.tools.internal.sdk.GuavaMapMakerProxyCache;
import com.scandit.datacapture.tools.internal.sdk.ProxyCacheKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzi {
    public final Object zza;

    public zzi(Context context) {
        this.zza = context;
    }

    public zzi(NativeBarcodeArViewSettings _NativeBarcodeArViewSettings) {
        GuavaMapMakerProxyCache proxyCache = ProxyCacheKt.getGlobalProxyCache();
        Intrinsics.checkNotNullParameter(_NativeBarcodeArViewSettings, "_NativeBarcodeArViewSettings");
        Intrinsics.checkNotNullParameter(proxyCache, "proxyCache");
        this.zza = _NativeBarcodeArViewSettings;
    }
}
