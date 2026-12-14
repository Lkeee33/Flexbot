package com.amazon.identity.auth.device.framework;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.amazon.identity.auth.device.pc;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class o extends com.amazon.identity.auth.device.callback.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ExecutorService f1762d = Executors.newFixedThreadPool(4, pc.a("MAP-SyncBoundServiceCallerThreadPool"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.amazon.identity.auth.device.framework.a f1763c;

    /* JADX INFO: compiled from: DCP */
    public class a extends com.amazon.identity.auth.device.framework.a {

        /* JADX INFO: renamed from: com.amazon.identity.auth.device.framework.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DCP */
        public class RunnableC0208a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ComponentName f1765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ IBinder f1766b;

            public RunnableC0208a(ComponentName componentName, IBinder iBinder) {
                this.f1765a = componentName;
                this.f1766b = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o.this.useService(this.f1765a, this.f1766b);
            }
        }

        public a(Context context, Intent intent, int i2) {
            super(context, intent, i2);
        }

        @Override // com.amazon.identity.auth.device.framework.a
        public final void useService(ComponentName componentName, IBinder iBinder) throws RemoteException {
            o.f1762d.execute(new RunnableC0208a(componentName, iBinder));
        }

        @Override // com.amazon.identity.auth.device.framework.a
        public final void useService(IBinder iBinder) throws RemoteException {
        }
    }

    public o(Context context, Intent intent, int i2) {
        this.f1763c = new a(context, intent, i2);
    }

    public void doneUsingService() {
        this.f1763c.unbind();
        asyncOperationComplete();
    }

    @Override // com.amazon.identity.auth.device.callback.a
    public void startAsyncOperation() {
        if (this.f1763c.call()) {
            return;
        }
        doneUsingService();
    }

    public void useService(ComponentName componentName, IBinder iBinder) {
        useService(iBinder);
    }

    public void useService(IBinder iBinder) {
    }
}
