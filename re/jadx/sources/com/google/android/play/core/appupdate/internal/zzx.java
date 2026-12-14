package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.play:app-update@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzx {
    private static final Map zza = new HashMap();
    public final Context zzb;
    public final zzm zzc;
    public boolean zzh;
    public final Intent zzi;

    @Nullable
    public zzw zzm;

    @Nullable
    public IInterface zzn;
    public final ArrayList zze = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet zzf = new HashSet();
    public final Object zzg = new Object();
    public final zzp zzk = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.appupdate.internal.zzp
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzx.zzj(this.zza);
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger zzl = new AtomicInteger(0);
    public final String zzd = "AppUpdateService";
    public final WeakReference zzj = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.appupdate.internal.zzp] */
    public zzx(Context context, zzm zzmVar, Intent intent) {
        this.zzb = context;
        this.zzc = zzmVar;
        this.zzi = intent;
    }

    public static void zzj(zzx zzxVar) {
        zzxVar.zzc.zzd("reportBinderDeath", new Object[0]);
        zzs zzsVar = (zzs) zzxVar.zzj.get();
        if (zzsVar != null) {
            zzxVar.zzc.zzd("calling onBinderDied", new Object[0]);
            zzsVar.zza();
        } else {
            zzxVar.zzc.zzd("%s : Binder has died.", zzxVar.zzd);
            for (zzn zznVar : zzxVar.zze) {
                RemoteException remoteException = new RemoteException(String.valueOf(zzxVar.zzd).concat(" : Binder has died."));
                TaskCompletionSource taskCompletionSource = zznVar.zza;
                if (taskCompletionSource != null) {
                    taskCompletionSource.trySetException(remoteException);
                }
            }
            zzxVar.zze.clear();
        }
        synchronized (zzxVar.zzg) {
            zzxVar.zzw();
        }
    }

    public static void zzn(zzx zzxVar, TaskCompletionSource taskCompletionSource) {
        zzxVar.zzf.add(taskCompletionSource);
        taskCompletionSource.zza.addOnCompleteListener(new zzo(zzxVar, taskCompletionSource));
    }

    public static void zzp(zzx zzxVar, zzn zznVar) {
        IInterface iInterface = zzxVar.zzn;
        zzm zzmVar = zzxVar.zzc;
        ArrayList<zzn> arrayList = zzxVar.zze;
        if (iInterface != null || zzxVar.zzh) {
            if (!zzxVar.zzh) {
                zznVar.run();
                return;
            } else {
                zzmVar.zzd("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zznVar);
                return;
            }
        }
        zzmVar.zzd("Initiate binding to the service.", new Object[0]);
        arrayList.add(zznVar);
        zzw zzwVar = new zzw(zzxVar);
        zzxVar.zzm = zzwVar;
        zzxVar.zzh = true;
        if (zzxVar.zzb.bindService(zzxVar.zzi, zzwVar, 1)) {
            return;
        }
        zzmVar.zzd("Failed to bind to the service.", new Object[0]);
        zzxVar.zzh = false;
        for (zzn zznVar2 : arrayList) {
            zzy zzyVar = new zzy();
            TaskCompletionSource taskCompletionSource = zznVar2.zza;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzyVar);
            }
        }
        arrayList.clear();
    }

    public static /* bridge */ /* synthetic */ void zzq(zzx zzxVar) {
        zzxVar.zzc.zzd("linkToDeath", new Object[0]);
        try {
            zzxVar.zzn.asBinder().linkToDeath(zzxVar.zzk, 0);
        } catch (RemoteException e2) {
            zzxVar.zzc.zzc(e2, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void zzr(zzx zzxVar) {
        zzxVar.zzc.zzd("unlinkToDeath", new Object[0]);
        zzxVar.zzn.asBinder().unlinkToDeath(zzxVar.zzk, 0);
    }

    public final Handler zzc() {
        Handler handler;
        Map map = zza;
        synchronized (map) {
            try {
                if (!map.containsKey(this.zzd)) {
                    HandlerThread handlerThread = new HandlerThread(this.zzd, 10);
                    handlerThread.start();
                    map.put(this.zzd, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.zzd);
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
        zzc().post(new zzr(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void zzw() {
        HashSet hashSet = this.zzf;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
