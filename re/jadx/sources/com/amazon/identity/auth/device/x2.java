package com.amazon.identity.auth.device;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.Callback;
import com.amazon.identity.auth.device.api.DefaultCallback;
import com.amazon.identity.auth.device.api.MAPCallbackErrorException;
import com.amazon.identity.auth.device.api.MAPFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public class x2 implements MAPFuture<Bundle>, Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f2979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Callback f2980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bundle f2982d;

    public x2() {
        this(null);
    }

    public x2(Callback callback) {
        this.f2980b = DefaultCallback.nullToDefault(callback);
        this.f2979a = new CountDownLatch(1);
        this.f2981c = 0;
    }

    public static x2 a(Callback callback) {
        return callback instanceof x2 ? (x2) callback : new x2(callback);
    }

    private void a(int i2, Bundle bundle) {
        synchronized (this) {
            try {
                if (this.f2981c != 0) {
                    o7.b("CallbackFuture", "Callback was called twice", new IllegalStateException());
                    return;
                }
                this.f2982d = bundle;
                this.f2981c = i2;
                Callback callback = this.f2980b;
                this.f2980b = null;
                this.f2979a.countDown();
                if (callback == null) {
                    return;
                }
                if (i2 == 1) {
                    callback.onSuccess(bundle);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException();
                    }
                    callback.onError(bundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazon.identity.auth.device.api.MAPFuture
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bundle get() throws ExecutionException, MAPCallbackErrorException, InterruptedException {
        Bundle bundle;
        if (pc.b()) {
            throw new IllegalStateException("Cannot call get on the main thread, unless you want ANRs");
        }
        this.f2979a.await();
        synchronized (this) {
            try {
                int i2 = this.f2981c;
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException();
                    }
                    throw new MAPCallbackErrorException(this.f2982d);
                }
                bundle = this.f2982d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    @Override // com.amazon.identity.auth.device.api.MAPFuture
    public final Bundle get(long j2, TimeUnit timeUnit) throws ExecutionException, MAPCallbackErrorException, InterruptedException, TimeoutException {
        Bundle bundle;
        if (pc.b()) {
            throw new IllegalStateException("Cannot call get on the main thread, unless you want ANRs");
        }
        if (!this.f2979a.await(j2, timeUnit)) {
            o7.a("CallbackFuture", "Timed out waiting for result!");
            throw new TimeoutException("Timed out waiting for result!");
        }
        synchronized (this) {
            try {
                int i2 = this.f2981c;
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException();
                    }
                    throw new MAPCallbackErrorException(this.f2982d);
                }
                bundle = this.f2982d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    public void onError(Bundle bundle) {
        a(2, bundle);
    }

    public void onSuccess(Bundle bundle) {
        a(1, bundle);
    }
}
