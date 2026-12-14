package com.google.android.gms.internal.playcore_age_signals;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:age-signals@@0.0.2 */
/* JADX INFO: loaded from: classes10.dex */
public final class zzo {
    private static final Map zza = new HashMap();
    public final Context zzb;
    public final zzd zzc;
    public boolean zzh;
    public final Intent zzi;

    @Nullable
    public zzm zzm;

    @Nullable
    public IInterface zzn;
    public final ArrayList zze = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet zzf = new HashSet();
    public final Object zzg = new Object();
    public final zzf zzk = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.playcore_age_signals.zzf
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzo.zzj(this.zza);
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger zzl = new AtomicInteger(0);
    public final String zzd = "AgeSignalsService";
    public final WeakReference zzj = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.playcore_age_signals.zzf] */
    public zzo(Context context, zzd zzdVar, Intent intent) {
        this.zzb = context;
        this.zzc = zzdVar;
        this.zzi = intent;
    }

    public static void zzj(zzo zzoVar) {
        zzd zzdVar = zzoVar.zzc;
        zzdVar.zzc("reportBinderDeath", new Object[0]);
        zzj zzjVar = (zzj) zzoVar.zzj.get();
        if (zzjVar != null) {
            zzdVar.zzc("calling onBinderDied", new Object[0]);
            zzjVar.zza();
        } else {
            zzdVar.zzc("%s : Binder has died.", zzoVar.zzd);
            ArrayList arrayList = zzoVar.zze;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((zze) it.next()).zza(new RemoteException(String.valueOf(zzoVar.zzd).concat(" : Binder has died.")));
            }
            arrayList.clear();
        }
        synchronized (zzoVar.zzg) {
            HashSet hashSet = zzoVar.zzf;
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((TaskCompletionSource) it2.next()).trySetException(new RemoteException(String.valueOf(zzoVar.zzd).concat(" : Binder has died.")));
            }
            hashSet.clear();
        }
    }

    public static /* synthetic */ void zzk(zzo zzoVar, TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (zzoVar.zzg) {
            zzoVar.zzf.remove(taskCompletionSource);
        }
    }

    public static void zzo(zzo zzoVar, TaskCompletionSource taskCompletionSource) {
        zzoVar.zzf.add(taskCompletionSource);
        taskCompletionSource.zza.addOnCompleteListener(new zzg(zzoVar, taskCompletionSource));
    }

    public static void zzp(zzo zzoVar) {
        HashSet hashSet = zzoVar.zzf;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(zzoVar.zzd).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }

    public static /* bridge */ /* synthetic */ void zzq(zzo zzoVar, zze zzeVar) {
        IInterface iInterface = zzoVar.zzn;
        ArrayList arrayList = zzoVar.zze;
        zzd zzdVar = zzoVar.zzc;
        if (iInterface != null || zzoVar.zzh) {
            if (!zzoVar.zzh) {
                zzeVar.run();
                return;
            } else {
                zzdVar.zzc("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zzeVar);
                return;
            }
        }
        zzdVar.zzc("Initiate binding to the service.", new Object[0]);
        arrayList.add(zzeVar);
        zzm zzmVar = new zzm(zzoVar);
        zzoVar.zzm = zzmVar;
        zzoVar.zzh = true;
        if (zzoVar.zzb.bindService(zzoVar.zzi, zzmVar, 1)) {
            return;
        }
        zzdVar.zzc("Failed to bind to the service.", new Object[0]);
        zzoVar.zzh = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zza(new zzp());
        }
        arrayList.clear();
    }

    public static /* bridge */ /* synthetic */ void zzr(zzo zzoVar) {
        zzoVar.zzc.zzc("linkToDeath", new Object[0]);
        try {
            zzoVar.zzn.asBinder().linkToDeath(zzoVar.zzk, 0);
        } catch (RemoteException e2) {
            zzoVar.zzc.zzb(e2, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void zzs(zzo zzoVar) {
        zzoVar.zzc.zzc("unlinkToDeath", new Object[0]);
        zzoVar.zzn.asBinder().unlinkToDeath(zzoVar.zzk, 0);
    }

    public final Handler zzc() {
        Handler handler;
        Map map = zza;
        synchronized (map) {
            try {
                String str = this.zzd;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void zzu(TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzg) {
            this.zzf.remove(taskCompletionSource);
        }
        zzc().post(new zzi(this));
    }
}
