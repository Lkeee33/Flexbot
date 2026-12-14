package com.amazon.identity.auth.device.framework;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.amazon.identity.auth.device.o7;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f1694g = TimeUnit.MILLISECONDS.convert(3, TimeUnit.SECONDS);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f1695a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f1696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f1697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ServiceConnection f1699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1700f;

    /* JADX INFO: renamed from: com.amazon.identity.auth.device.framework.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DCP */
    public class ServiceConnectionC0207a implements ServiceConnection {
        public ServiceConnectionC0207a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            componentName.toString();
            o7.b("BoundServiceCaller");
            a.this.f1700f = true;
            try {
                a.this.useService(componentName, iBinder);
            } catch (RemoteException unused) {
                o7.a("BoundServiceCaller", "Service died: " + componentName);
                a.this.unbind();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (a.this.f1695a) {
                a.this.f1699e = null;
            }
            a.this.serviceDisconnected();
            componentName.toString();
            o7.b("BoundServiceCaller");
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (a.this.f1695a) {
                try {
                    if (a.this.f1700f) {
                        return;
                    }
                    o7.a("BoundServiceCaller", "Application timed out trying to bind to " + a.this.f1697c.getComponent().getPackageName());
                    a.this.f1699e = null;
                    a.this.serviceTimedOut();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public a(Context context, Intent intent, int i2) {
        if (context == null || intent == null) {
            throw new IllegalArgumentException();
        }
        this.f1696b = context;
        this.f1697c = intent;
        this.f1700f = false;
        this.f1699e = new ServiceConnectionC0207a();
        this.f1698d = a(i2);
    }

    @TargetApi(14)
    private static int a(int i2) {
        return i2 | 20;
    }

    public final boolean call() {
        boolean zBindService;
        synchronized (this.f1695a) {
            ServiceConnection serviceConnection = this.f1699e;
            if (serviceConnection == null) {
                throw new IllegalStateException("Attempted to reuse a BoundServiceCaller.  Call method can only be executed once.");
            }
            zBindService = this.f1696b.bindService(this.f1697c, serviceConnection, this.f1698d);
        }
        if (zBindService) {
            new Handler(Looper.getMainLooper()).postDelayed(new b(), f1694g);
            return zBindService;
        }
        o7.a("BoundServiceCaller", "Failed to bind to service.");
        return false;
    }

    public void serviceDisconnected() {
    }

    public void serviceTimedOut() {
    }

    public void unbind() {
        synchronized (this.f1695a) {
            ServiceConnection serviceConnection = this.f1699e;
            if (serviceConnection != null) {
                try {
                    this.f1696b.unbindService(serviceConnection);
                } catch (IllegalArgumentException unused) {
                    o7.d("BoundServiceCaller", "IllegalArgumentException is received during unbinding from " + this.f1697c.getComponent().getPackageName() + ". Ignored.");
                }
                this.f1699e = null;
            }
        }
    }

    public void useService(ComponentName componentName, IBinder iBinder) throws RemoteException {
        useService(iBinder);
    }

    public void useService(IBinder iBinder) throws RemoteException {
    }
}
