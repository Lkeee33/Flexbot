package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;
import androidx.collection.SieveCacheKt;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes8.dex */
public class zzlx implements Closeable {
    private static final Map zza = new HashMap();
    public int zzc;
    public long zze;
    public long zzf;
    public long zzg = SieveCacheKt.NodeLinkMask;
    public long zzh = SieveCacheKt.NodeMetaAndPreviousMask;

    public zzlx(String str) {
    }

    public static zzlx zze(String str) {
        zzmw.zza();
        if (!zzmw.zzb()) {
            return zzlv.zza;
        }
        Map map = zza;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new zzlx("detectorTaskWithResource#run"));
        }
        return (zzlx) map.get("detectorTaskWithResource#run");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j2 = this.zze;
        if (j2 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        zzd(j2);
    }

    public void zzb() {
        this.zze = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    public void zzc(long j2) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j3 = this.zzf;
        if (j3 != 0 && jElapsedRealtimeNanos - j3 >= 1000000) {
            this.zzc = 0;
            this.zze = 0L;
            this.zzg = SieveCacheKt.NodeLinkMask;
            this.zzh = SieveCacheKt.NodeMetaAndPreviousMask;
        }
        this.zzf = jElapsedRealtimeNanos;
        this.zzc++;
        this.zzg = Math.min(this.zzg, j2);
        this.zzh = Math.max(this.zzh, j2);
        if (this.zzc % 50 == 0) {
            Locale locale = Locale.US;
            zzmw.zza();
        }
        if (this.zzc % 500 == 0) {
            this.zzc = 0;
            this.zze = 0L;
            this.zzg = SieveCacheKt.NodeLinkMask;
            this.zzh = SieveCacheKt.NodeMetaAndPreviousMask;
        }
    }

    public void zzd(long j2) {
        zzc((SystemClock.elapsedRealtimeNanos() / 1000) - j2);
    }
}
