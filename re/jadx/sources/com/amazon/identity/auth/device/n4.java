package com.amazon.identity.auth.device;

import com.amazon.identity.kcpsdk.auth.DeregisterDeviceErrorType;
import com.amazon.identity.kcpsdk.common.ParseError;
import com.amazon.identity.kcpsdk.common.WebResponseParser;
import org.w3c.dom.Document;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n4 extends WebResponseParser<m4> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd f2120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m4 f2121g;

    public n4() {
        super("com.amazon.identity.kcpsdk.auth.DeregisterDeviceResponseParser");
        this.f2120f = new zd();
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void a(byte[] bArr, long j2) {
        this.f2120f.a(bArr, j2);
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final m4 c() {
        return this.f2121g;
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void e() {
        Document documentA = this.f2120f.a();
        if (documentA == null) {
            a(ParseError.ParseErrorMalformedBody);
            return;
        }
        m4 m4Var = new m4();
        if (q5.a(documentA) != null) {
            m4Var.a(new k4(DeregisterDeviceErrorType.DeregisterDeviceErrorTypeFailed));
        }
        this.f2121g = m4Var;
    }
}
