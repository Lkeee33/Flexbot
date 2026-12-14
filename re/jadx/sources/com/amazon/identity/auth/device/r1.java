package com.amazon.identity.auth.device;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class r1 implements a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a6 f2283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s1 f2284b;

    /* JADX INFO: compiled from: DCP */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f2285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2286b;

        public a(byte[] bArr, int i2) {
            this.f2285a = bArr;
            this.f2286b = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r1.this.f2283a.a(this.f2285a, this.f2286b);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jd f2288a;

        public b(jd jdVar) {
            this.f2288a = jdVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r1.this.f2283a.a(this.f2288a);
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r1.this.f2283a.onNetworkError();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r1.this.f2283a.b();
        }
    }

    /* JADX INFO: compiled from: DCP */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            r1.this.f2283a.a();
        }
    }

    public r1(s1 s1Var, ec ecVar) {
        this.f2284b = s1Var;
        this.f2283a = ecVar;
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a() {
        y5.a(this.f2284b.f2353b, new e());
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a(jd jdVar) {
        y5.a(this.f2284b.f2353b, new b(jdVar));
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a(byte[] bArr, int i2) {
        y5.a(this.f2284b.f2353b, new a(bArr, i2));
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void b() {
        y5.a(this.f2284b.f2353b, new d());
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void onNetworkError() {
        y5.a(this.f2284b.f2353b, new c());
    }
}
