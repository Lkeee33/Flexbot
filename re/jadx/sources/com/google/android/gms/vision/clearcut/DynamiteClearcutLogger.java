package com.google.android.gms.vision.clearcut;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.gms.internal.vision.zzdu;
import com.google.android.gms.vision.L;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public class DynamiteClearcutLogger {
    private static final ThreadPoolExecutor zzbo = new ThreadPoolExecutor(1, 2, 2, TimeUnit.SECONDS, new LinkedBlockingQueue(10), new ThreadPoolExecutor.DiscardPolicy());
    private zzb zzbp = new zzb();
    private VisionClearcutLogger zzbq;

    public DynamiteClearcutLogger(Context context) {
        this.zzbq = new VisionClearcutLogger(context);
    }

    public final void zza(int i2, zzdu zzduVar) {
        if (i2 == 3) {
            zzb zzbVar = this.zzbp;
            synchronized (zzbVar.lock) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (zzbVar.zzbv + zzbVar.zzbu > jCurrentTimeMillis) {
                    L.zza("Skipping image analysis log due to rate limiting", new Object[0]);
                    return;
                }
                zzbVar.zzbv = jCurrentTimeMillis;
            }
        }
        zzbo.execute(new zza(this, i2, zzduVar));
    }
}
