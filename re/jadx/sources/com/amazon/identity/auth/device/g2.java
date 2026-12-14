package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.common.ParseError;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class g2 implements d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f2 f1800a = new f2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d6 f1801b;

    public g2(d6 d6Var) {
        this.f1801b = d6Var;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError a(byte[] bArr, int i2) {
        d6 d6Var = this.f1801b;
        if (d6Var != null && d6Var.a()) {
            this.f1801b.a(bArr, i2);
        }
        if (this.f1800a.f()) {
            this.f1800a.b(bArr, i2);
        }
        return d();
    }

    @Override // com.amazon.identity.auth.device.d6
    public final void a(jd jdVar) {
        d6 d6Var = this.f1801b;
        if (d6Var != null) {
            d6Var.a(jdVar);
        }
        this.f1800a.a(jdVar);
    }

    @Override // com.amazon.identity.auth.device.d6
    public final boolean a() {
        d6 d6Var = this.f1801b;
        return (d6Var != null && d6Var.a()) || this.f1800a.f();
    }

    @Override // com.amazon.identity.auth.device.d6
    public final Object b() {
        d6 d6Var = this.f1801b;
        if (d6Var == null) {
            return null;
        }
        return d6Var.b();
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError c() {
        d6 d6Var = this.f1801b;
        if (d6Var != null) {
            d6Var.c();
        }
        this.f1800a.a();
        return d();
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError d() {
        d6 d6Var = this.f1801b;
        return (d6Var == null || d6Var.d() == ParseError.ParseErrorNoError) ? this.f1800a.b() : this.f1801b.d();
    }

    public final boolean e() {
        return this.f1800a.g();
    }
}
