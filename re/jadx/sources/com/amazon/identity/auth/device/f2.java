package com.amazon.identity.auth.device;

import coil3.util.UtilsKt;
import com.amazon.identity.kcpsdk.common.FIRSErrorType;
import com.amazon.identity.kcpsdk.common.ParseError;
import com.amazon.identity.kcpsdk.common.WebResponseParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class f2<T> extends WebResponseParser<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zd f1565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final WebResponseParser<T> f1566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ParseError f1567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ParseError f1568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1570k;

    public f2() {
        super("com.amazon.identity.kcpsdk.auth.AuthenticatedResponseHandler");
        this.f1565f = new zd();
        this.f1566g = null;
        ParseError parseError = ParseError.ParseErrorNoError;
        this.f1567h = parseError;
        this.f1568i = parseError;
        this.f1569j = true;
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void a(byte[] bArr, long j2) {
        WebResponseParser<T> webResponseParser;
        ParseError parseError = this.f1568i;
        ParseError parseError2 = ParseError.ParseErrorNoError;
        if (parseError == parseError2 && this.f1570k) {
            this.f1565f.a(bArr, j2);
        }
        if (this.f1567h == parseError2 && (webResponseParser = this.f1566g) != null && webResponseParser.f()) {
            this.f1567h = this.f1566g.b(bArr, j2);
        }
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final boolean b(jd jdVar) {
        WebResponseParser<T> webResponseParser = this.f1566g;
        if (webResponseParser != null) {
            webResponseParser.a(jdVar);
        }
        long jB = jdVar.b();
        String strA = jdVar.a();
        boolean z2 = jB == 500 || (jB == 200 && (strA == null || UtilsKt.MIME_TYPE_XML.equals(strA)));
        this.f1570k = z2;
        if (z2) {
            o7.b("AuthenticatedResponseHandler", "AuthenticatedResponseHandler: beginParse: Response could be an authentication error. Will try to parse as an authentication error. Status Code: %d Content-Type: %s", Long.valueOf(jB), strA);
        }
        return true;
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final T c() {
        WebResponseParser<T> webResponseParser = this.f1566g;
        if (webResponseParser == null) {
            return null;
        }
        return webResponseParser.c();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final void e() {
        WebResponseParser<T> webResponseParser;
        boolean z2;
        Document documentA;
        Element elementA;
        Element elementA2;
        if (this.f1570k) {
            if (this.f1568i == ParseError.ParseErrorNoError && (documentA = this.f1565f.a()) != null) {
                p5 p5VarA = q5.a(documentA);
                z2 = false;
                if (p5VarA == null || p5VarA.b() != FIRSErrorType.FIRSErrorTypeInternalError) {
                    Element documentElement = documentA.getDocumentElement();
                    if (!((documentElement == null || !documentElement.getTagName().equals("Errors") || (elementA = ae.a(documentElement, "Error")) == null || (elementA2 = ae.a(elementA, "Code")) == null) ? false : "DEVICE_MASTER_SERVICE_ERROR".equals(elementA2.getTextContent()))) {
                        z2 = true;
                    }
                }
                o7.b("AuthenticatedResponseHandler", "AuthenticatedResponseHandler: endParse: Server returned an authentication error. You can ignore any malformed response errors from the inner parser.");
            } else {
                z2 = true;
            }
            this.f1569j = z2;
        }
        if (this.f1567h == ParseError.ParseErrorNoError && (webResponseParser = this.f1566g) != null && webResponseParser.f()) {
            this.f1567h = this.f1566g.a();
        }
        a(this.f1569j ? this.f1567h : this.f1568i);
    }

    @Override // com.amazon.identity.kcpsdk.common.WebResponseParser
    public final boolean f() {
        WebResponseParser<T> webResponseParser = this.f1566g;
        return (webResponseParser != null && webResponseParser.f()) || this.f1570k;
    }

    public final boolean g() {
        return this.f1569j;
    }
}
