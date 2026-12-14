package com.amazon.identity.auth.device;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class mb extends HttpURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f2099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f2100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f2101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOException f2102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f2103e;

    public mb(HttpURLConnection httpURLConnection) {
        super(httpURLConnection.getURL());
        this.f2099a = new Object[0];
        this.f2100b = httpURLConnection;
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        this.f2100b.addRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public final void connect() throws IOException {
        this.f2100b.connect();
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        this.f2100b.disconnect();
    }

    @Override // java.net.URLConnection
    public final boolean getAllowUserInteraction() {
        return this.f2100b.getAllowUserInteraction();
    }

    @Override // java.net.URLConnection
    public final int getConnectTimeout() {
        return this.f2100b.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public final Object getContent() throws IOException {
        return this.f2100b.getContent();
    }

    @Override // java.net.URLConnection
    public final Object getContent(Class[] clsArr) throws IOException {
        return this.f2100b.getContent(clsArr);
    }

    @Override // java.net.URLConnection
    public final String getContentEncoding() {
        return this.f2100b.getContentEncoding();
    }

    @Override // java.net.URLConnection
    public final int getContentLength() {
        return this.f2100b.getContentLength();
    }

    @Override // java.net.URLConnection
    public final String getContentType() {
        return this.f2100b.getContentType();
    }

    @Override // java.net.URLConnection
    public final long getDate() {
        return this.f2100b.getDate();
    }

    @Override // java.net.URLConnection
    public final boolean getDefaultUseCaches() {
        return this.f2100b.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public final boolean getDoInput() {
        return this.f2100b.getDoInput();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.f2100b.getDoOutput();
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        ByteArrayInputStream byteArrayInputStream;
        synchronized (this.f2099a) {
            if (this.f2103e == null) {
                try {
                    try {
                        InputStream errorStream = this.f2100b.getErrorStream();
                        if (errorStream != null) {
                            this.f2103e = fc.a(errorStream);
                        } else {
                            o7.b("ResetableHttpURLConnection", "No Error Stream found");
                            this.f2103e = new byte[0];
                        }
                        fc.a((Closeable) errorStream);
                    } catch (IOException unused) {
                        this.f2103e = new byte[0];
                        fc.a((Closeable) null);
                    }
                } catch (Throwable th) {
                    fc.a((Closeable) null);
                    throw th;
                }
            }
            byteArrayInputStream = new ByteArrayInputStream(this.f2103e);
        }
        return byteArrayInputStream;
    }

    @Override // java.net.URLConnection
    public final long getExpiration() {
        return this.f2100b.getExpiration();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i2) {
        return this.f2100b.getHeaderField(i2);
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        return this.f2100b.getHeaderField(str);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final long getHeaderFieldDate(String str, long j2) {
        return this.f2100b.getHeaderFieldDate(str, j2);
    }

    @Override // java.net.URLConnection
    public final int getHeaderFieldInt(String str, int i2) {
        return this.f2100b.getHeaderFieldInt(str, i2);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderFieldKey(int i2) {
        return this.f2100b.getHeaderFieldKey(i2);
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getHeaderFields() {
        return this.f2100b.getHeaderFields();
    }

    @Override // java.net.URLConnection
    public final long getIfModifiedSince() {
        return this.f2100b.getIfModifiedSince();
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() throws IOException {
        ByteArrayInputStream byteArrayInputStream;
        synchronized (this.f2099a) {
            if (this.f2101c == null && this.f2102d == null) {
                InputStream inputStream = null;
                try {
                    try {
                        inputStream = this.f2100b.getInputStream();
                        this.f2101c = fc.a(inputStream);
                        fc.a((Closeable) inputStream);
                    } catch (IOException e2) {
                        this.f2101c = new byte[0];
                        this.f2102d = e2;
                        throw e2;
                    }
                } catch (Throwable th) {
                    fc.a((Closeable) inputStream);
                    throw th;
                }
            }
            IOException iOException = this.f2102d;
            if (iOException != null) {
                throw iOException;
            }
            byteArrayInputStream = new ByteArrayInputStream(this.f2101c);
        }
        return byteArrayInputStream;
    }

    @Override // java.net.HttpURLConnection
    public final boolean getInstanceFollowRedirects() {
        return this.f2100b.getInstanceFollowRedirects();
    }

    @Override // java.net.URLConnection
    public final long getLastModified() {
        return this.f2100b.getLastModified();
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() throws IOException {
        return this.f2100b.getOutputStream();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final Permission getPermission() throws IOException {
        return this.f2100b.getPermission();
    }

    @Override // java.net.URLConnection
    public final int getReadTimeout() {
        return this.f2100b.getReadTimeout();
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.f2100b.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map<String, List<String>> getRequestProperties() {
        return this.f2100b.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.f2100b.getRequestProperty(str);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws IOException {
        return this.f2100b.getResponseCode();
    }

    @Override // java.net.HttpURLConnection
    public final String getResponseMessage() throws IOException {
        return this.f2100b.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final URL getURL() {
        return this.f2100b.getURL();
    }

    @Override // java.net.URLConnection
    public final boolean getUseCaches() {
        return this.f2100b.getUseCaches();
    }

    @Override // java.net.URLConnection
    public final void setAllowUserInteraction(boolean z2) {
        this.f2100b.setAllowUserInteraction(z2);
    }

    @Override // java.net.HttpURLConnection
    public final void setChunkedStreamingMode(int i2) {
        this.f2100b.setChunkedStreamingMode(i2);
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i2) {
        this.f2100b.setConnectTimeout(i2);
    }

    @Override // java.net.URLConnection
    public final void setDefaultUseCaches(boolean z2) {
        this.f2100b.setDefaultUseCaches(z2);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z2) {
        this.f2100b.setDoInput(z2);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z2) {
        this.f2100b.setDoInput(z2);
    }

    @Override // java.net.HttpURLConnection
    public final void setFixedLengthStreamingMode(int i2) {
        this.f2100b.setFixedLengthStreamingMode(i2);
    }

    @Override // java.net.URLConnection
    public final void setIfModifiedSince(long j2) {
        this.f2100b.setIfModifiedSince(j2);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z2) {
        this.f2100b.setInstanceFollowRedirects(z2);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i2) {
        this.f2100b.setReadTimeout(i2);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.f2100b.setRequestMethod(str);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        this.f2100b.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z2) {
        this.f2100b.setUseCaches(z2);
    }

    @Override // java.net.URLConnection
    public final String toString() {
        return this.f2100b.toString();
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.f2100b.usingProxy();
    }
}
