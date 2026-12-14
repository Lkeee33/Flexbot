package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.common.ParseError;
import com.amazon.identity.kcpsdk.common.WebResponseParser;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class kd implements d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected WebResponseParser f2052a;

    public kd(WebResponseParser webResponseParser) {
        this.f2052a = webResponseParser;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError a(byte[] bArr, int i2) {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            return webResponseParser.b(bArr, i2);
        }
        return null;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final void a(jd jdVar) {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            webResponseParser.a(jdVar);
        }
    }

    @Override // com.amazon.identity.auth.device.d6
    public final boolean a() {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            return webResponseParser.f();
        }
        return false;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final Object b() {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            return webResponseParser.c();
        }
        return null;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError c() {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            return webResponseParser.a();
        }
        return null;
    }

    @Override // com.amazon.identity.auth.device.d6
    public final ParseError d() {
        WebResponseParser webResponseParser = this.f2052a;
        if (webResponseParser != null) {
            return webResponseParser.b();
        }
        return null;
    }
}
