package com.google.android.play.integrity.internal;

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

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f3281a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f3283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3284d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Intent f3289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f3290j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public ab f3294n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public IInterface f3295o;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f3285e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final HashSet f3286f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f3287g = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f3292l = new IBinder.DeathRecipient() { // from class: com.google.android.play.integrity.internal.t
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ac.k(this.f3309a);
        }
    };

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @GuardedBy("attachedRemoteTasksLock")
    public final AtomicInteger f3293m = new AtomicInteger(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference f3291k = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.play.integrity.internal.t] */
    public ac(Context context, q qVar, String str, Intent intent, x xVar) {
        this.f3282b = context;
        this.f3283c = qVar;
        this.f3284d = str;
        this.f3289i = intent;
        this.f3290j = xVar;
    }

    public static void k(ac acVar) {
        acVar.f3283c.c("reportBinderDeath", new Object[0]);
        w wVar = (w) acVar.f3291k.get();
        if (wVar != null) {
            acVar.f3283c.c("calling onBinderDied", new Object[0]);
            wVar.a();
        } else {
            acVar.f3283c.c("%s : Binder has died.", acVar.f3284d);
            Iterator it = acVar.f3285e.iterator();
            while (it.hasNext()) {
                ((r) it.next()).a(new RemoteException(String.valueOf(acVar.f3284d).concat(" : Binder has died.")));
            }
            acVar.f3285e.clear();
        }
        synchronized (acVar.f3287g) {
            acVar.x();
        }
    }

    public static void o(ac acVar, TaskCompletionSource taskCompletionSource) {
        acVar.f3286f.add(taskCompletionSource);
        taskCompletionSource.zza.addOnCompleteListener(new s(acVar, taskCompletionSource));
    }

    public static /* bridge */ /* synthetic */ void q(ac acVar, r rVar) {
        IInterface iInterface = acVar.f3295o;
        q qVar = acVar.f3283c;
        ArrayList arrayList = acVar.f3285e;
        if (iInterface != null || acVar.f3288h) {
            if (!acVar.f3288h) {
                rVar.run();
                return;
            } else {
                qVar.c("Waiting to bind to the service.", new Object[0]);
                arrayList.add(rVar);
                return;
            }
        }
        qVar.c("Initiate binding to the service.", new Object[0]);
        arrayList.add(rVar);
        ab abVar = new ab(acVar);
        acVar.f3294n = abVar;
        acVar.f3288h = true;
        if (acVar.f3282b.bindService(acVar.f3289i, abVar, 1)) {
            return;
        }
        qVar.c("Failed to bind to the service.", new Object[0]);
        acVar.f3288h = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((r) it.next()).a(new ad());
        }
        arrayList.clear();
    }

    public static /* bridge */ /* synthetic */ void r(ac acVar) {
        acVar.f3283c.c("linkToDeath", new Object[0]);
        try {
            acVar.f3295o.asBinder().linkToDeath(acVar.f3292l, 0);
        } catch (RemoteException e2) {
            acVar.f3283c.b(e2, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void s(ac acVar) {
        acVar.f3283c.c("unlinkToDeath", new Object[0]);
        acVar.f3295o.asBinder().unlinkToDeath(acVar.f3292l, 0);
    }

    public final Handler c() {
        Handler handler;
        Map map = f3281a;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f3284d)) {
                    HandlerThread handlerThread = new HandlerThread(this.f3284d, 10);
                    handlerThread.start();
                    map.put(this.f3284d, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f3284d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f3287g) {
            this.f3286f.remove(taskCompletionSource);
        }
        c().post(new v(this));
    }

    @GuardedBy("attachedRemoteTasksLock")
    public final void x() {
        HashSet hashSet = this.f3286f;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f3284d).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
