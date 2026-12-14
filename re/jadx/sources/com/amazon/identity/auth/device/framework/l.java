package com.amazon.identity.auth.device.framework;

import android.content.Context;
import com.amazon.identity.auth.device.mb;
import com.amazon.identity.auth.device.o5;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.s7;
import com.amazon.identity.auth.device.wc;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class l extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f1753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f1754j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f1755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RetryLogic f1756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o5 f1757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final wc f1758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f1759h;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        f1753i = (int) timeUnit.convert(1L, timeUnit2);
        f1754j = (int) timeUnit.convert(10L, timeUnit2);
    }

    public l(d dVar, RetryLogic retryLogic, wc wcVar, Context context) {
        super(dVar.n());
        this.f1755d = dVar;
        this.f1756e = retryLogic;
        this.f1757f = new o5(f1753i, f1754j);
        this.f1758g = wcVar;
        this.f1759h = context;
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        this.f1755d.a(str, str2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.f1755d.b();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final int getConnectTimeout() {
        return this.f1755d.c();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.f1755d.d();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final boolean getDoInput() {
        return this.f1755d.e();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final boolean getDoOutput() {
        return this.f1755d.f();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final long getIfModifiedSince() {
        return this.f1755d.g();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.f1755d.i();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final OutputStream getOutputStream() throws IOException {
        return this.f1755d.j();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final int getReadTimeout() {
        return this.f1755d.k();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.f1755d.l();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.f1755d.m();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.f1755d.a(str);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final URL getURL() {
        return this.f1755d.n();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final boolean getUseCaches() {
        return this.f1755d.o();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0099, please report this as an issue */
    @Override // com.amazon.identity.auth.device.framework.q
    public final HttpURLConnection performOnConnectionRequested() throws IOException {
        mb mbVar;
        RetryLogic.a aVarA;
        do {
            try {
                mbVar = new mb(this.f1755d.a());
                aVarA = this.f1756e.a(mbVar, this.f1757f.b(), this.f1758g);
                if (aVarA == null || aVarA.d() || aVarA.c()) {
                    return mbVar;
                }
                mbVar.disconnect();
                int iA = this.f1757f.a();
                Locale locale = Locale.ENGLISH;
                o7.a("RetryableHttpURLConnection", "Connection failed. We will attempt to the " + this.f1757f.b() + " retry");
                try {
                    Thread.sleep(iA);
                } catch (InterruptedException e2) {
                    o7.b("RetryableHttpURLConnection", "Backoff wait interrupted", e2);
                }
            } catch (IOException e3) {
                this.f1758g.a(s7.b(((HttpURLConnection) this).url), 1.0d);
                this.f1758g.a(s7.a(((HttpURLConnection) this).url, e3, this.f1759h), 1.0d);
                throw e3;
            }
        } while (this.f1757f.b() < 2);
        RetryLogic.RetryErrorMessageFromServerSide retryErrorMessageFromServerSideB = aVarA.b();
        IOException iOExceptionA = aVarA.a();
        if (retryErrorMessageFromServerSideB != null) {
            o7.b("RetryableHttpURLConnection", "Connection failed: " + retryErrorMessageFromServerSideB.getReason());
            if (!retryErrorMessageFromServerSideB.equals(RetryLogic.RetryErrorMessageFromServerSide.ServerInternalError) && !retryErrorMessageFromServerSideB.equals(RetryLogic.RetryErrorMessageFromServerSide.InvalidJSON)) {
                if (iOExceptionA != null) {
                    o7.a("RetryableHttpURLConnection", "All retries failed. Aborting request");
                    String str = s7.c(mbVar.getURL()) + ":AllRetriesFailed";
                    o7.a((wc) null, "RetryableHttpURLConnection", str, str);
                    throw iOExceptionA;
                }
            }
        } else if (iOExceptionA != null) {
            o7.a("RetryableHttpURLConnection", "All retries failed. Aborting request");
            String str2 = s7.c(mbVar.getURL()) + ":AllRetriesFailed";
            o7.a((wc) null, "RetryableHttpURLConnection", str2, str2);
            throw iOExceptionA;
        }
        return mbVar;
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setAllowUserInteraction(boolean z2) {
        this.f1755d.a(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i2) {
        this.f1755d.a(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setConnectTimeout(int i2) {
        this.f1755d.b(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setDefaultUseCaches(boolean z2) {
        this.f1755d.b(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setDoInput(boolean z2) {
        this.f1755d.c(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setDoOutput(boolean z2) {
        this.f1755d.d(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i2) {
        this.f1755d.a(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(long j2) {
        this.f1755d.a(j2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setIfModifiedSince(long j2) {
        this.f1755d.b(j2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z2) {
        this.f1755d.e(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setReadTimeout(int i2) {
        this.f1755d.c(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.f1755d.b(str);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        this.f1755d.b(str, str2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final void setUseCaches(boolean z2) {
        this.f1755d.f(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public final String toString() {
        return this.f1755d.toString();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.f1755d.p();
    }
}
