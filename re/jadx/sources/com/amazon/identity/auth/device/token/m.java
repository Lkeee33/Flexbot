package com.amazon.identity.auth.device.token;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.MAPError;
import com.amazon.identity.auth.device.api.MAPErrorCallbackHelper;
import com.amazon.identity.auth.device.e8;
import com.amazon.identity.auth.device.nc;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.qc;
import com.amazon.identity.auth.device.rc;
import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Queue;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final long f2724e = qc.a(2, TimeUnit.MILLISECONDS);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static m f2725f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f2728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicLong f2729d = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e8 f2727b = new e8("MAPTokenOperationThreadPool");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<c> f2726a = new ArrayDeque();

    /* JADX INFO: compiled from: DCP */
    public class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final nc f2730d;

        /* JADX INFO: renamed from: com.amazon.identity.auth.device.token.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class C0214a extends TimerTask {
            public C0214a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                a.this.f2730d.c();
                o7.b("TokenJobQueue");
                m.this.c();
            }
        }

        public a(m mVar, d dVar, Callback callback) {
            this(dVar, callback, new nc());
        }

        private a(d dVar, Callback callback, nc ncVar) {
            super(dVar, callback);
            this.f2730d = ncVar;
            m.this.f2729d.set(new Date().getTime());
        }

        @Override // com.amazon.identity.auth.device.token.m.c
        public final void b() {
            super.b();
            o7.b("TokenJobQueue");
            this.f2730d.a();
            if (this.f2730d.b()) {
                return;
            }
            this.f2730d.c();
            a();
            o7.b("TokenJobQueue");
            m.this.c();
        }

        @Override // com.amazon.identity.auth.device.token.m.c
        public final void d() {
            a();
            o7.b("TokenJobQueue");
            this.f2730d.a(new C0214a(), m.f2724e);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b extends c {
        public b(d dVar, Callback callback) {
            super(dVar, callback);
        }

        @Override // com.amazon.identity.auth.device.token.m.c
        public final void d() {
            o7.b("TokenJobQueue", "Scheduled running concurrent job " + a() + InstructionFileId.DOT);
            m.this.c();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callback f2734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f2735b;

        /* JADX INFO: compiled from: DCP */
        public class a implements Callback {
            public a() {
            }

            @Override // com.amazon.identity.auth.device.api.Callback
            public final void onError(Bundle bundle) {
                o7.b("TokenJobQueue");
                c.this.b();
                c.this.f2734a.onError(bundle);
            }

            @Override // com.amazon.identity.auth.device.api.Callback
            public final void onSuccess(Bundle bundle) {
                o7.b("TokenJobQueue");
                c.this.b();
                c.this.f2734a.onSuccess(bundle);
            }
        }

        /* JADX INFO: compiled from: DCP */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callback f2738a;

            public b(Callback callback) {
                this.f2738a = callback;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    try {
                        int i2 = rc.f2337c;
                        c.this.f2735b.a(this.f2738a);
                    } catch (Exception e2) {
                        o7.a("TokenJobQueue", "MAP didn't handle exception correctly. This should never happen!", e2, "MAPTokenJobQueueUnhandledException:" + e2.getMessage());
                        MAPErrorCallbackHelper.onError(this.f2738a, MAPError.CommonError.INTERNAL_ERROR);
                        c.this.b();
                    }
                } finally {
                    rc.a();
                }
            }
        }

        public c(d dVar, Callback callback) {
            this.f2734a = callback;
            this.f2735b = dVar;
        }

        public final String a() {
            return this.f2735b.a();
        }

        public void b() {
            o7.b("TokenJobQueue", "Finish executing task " + this.f2735b.a() + InstructionFileId.DOT);
        }

        public final void c() {
            o7.b("TokenJobQueue", "Begin executing task " + this.f2735b.a());
            a aVar = new a();
            try {
                rc.b();
                m.this.f2727b.execute(new b(aVar));
            } finally {
                o7.b("TokenJobQueue");
                d();
            }
        }

        public abstract void d();
    }

    /* JADX INFO: compiled from: DCP */
    public interface d {
        String a();

        void a(Callback callback);

        boolean b();
    }

    private m() {
    }

    public static synchronized m a() {
        try {
            if (f2725f == null) {
                f2725f = new m();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2725f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        o7.b("TokenJobQueue");
        c cVar = (c) ((ArrayDeque) this.f2726a).poll();
        this.f2728c = cVar;
        if (cVar != null) {
            cVar.a();
            o7.b("TokenJobQueue");
            this.f2728c.c();
        }
    }

    public final synchronized void a(d dVar, Callback callback) {
        try {
            dVar.a();
            o7.b("TokenJobQueue");
            ((ArrayDeque) this.f2726a).offer(dVar.b() ? new a(this, dVar, callback) : new b(dVar, callback));
            ((ArrayDeque) this.f2726a).size();
            o7.b("TokenJobQueue");
            if (this.f2728c == null) {
                o7.b("TokenJobQueue");
                c();
            }
        } catch (Throwable th) {
            if (this.f2728c == null) {
                o7.b("TokenJobQueue");
                c();
            }
            throw th;
        }
    }

    public final synchronized long b() {
        return this.f2729d.get();
    }
}
