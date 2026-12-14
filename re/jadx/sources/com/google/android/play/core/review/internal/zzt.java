package com.google.android.play.core.review.internal;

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

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzt {
    private static final Map zza = new HashMap();
    public final Context zzb;
    public final zzi zzc;
    public boolean zzh;
    public final Intent zzi;

    @Nullable
    public zzs zzm;

    @Nullable
    public IInterface zzn;
    public final ArrayList zze = new ArrayList();

    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet zzf = new HashSet();
    public final Object zzg = new Object();
    public final zzl zzk = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.review.internal.zzl
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzt.zzh(this.zza);
        }
    };

    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger zzl = new AtomicInteger(0);
    public final String zzd = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference zzj = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.core.review.internal.zzl] */
    public zzt(Context context, zzi zziVar, Intent intent) {
        this.zzb = context;
        this.zzc = zziVar;
        this.zzi = intent;
    }

    public static void zzh(zzt zztVar) {
        zzi zziVar = zztVar.zzc;
        String str = zztVar.zzd;
        ArrayList<zzj> arrayList = zztVar.zze;
        zziVar.zzd("reportBinderDeath", new Object[0]);
        zzo zzoVar = (zzo) zztVar.zzj.get();
        if (zzoVar != null) {
            zziVar.zzd("calling onBinderDied", new Object[0]);
            zzoVar.zza();
        } else {
            zziVar.zzd("%s : Binder has died.", str);
            for (zzj zzjVar : arrayList) {
                RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                TaskCompletionSource taskCompletionSource = zzjVar.zza;
                if (taskCompletionSource != null) {
                    taskCompletionSource.trySetException(remoteException);
                }
            }
            arrayList.clear();
        }
        zztVar.zzt();
    }

    public static void zzm(zzt zztVar, zzj zzjVar) {
        IInterface iInterface = zztVar.zzn;
        zzi zziVar = zztVar.zzc;
        ArrayList<zzj> arrayList = zztVar.zze;
        if (iInterface != null || zztVar.zzh) {
            if (!zztVar.zzh) {
                zzjVar.run();
                return;
            } else {
                zziVar.zzd("Waiting to bind to the service.", new Object[0]);
                arrayList.add(zzjVar);
                return;
            }
        }
        zziVar.zzd("Initiate binding to the service.", new Object[0]);
        arrayList.add(zzjVar);
        zzs zzsVar = new zzs(zztVar);
        zztVar.zzm = zzsVar;
        zztVar.zzh = true;
        if (zztVar.zzb.bindService(zztVar.zzi, zzsVar, 1)) {
            return;
        }
        zziVar.zzd("Failed to bind to the service.", new Object[0]);
        zztVar.zzh = false;
        for (zzj zzjVar2 : arrayList) {
            zzu zzuVar = new zzu();
            TaskCompletionSource taskCompletionSource = zzjVar2.zza;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(zzuVar);
            }
        }
        arrayList.clear();
    }

    public static /* bridge */ /* synthetic */ void zzn(zzt zztVar) {
        zztVar.zzc.zzd("linkToDeath", new Object[0]);
        try {
            zztVar.zzn.asBinder().linkToDeath(zztVar.zzk, 0);
        } catch (RemoteException e2) {
            zztVar.zzc.zzc(e2, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void zzo(zzt zztVar) {
        zztVar.zzc.zzd("unlinkToDeath", new Object[0]);
        zztVar.zzn.asBinder().unlinkToDeath(zztVar.zzk, 0);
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

    public final void zzt() {
        synchronized (this.zzg) {
            try {
                Iterator it = this.zzf.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died.")));
                }
                this.zzf.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
