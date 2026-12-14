package com.amazon.identity.auth.device;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class pc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e8 f2214a = new e8("MAPCommonThreadPool");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[] f2215b = new Object[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f2216c;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f2217a;

        public a(Runnable runnable) {
            this.f2217a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i2 = rc.f2337c;
            this.f2217a.run();
            rc.a();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Looper.prepare();
            pc.f2216c = new Handler();
            Looper.loop();
        }
    }

    public static Handler a() {
        synchronized (f2215b) {
            try {
                Handler handler = f2216c;
                if (handler != null) {
                    return handler;
                }
                new b().start();
                return f2216c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f8 a(String str) {
        return new f8(str);
    }

    public static void a(Runnable runnable) {
        if (b()) {
            c(runnable);
        } else {
            runnable.run();
        }
    }

    public static void b(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    public static boolean b() {
        return Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper();
    }

    public static void c(Runnable runnable) {
        rc.b();
        f2214a.execute(new a(runnable));
    }
}
