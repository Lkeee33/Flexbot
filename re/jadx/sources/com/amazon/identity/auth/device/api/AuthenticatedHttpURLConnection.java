package com.amazon.identity.auth.device.api;

import android.annotation.TargetApi;
import com.amazon.identity.auth.device.framework.q;
import com.amazon.identity.auth.device.z5;
import com.amazon.identity.auth.request.a;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
class AuthenticatedHttpURLConnection extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HttpURLConnection f1135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AuthenticationMethod f1136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object[] f1137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z5 f1138g;

    public AuthenticatedHttpURLConnection(URL url, HttpURLConnection httpURLConnection, AuthenticationMethod authenticationMethod) {
        super(url);
        this.f1137f = new Object[0];
        this.f1136e = authenticationMethod;
        this.f1135d = httpURLConnection;
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f1135d.addRequestProperty(str, str2);
    }

    public final byte[] b() {
        synchronized (this.f1137f) {
            try {
                z5 z5Var = this.f1138g;
                if (z5Var == null) {
                    return new byte[0];
                }
                return z5Var.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f1135d.getAllowUserInteraction();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public int getConnectTimeout() {
        return this.f1135d.getConnectTimeout();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f1135d.getDefaultUseCaches();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public boolean getDoInput() {
        return this.f1135d.getDoInput();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public boolean getDoOutput() {
        return this.f1135d.getDoOutput();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f1135d.getIfModifiedSince();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f1135d.getInstanceFollowRedirects();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        z5 z5Var;
        synchronized (this.f1137f) {
            try {
                if (this.f1138g == null) {
                    this.f1138g = new z5(this.f1135d);
                }
                z5Var = this.f1138g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5Var;
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public int getReadTimeout() {
        return this.f1135d.getReadTimeout();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f1135d.getRequestMethod();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f1135d.getRequestProperties();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f1135d.getRequestProperty(str);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public URL getURL() {
        return this.f1135d.getURL();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public boolean getUseCaches() {
        return this.f1135d.getUseCaches();
    }

    @Override // com.amazon.identity.auth.device.framework.q
    public HttpURLConnection performOnConnectionRequested() throws IOException {
        this.f1136e.a(new a<AuthenticatedHttpURLConnection>(this) { // from class: com.amazon.identity.auth.device.api.AuthenticatedHttpURLConnection.1
            @Override // com.amazon.identity.auth.request.a
            public byte[] getBody() {
                return getUrlConnection().b();
            }
        });
        synchronized (this.f1137f) {
            try {
                z5 z5Var = this.f1138g;
                if (z5Var != null) {
                    z5Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f1135d;
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setAllowUserInteraction(boolean z2) {
        this.f1135d.setAllowUserInteraction(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i2) {
        this.f1135d.setChunkedStreamingMode(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setConnectTimeout(int i2) {
        this.f1135d.setConnectTimeout(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setDefaultUseCaches(boolean z2) {
        this.f1135d.setDefaultUseCaches(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setDoInput(boolean z2) {
        this.f1135d.setDoInput(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setDoOutput(boolean z2) {
        this.f1135d.setDoOutput(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i2) {
        this.f1135d.setFixedLengthStreamingMode(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    @TargetApi(19)
    public void setFixedLengthStreamingMode(long j2) {
        this.f1135d.setFixedLengthStreamingMode(j2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setIfModifiedSince(long j2) {
        this.f1135d.setIfModifiedSince(j2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z2) {
        this.f1135d.setInstanceFollowRedirects(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setReadTimeout(int i2) {
        this.f1135d.setReadTimeout(i2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f1135d.setRequestMethod(str);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f1135d.setRequestProperty(str, str2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public void setUseCaches(boolean z2) {
        this.f1135d.setUseCaches(z2);
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.URLConnection
    public String toString() {
        return this.f1135d.toString();
    }

    @Override // com.amazon.identity.auth.device.framework.q, java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f1135d.usingProxy();
    }
}
