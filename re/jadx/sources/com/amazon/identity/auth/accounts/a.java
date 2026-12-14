package com.amazon.identity.auth.accounts;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.pc;
import com.amazon.identity.auth.device.qc;
import com.amazon.identity.auth.device.xc;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xc f635a = new xc(Executors.newSingleThreadExecutor(pc.a("MAP-AccountAuthenticatorQueueThread")));

    /* JADX INFO: renamed from: com.amazon.identity.auth.accounts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DCP */
    public static final class C0195a extends com.amazon.identity.auth.device.callback.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f636f = qc.a(5, TimeUnit.SECONDS);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callback f637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f639e;

        /* JADX INFO: renamed from: com.amazon.identity.auth.accounts.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class C0196a implements Callback {
            public C0196a() {
            }

            @Override // com.amazon.identity.auth.device.api.Callback
            public final void onError(Bundle bundle) {
                o7.b("AccountAuthenticatorQueue", "onError Popping task %s off AccountAuthenticatorQueue.", C0195a.this.f639e);
                C0195a.this.asyncOperationComplete();
                C0195a.this.f637c.onError(bundle);
            }

            @Override // com.amazon.identity.auth.device.api.Callback
            public final void onSuccess(Bundle bundle) {
                o7.b("AccountAuthenticatorQueue", "onSuccess Popping task %s off AccountAuthenticatorQueue.", C0195a.this.f639e);
                C0195a.this.asyncOperationComplete();
                C0195a.this.f637c.onSuccess(bundle);
            }
        }

        public C0195a(b bVar, Callback callback, String str) {
            this.f637c = callback;
            this.f638d = bVar;
            this.f639e = str;
        }

        @Override // com.amazon.identity.auth.device.callback.a
        public final void onTimeout() {
            throw new RuntimeException("Possible AccountManager Deadlock Detected!");
        }

        @Override // com.amazon.identity.auth.device.callback.a, java.lang.Runnable
        public final synchronized void run() {
            super.run(Long.valueOf(f636f), TimeUnit.SECONDS, this.f639e);
        }

        @Override // com.amazon.identity.auth.device.callback.a
        public final void startAsyncOperation() {
            C0196a c0196a = new C0196a();
            o7.b("AccountAuthenticatorQueue", "Pushing task %s on AccountAuthenticatorQueue.", this.f639e);
            this.f638d.a(c0196a);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public interface b {
        void a(Callback callback);
    }

    public final void a(b bVar, Callback callback, String str) {
        this.f635a.execute(new C0195a(bVar, callback, str));
    }
}
