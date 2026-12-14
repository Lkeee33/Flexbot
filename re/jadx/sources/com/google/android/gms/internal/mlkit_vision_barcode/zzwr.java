package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzwr {
    public final TelemetryLoggingClient zza;
    public final AtomicLong zzb = new AtomicLong(-1);

    @VisibleForTesting
    public zzwr(Context context) {
        TelemetryLoggingOptions.Builder builder = TelemetryLoggingOptions.builder();
        builder.zaa = "mlkit:vision";
        this.zza = TelemetryLogging.getClient(context, new TelemetryLoggingOptions(builder.zaa));
    }

    public static zzwr zza(Context context) {
        return new zzwr(context);
    }
}
