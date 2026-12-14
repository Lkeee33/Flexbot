package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.common.ParseError;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class ec implements a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i4 f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d6 f1547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g2 f1548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StringBuilder f1549d = new StringBuilder();

    public ec(kd kdVar, i4 i4Var, boolean z2) {
        this.f1546a = i4Var;
        this.f1547b = kdVar;
        if (z2) {
            g2 g2Var = new g2(this.f1547b);
            this.f1548c = g2Var;
            this.f1547b = g2Var;
        }
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a() {
        this.f1546a.a();
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a(jd jdVar) {
        this.f1547b.a(jdVar);
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void a(byte[] bArr, int i2) {
        if (this.f1547b.a()) {
            if (this.f1549d.length() < 1024) {
                this.f1549d.append(new String(bArr, 0, this.f1549d.length() + i2 > 1024 ? 1024 - this.f1549d.length() : i2));
            }
            this.f1547b.a(bArr, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    @Override // com.amazon.identity.auth.device.a6
    public final void b() {
        this.f1547b.c();
        if (this.f1547b.d() != ParseError.ParseErrorNoError) {
            this.f1549d.getClass();
            o7.b("StandardAmazonWebServiceCallback");
            this.f1547b.d();
            this.f1546a.c();
            return;
        }
        g2 g2Var = this.f1548c;
        if (g2Var != null && !g2Var.e()) {
            this.f1546a.a();
            return;
        }
        Object objB = this.f1547b.b();
        if (objB == null) {
            this.f1549d.getClass();
            o7.b("StandardAmazonWebServiceCallback");
        } else {
            try {
                if (objB.getClass().getMethod("getError", null).invoke(objB, null) != null) {
                    this.f1549d.getClass();
                    o7.b("StandardAmazonWebServiceCallback");
                }
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            }
        }
        this.f1546a.a(objB);
    }

    @Override // com.amazon.identity.auth.device.a6
    public final void onNetworkError() {
        this.f1546a.b();
    }
}
