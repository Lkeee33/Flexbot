package com.amazon.identity.auth.device;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.callback.IGenericIPC;
import com.amazon.identity.auth.device.framework.IPCCommand;
import com.amazon.identity.auth.device.framework.RemoteMAPException;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class w5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Uri f2929h = Uri.parse("content://com.amazon.map.generic_ipc");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Uri f2930i = Uri.parse("content://com.amazon.map.generic_ipc.directboot");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String[] f2931j = {"bundle_value"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static r2<IGenericIPC> f2932k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rb f2933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r2<IGenericIPC> f2934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final da f2935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f2936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f2938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f2939g;

    /* JADX INFO: compiled from: DCP */
    public class a extends r2<IGenericIPC> {
        public a(Context context, e8 e8Var) {
            super(context, e8Var);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public final class b implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Callback f2940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f2941b;

        private b(Callback callback) {
            this.f2940a = callback;
        }

        public /* synthetic */ b(w5 w5Var, Callback callback, int i2) {
            this(callback);
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onError(Bundle bundle) {
            synchronized (this) {
                if (this.f2941b != null) {
                    o7.d("GenericIPCSender", "Duplicate callback detected: onError called after " + this.f2941b);
                } else {
                    this.f2941b = "onError";
                    Callback callback = this.f2940a;
                    if (callback == null) {
                        return;
                    }
                    callback.onError(w5.a(w5.this, bundle));
                }
            }
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onSuccess(Bundle bundle) {
            synchronized (this) {
                if (this.f2941b != null) {
                    o7.d("GenericIPCSender", "Duplicate callback detected: onSuccess called after " + this.f2941b);
                } else {
                    this.f2941b = "onSuccess";
                    Callback callback = this.f2940a;
                    if (callback == null) {
                        return;
                    }
                    callback.onSuccess(bundle);
                }
            }
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static final class c extends r2.b<IGenericIPC> implements Callback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f2943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bundle f2944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Class<? extends IPCCommand> f2945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2946e;

        private c(Callback callback, Bundle bundle, Class<? extends IPCCommand> cls, r2<IGenericIPC> r2Var) {
            super(r2Var);
            this.f2943b = callback;
            this.f2944c = bundle;
            this.f2945d = cls;
            this.f2946e = false;
        }

        public /* synthetic */ c(Callback callback, Bundle bundle, Class cls, r2 r2Var, int i2) {
            this(callback, bundle, cls, r2Var);
        }

        @Override // com.amazon.identity.auth.device.r2.b
        public final void a() {
            Bundle bundle = new Bundle();
            bundle.putInt("ipc_error_code_key", 500);
            bundle.putString("ipc_error_code_message", "Got an error while calling Generic IPC central store.");
            onError(bundle);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.amazon.identity.auth.device.r2$b to com.amazon.identity.auth.device.w5$c for r2v2 'this'  com.amazon.identity.auth.device.r2$b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.amazon.identity.auth.device.r2.b
        public final void a(com.amazon.identity.auth.device.callback.IGenericIPC r3) throws android.os.RemoteException {
            /*
                r2 = this;
                com.amazon.identity.auth.device.callback.IGenericIPC r3 = (com.amazon.identity.auth.device.callback.IGenericIPC) r3
                com.amazon.identity.auth.device.callback.IRemoteCallback r0 = com.amazon.identity.auth.device.callback.RemoteCallbackWrapper.toRemoteCallback(r2)
                com.amazon.identity.auth.device.r2<T> r1 = r2.f2304a
                r1.c(r2)
                java.lang.Class<? extends com.amazon.identity.auth.device.framework.IPCCommand> r1 = r2.f2945d
                java.lang.String r1 = r1.getName()
                android.os.Bundle r2 = r2.f2944c
                r3.call(r1, r2, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.w5.c.a(java.lang.Object):void");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.amazon.identity.auth.device.r2$b to com.amazon.identity.auth.device.w5$c for r1v2 'this'  com.amazon.identity.auth.device.r2$b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onError(android.os.Bundle r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                boolean r0 = r1.f2946e     // Catch: java.lang.Throwable -> L7
                if (r0 == 0) goto L9
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r2 = move-exception
                goto L18
            L9:
                r0 = 1
                r1.f2946e = r0     // Catch: java.lang.Throwable -> L7
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                com.amazon.identity.auth.device.r2<T> r0 = r1.f2304a
                r0.b(r1)
                com.amazon.identity.auth.device.api.Callback r1 = r1.f2943b
                r1.onError(r2)
                return
            L18:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.w5.c.onError(android.os.Bundle):void");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type com.amazon.identity.auth.device.r2$b to com.amazon.identity.auth.device.w5$c for r1v2 'this'  com.amazon.identity.auth.device.r2$b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onSuccess(android.os.Bundle r2) {
            /*
                r1 = this;
                monitor-enter(r1)
                boolean r0 = r1.f2946e     // Catch: java.lang.Throwable -> L7
                if (r0 == 0) goto L9
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                return
            L7:
                r2 = move-exception
                goto L18
            L9:
                r0 = 1
                r1.f2946e = r0     // Catch: java.lang.Throwable -> L7
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                com.amazon.identity.auth.device.r2<T> r0 = r1.f2304a
                r0.b(r1)
                com.amazon.identity.auth.device.api.Callback r1 = r1.f2943b
                r1.onSuccess(r2)
                return
            L18:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L7
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.w5.c.onSuccess(android.os.Bundle):void");
        }
    }

    /* JADX INFO: compiled from: DCP */
    public static final class d implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f2947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bundle f2948b;

        private d() {
            this.f2947a = new CountDownLatch(1);
        }

        public /* synthetic */ d(int i2) {
            this();
        }

        public final Bundle a(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
            if (this.f2947a.await(3000L, timeUnit)) {
                return this.f2948b;
            }
            throw new TimeoutException();
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onError(Bundle bundle) {
            this.f2948b = bundle;
            this.f2947a.countDown();
        }

        @Override // com.amazon.identity.auth.device.api.Callback
        public final void onSuccess(Bundle bundle) {
            this.f2948b = bundle;
            this.f2947a.countDown();
        }
    }

    public w5(Context context, String str, String str2, Integer num) {
        this(context, str, str2, num, new rb(context), a(context), new da(context));
    }

    public w5(Context context, String str, String str2, Integer num, rb rbVar, r2<IGenericIPC> r2Var, da daVar) {
        this.f2933a = rbVar;
        this.f2934b = r2Var;
        this.f2936d = str;
        this.f2937e = str2;
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.f2938f = sparseIntArray;
        if (num != null) {
            sparseIntArray.put(500, num.intValue());
        }
        this.f2935c = daVar;
        this.f2939g = context;
    }

    public static Bundle a(w5 w5Var, Bundle bundle) {
        if (bundle == null) {
            w5Var.getClass();
            return null;
        }
        if (w5Var.f2936d != null && bundle.containsKey("ipc_error_code_key")) {
            int i2 = bundle.getInt("ipc_error_code_key");
            bundle.putInt(w5Var.f2936d, w5Var.f2938f.get(i2, i2));
            bundle.remove("ipc_error_code_key");
            bundle.putString(w5Var.f2937e, bundle.getString("ipc_error_code_message"));
            bundle.remove("ipc_error_code_message");
        }
        return bundle;
    }

    private static synchronized r2<IGenericIPC> a(Context context) {
        r2<IGenericIPC> r2Var = f2932k;
        if (r2Var != null) {
            return r2Var;
        }
        a aVar = new a(context, pc.f2214a);
        f2932k = aVar;
        return aVar;
    }

    public final Bundle a(Class<? extends IPCCommand> cls, Bundle bundle) {
        Bundle bundleA;
        ba baVarC = t7.c("GenericIPCSender", cls.getSimpleName());
        try {
            d dVar = new d(0);
            r2<IGenericIPC> r2Var = this.f2934b;
            boolean zE = r2Var.e(new c(dVar, bundle, cls, r2Var, 0));
            Bundle bundle2 = null;
            if (zE) {
                try {
                    bundleA = dVar.a(3000L, TimeUnit.MILLISECONDS);
                    try {
                        if (this.f2935c.l()) {
                            o7.b("GenericIPCSender", this.f2939g.getPackageName() + " try get ipc service in direct mode for " + cls.getSimpleName());
                        } else {
                            this.f2939g.getPackageName();
                            o7.b("GenericIPCSender");
                        }
                    } catch (InterruptedException e2) {
                        e = e2;
                        o7.a("GenericIPCSender", "MAP api call: " + cls.getSimpleName() + " get InterruptedException, probably due to caller is canceling the call.", e);
                        Thread.currentThread().interrupt();
                    } catch (TimeoutException e3) {
                        e = e3;
                        o7.a("GenericIPCSender", "TimeoutException while waiting for " + cls.getSimpleName() + "; will retry over content provider", e);
                    }
                } catch (InterruptedException e4) {
                    e = e4;
                    bundleA = null;
                } catch (TimeoutException e5) {
                    e = e5;
                    bundleA = null;
                }
            } else {
                bundleA = null;
            }
            if (bundleA == null) {
                Bundle bundle3 = new Bundle();
                bundle3.putString(LocationCadenceMessageParser.KEY_COMMAND, cls.getName());
                bundle3.putBundle("parameters", bundle);
                if (this.f2935c.l()) {
                    o7.b("GenericIPCSender", this.f2939g.getPackageName() + " try get ipc provider in direct mode for " + cls.getSimpleName());
                    Uri uri = f2930i;
                    try {
                        bundleA = (Bundle) this.f2933a.a(uri, new v5(uri, l9.a(bundle3)));
                    } catch (RemoteMAPException e6) {
                        o7.a("GenericIPCSender", "Got an error while calling Generic IPC central store. This can happen in certain edge cases around a crash.", e6);
                        bundleA = new Bundle();
                        bundleA.putInt("ipc_error_code_key", 500);
                        bundleA.putString("ipc_error_code_message", "Got an error while calling Generic IPC central store.");
                    }
                } else {
                    this.f2939g.getPackageName();
                    o7.b("GenericIPCSender");
                    Uri uri2 = f2929h;
                    try {
                        bundleA = (Bundle) this.f2933a.a(uri2, new v5(uri2, l9.a(bundle3)));
                    } catch (RemoteMAPException e7) {
                        o7.a("GenericIPCSender", "Got an error while calling Generic IPC central store. This can happen in certain edge cases around a crash.", e7);
                        bundleA = new Bundle();
                        bundleA.putInt("ipc_error_code_key", 500);
                        bundleA.putString("ipc_error_code_message", "Got an error while calling Generic IPC central store.");
                    }
                }
            }
            if (bundleA != null) {
                if (this.f2936d != null && bundleA.containsKey("ipc_error_code_key")) {
                    int i2 = bundleA.getInt("ipc_error_code_key");
                    bundleA.putInt(this.f2936d, this.f2938f.get(i2, i2));
                    bundleA.remove("ipc_error_code_key");
                    bundleA.putString(this.f2937e, bundleA.getString("ipc_error_code_message"));
                    bundleA.remove("ipc_error_code_message");
                }
                bundle2 = bundleA;
            }
            if (bundle2.containsKey(this.f2937e)) {
                o7.a("GenericIPCSender", cls.getSimpleName() + " returned error " + bundle2.getInt(this.f2936d, -1) + " : " + bundle2.getString(this.f2937e));
            }
            baVarC.a();
            return bundle2;
        } catch (Throwable th) {
            baVarC.a();
            throw th;
        }
    }

    public final void a(Class<? extends IPCCommand> cls, Bundle bundle, Callback callback) {
        Callback callbackA = t7.a(t7.c("GenericIPCSender", cls.getSimpleName()), new b(this, callback, 0));
        r2<IGenericIPC> r2Var = this.f2934b;
        r2Var.d(new c(callbackA, bundle, cls, r2Var, 0));
    }
}
