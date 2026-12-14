package com.amazon.identity.kcpsdk.common;

import com.amazon.identity.auth.device.jd;
import com.amazon.identity.auth.device.o7;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class WebResponseParser<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3095a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private jd f3097c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3099e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ParseError f3096b = ParseError.ParseErrorNoError;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WebResponseParserState f3098d = WebResponseParserState.Before_Parse;

    /* JADX INFO: compiled from: DCP */
    public enum WebResponseParserState {
        Before_Parse,
        Begin_Parse,
        Parsing,
        Completed
    }

    public WebResponseParser(String str) {
        this.f3095a = str;
    }

    private void a(WebResponseParserState webResponseParserState) {
        WebResponseParserState webResponseParserState2 = this.f3098d;
        WebResponseParserState webResponseParserState3 = WebResponseParserState.Before_Parse;
        if (webResponseParserState2 != webResponseParserState3 && webResponseParserState == WebResponseParserState.Begin_Parse) {
            o7.a("WebResponseParser", "%s: beginParse has been called more than once.", this.f3095a);
            return;
        }
        if (webResponseParserState2 == webResponseParserState3) {
            if (webResponseParserState == WebResponseParserState.Parsing) {
                o7.a("WebResponseParser", "%s: parseBodyChunk called before beginParse", this.f3095a);
                return;
            } else if (webResponseParserState == WebResponseParserState.Completed) {
                o7.a("WebResponseParser", "%s: endParse called before beginParse", this.f3095a);
                return;
            }
        } else if (webResponseParserState2 == WebResponseParserState.Begin_Parse) {
            if (webResponseParserState == WebResponseParserState.Completed && f()) {
                this.f3099e = true;
                return;
            } else if (webResponseParserState == WebResponseParserState.Parsing && !f()) {
                o7.a("WebResponseParser", "%s: shouldParseBody is false. parseBodyChunk should not be called", this.f3095a);
                return;
            }
        } else if (webResponseParserState2 == WebResponseParserState.Completed && webResponseParserState == WebResponseParserState.Parsing) {
            o7.a("WebResponseParser", "%s: parseBodyChunk called after endParse", this.f3095a);
            return;
        }
        this.f3098d = webResponseParserState;
    }

    public final ParseError a() {
        a(WebResponseParserState.Completed);
        if (this.f3096b != ParseError.ParseErrorNoError) {
            o7.a("WebResponseParser", "%s: endParse: called after another method returned a parse error.", this.f3095a);
            return this.f3096b;
        }
        e();
        if (this.f3096b == ParseError.ParseErrorMalformedBody) {
            if (this.f3099e) {
                o7.c("WebResponseParser", "%s: endParse called before parseBodyChunk. Confirm that this is by design.", this.f3095a);
            }
            o7.a("WebResponseParser", "%s: endParse: Malformed response. Confirm all received data is being properly passed to the parser, device capabilities are set properly, and no server-side behavior changes have occurred.", this.f3095a);
        }
        return this.f3096b;
    }

    public final void a(jd jdVar) {
        a(WebResponseParserState.Begin_Parse);
        this.f3097c = jdVar;
        boolean zB = b(jdVar);
        long jB = this.f3097c.b();
        if (jB < 200 || jB >= 300) {
            o7.b("WebResponseParser", "%s: HTTP Error: %d", this.f3095a, Long.valueOf(jB));
            if (zB) {
                return;
            }
            a(ParseError.ParseErrorHttpError);
        }
    }

    public final void a(ParseError parseError) {
        ParseError parseError2 = this.f3096b;
        if (parseError2 != ParseError.ParseErrorNoError) {
            o7.b("WebResponseParser", "%s: setParseError has been called more than once.  Was %s, Now %s.", this.f3095a, parseError2.name(), parseError.name());
        }
        this.f3096b = parseError;
    }

    public abstract void a(byte[] bArr, long j2);

    public final ParseError b() {
        return this.f3096b;
    }

    public final ParseError b(byte[] bArr, long j2) {
        a(WebResponseParserState.Parsing);
        if (this.f3096b != ParseError.ParseErrorNoError) {
            o7.a("WebResponseParser", "%s: parseBodyChunk: called after another method returned a parse error.", this.f3095a);
            return this.f3096b;
        }
        a(bArr, j2);
        if (this.f3096b == ParseError.ParseErrorMalformedBody) {
            o7.b("WebResponseParser", "%s: parseBodyChunk: Malformed response. confirm all received data is being properly passed to the parser, device capabilities are set properly, and no server-side behavior changes have occurred.", this.f3095a);
        }
        return this.f3096b;
    }

    public boolean b(jd jdVar) {
        return false;
    }

    public abstract T c();

    public final String d() {
        return this.f3095a;
    }

    public abstract void e();

    public boolean f() {
        return this.f3096b != ParseError.ParseErrorHttpError;
    }
}
