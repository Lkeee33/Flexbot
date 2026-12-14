package com.google.android.play.core.splitinstall.internal;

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

/* JADX INFO: compiled from: com.google.android.play:feature-delivery@@2.1.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzaf {
    private static final Map zza = new HashMap();
    public final Context zzb;
    public final zzu zzc;
    public boolean zzh;
    public final Intent zzi;

    @Nullable
    public zzae zzm;

    @Nullable
    public IInterface zzn;
    public final ArrayList zze = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet zzf = new HashSet();
    public final Object zzg = new Object();
    public final zzx zzk = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.splitinstall.internal.zzx
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzaf.zzj(this.zza);
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger zzl = new AtomicInteger(0);
    public final String zzd = "SplitInstallService";
    public final WeakReference zzj = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.splitinstall.internal.zzx] */
    public zzaf(Context context, zzu zzuVar, Intent intent) {
        this.zzb = context;
        this.zzc = zzuVar;
        this.zzi = intent;
    }

    public static void zzj(zzaf zzafVar) {
        zzafVar.zzc.zzd("reportBinderDeath", new Object[0]);
        zzaa zzaaVar = (zzaa) zzafVar.zzj.get();
        if (zzaaVar != null) {
            zzafVar.zzc.zzd("calling onBinderDied", new Object[0]);
            zzaaVar.zza();
        } else {
            zzafVar.zzc.zzd("%s : Binder has died.", zzafVar.zzd);
            for (zzv zzvVar : zzafVar.zze) {
                RemoteException remoteException = new RemoteException(String.valueOf(zzafVar.zzd).concat(" : Binder has died."));
                TaskCompletionSource taskCompletionSource = zzvVar.zza;
                if (taskCompletionSource != null) {
                    taskCompletionSource.trySetException(remoteException);
                }
            }
            zzafVar.zze.clear();
        }
        synchronized (zzafVar.zzg) {
            zzafVar.zzw();
        }
    }

    public static void zzn(zzaf zzafVar, TaskCompletionSource taskCompletionSource) {
        zzafVar.zzf.add(taskCompletionSource);
        taskCompletionSource.zza.addOnCompleteListener(new zzw(zzafVar, taskCompletionSource));
    }

    public static void zzp(zzaf zzafVar, zzv zzvVar) {
        IInterface iInterface = zzafVar.zzn;
        zzu zzuVar = zzafVar.zzc;
        ArrayList<zzv> arrayList = zzafVar.zze;
        if (iInterface != null || zzafVar.zzh) {
            if (!zzafVar.zzh) {
                zzvVar.run();
                return;
            } else {
                zzuVar.zzd("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zzvVar);
                return;
            }
        }
        zzuVar.zzd("Initiate binding to the service.", new Object[0]);
        arrayList.add(zzvVar);
        zzae zzaeVar = new zzae(zzafVar);
        zzafVar.zzm = zzaeVar;
        zzafVar.zzh = true;
        if (zzafVar.zzb.bindService(zzafVar.zzi, zzaeVar, 1)) {
            return;
        }
        zzuVar.zzd("Failed to bind to the service.", new Object[0]);
        zzafVar.zzh = false;
        for (zzv zzvVar2 : arrayList) {
            zzag zzagVar = new zzag();
            TaskCompletionSource taskCompletionSource = zzvVar2.zza;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzagVar);
            }
        }
        arrayList.clear();
    }

    public static /* bridge */ /* synthetic */ void zzq(zzaf zzafVar) {
        zzafVar.zzc.zzd("linkToDeath", new Object[0]);
        try {
            zzafVar.zzn.asBinder().linkToDeath(zzafVar.zzk, 0);
        } catch (RemoteException e2) {
            zzafVar.zzc.zzc(e2, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void zzr(zzaf zzafVar) {
        zzafVar.zzc.zzd("unlinkToDeath", new Object[0]);
        zzafVar.zzn.asBinder().unlinkToDeath(zzafVar.zzk, 0);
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
        zzc().post(new zzz(this));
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
