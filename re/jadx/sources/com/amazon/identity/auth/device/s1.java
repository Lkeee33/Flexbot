package com.amazon.identity.auth.device;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class s1 implements b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f2352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f2353b;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            s1.this.f2352a.a();
        }
    }

    public s1(Context context, id idVar, ec ecVar, kb kbVar, wc wcVar) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            this.f2353b = new Handler(mainLooper);
        } else {
            this.f2353b = new Handler();
        }
        this.f2352a = new i1(context, idVar, a(ecVar), kbVar, wcVar);
    }

    private a6 a(ec ecVar) {
        return new r1(this, ecVar);
    }

    public final void a() {
        pc.c(new a());
    }
}
