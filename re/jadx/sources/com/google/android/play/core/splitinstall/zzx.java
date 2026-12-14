package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.play.core.listener.StateUpdatedListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzx extends com.google.android.play.core.splitinstall.internal.zzs {

    @Nullable
    private static zzx zzc;
    public final Handler zzd;
    public final zzg zze;
    public final LinkedHashSet zzf;

    @VisibleForTesting
    public zzx(Context context, zzo zzoVar) {
        super(new com.google.android.play.core.splitinstall.internal.zzu("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.zzd = new Handler(Looper.getMainLooper());
        this.zzf = new LinkedHashSet();
        this.zze = zzoVar;
    }

    public static synchronized zzx zzg(Context context) {
        try {
            if (zzc == null) {
                zzc = new zzx(context, zzo.INSTANCE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzc;
    }

    public final synchronized void zzk(SplitInstallSessionState splitInstallSessionState) {
        try {
            Iterator it = new LinkedHashSet(this.zzf).iterator();
            while (it.hasNext()) {
                ((SplitInstallStateUpdatedListener) it.next()).onStateUpdate(splitInstallSessionState);
            }
            synchronized (this) {
                Iterator it2 = new HashSet(this.zzb).iterator();
                while (it2.hasNext()) {
                    ((StateUpdatedListener) it2.next()).onStateUpdate(splitInstallSessionState);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
