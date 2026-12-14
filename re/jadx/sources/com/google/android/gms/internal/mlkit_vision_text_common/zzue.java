package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.1.0 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzue {
    public final TelemetryLoggingClient zza;
    public final AtomicLong zzb = new AtomicLong(-1);

    @VisibleForTesting
    public zzue(Context context) {
        TelemetryLoggingOptions.Builder builder = TelemetryLoggingOptions.builder();
        builder.zaa = "mlkit:vision";
        this.zza = TelemetryLogging.getClient(context, new TelemetryLoggingOptions(builder.zaa));
    }

    public static zzue zza(Context context) {
        return new zzue(context);
    }
}
