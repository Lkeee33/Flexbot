package com.amazon.identity.auth.device.framework;

import com.amazon.identity.auth.device.diagnose.MAPCommonError;
import com.amazon.identity.auth.device.o7;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class q extends HttpURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpURLConnection f1774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f1776c;

    public q(URL url) {
        super(url);
        this.f1775b = false;
        this.f1776c = null;
    }

    private synchronized void a() throws IOException {
        if (this.f1775b) {
            return;
        }
        if (this.f1776c != null) {
            o7.b("WrappableHttpURLConnection", "The first connection attempt ended in IOException so throwing the same");
            throw this.f1776c;
        }
        try {
            HttpURLConnection httpURLConnectionPerformOnConnectionRequested = performOnConnectionRequested();
            this.f1774a = httpURLConnectionPerformOnConnectionRequested;
            if (httpURLConnectionPerformOnConnectionRequested == null) {
                throw new IOException("Connection could not be established");
            }
            this.f1775b = true;
        } catch (IOException e2) {
            this.f1776c = e2;
            if (e2 instanceof SSLHandshakeException) {
                o7.a("WrappableHttpURLConnection", "SSL Handshake fail when performOnConnectionRequested", e2);
            }
            throw e2;
        }
    }

    private void a(IOException iOException) {
        String str;
        if (iOException instanceof SSLHandshakeException) {
            URL url = getURL();
            if (url != null) {
                str = "Request host:" + url.getHost();
            } else {
                str = null;
            }
            MAPCommonError.SSLHandshakeException.addContextLog(str);
        }
    }

    @Override // java.net.URLConnection
    public abstract void addRequestProperty(String str, String str2);

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        try {
            a();
            this.f1774a.connect();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.HttpURLConnection
    public synchronized void disconnect() {
        if (this.f1775b) {
            this.f1774a.disconnect();
        }
    }

    @Override // java.net.URLConnection
    public abstract boolean getAllowUserInteraction();

    @Override // java.net.URLConnection
    public abstract int getConnectTimeout();

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        try {
            a();
            return this.f1774a.getContent();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        try {
            a();
            return this.f1774a.getContent(clsArr);
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        try {
            a();
            return this.f1774a.getContentEncoding();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get Content Encoding", e2);
            return null;
        }
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        try {
            a();
            return this.f1774a.getContentLength();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get Content Length", e2);
            return 0;
        }
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        try {
            a();
            return this.f1774a.getContentType();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get Content Type", e2);
            return null;
        }
    }

    @Override // java.net.URLConnection
    public long getDate() {
        try {
            a();
            return this.f1774a.getDate();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get Date", e2);
            return 0L;
        }
    }

    @Override // java.net.URLConnection
    public abstract boolean getDefaultUseCaches();

    @Override // java.net.URLConnection
    public abstract boolean getDoInput();

    @Override // java.net.URLConnection
    public abstract boolean getDoOutput();

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        HttpURLConnection httpURLConnection = this.f1774a;
        if (httpURLConnection != null) {
            return httpURLConnection.getErrorStream();
        }
        return null;
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        try {
            a();
            return this.f1774a.getExpiration();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get expiration", e2);
            return 0L;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i2) {
        try {
            a();
            return this.f1774a.getHeaderField(i2);
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header field", e2);
            return null;
        }
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        try {
            a();
            return this.f1774a.getHeaderField(str);
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header field", e2);
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j2) {
        try {
            a();
            return this.f1774a.getHeaderFieldDate(str, j2);
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header field date", e2);
            return j2;
        }
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i2) {
        try {
            a();
            return this.f1774a.getHeaderFieldInt(str, i2);
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header field int", e2);
            return i2;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i2) {
        try {
            a();
            return this.f1774a.getHeaderFieldKey(i2);
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header field key", e2);
            return null;
        }
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        try {
            a();
            return this.f1774a.getHeaderFields();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get header fields", e2);
            return new HashMap();
        }
    }

    @Override // java.net.URLConnection
    public abstract long getIfModifiedSince();

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        try {
            a();
            return this.f1774a.getInputStream();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.HttpURLConnection
    public abstract boolean getInstanceFollowRedirects();

    @Override // java.net.URLConnection
    public long getLastModified() {
        try {
            a();
            return this.f1774a.getLastModified();
        } catch (IOException e2) {
            a(e2);
            o7.a("WrappableHttpURLConnection", "Could not get last modified date", e2);
            return 0L;
        }
    }

    @Override // java.net.URLConnection
    public abstract OutputStream getOutputStream() throws IOException;

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        try {
            a();
            return this.f1774a.getPermission();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.URLConnection
    public abstract int getReadTimeout();

    @Override // java.net.HttpURLConnection
    public abstract String getRequestMethod();

    @Override // java.net.URLConnection
    public abstract Map<String, List<String>> getRequestProperties();

    @Override // java.net.URLConnection
    public abstract String getRequestProperty(String str);

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        try {
            a();
            return this.f1774a.getResponseCode();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        try {
            a();
            return this.f1774a.getResponseMessage();
        } catch (IOException e2) {
            a(e2);
            throw e2;
        }
    }

    @Override // java.net.URLConnection
    public abstract URL getURL();

    @Override // java.net.URLConnection
    public abstract boolean getUseCaches();

    public abstract HttpURLConnection performOnConnectionRequested() throws IOException;

    @Override // java.net.URLConnection
    public abstract void setAllowUserInteraction(boolean z2);

    @Override // java.net.HttpURLConnection
    public abstract void setChunkedStreamingMode(int i2);

    @Override // java.net.URLConnection
    public abstract void setConnectTimeout(int i2);

    @Override // java.net.URLConnection
    public abstract void setDefaultUseCaches(boolean z2);

    @Override // java.net.URLConnection
    public abstract void setDoInput(boolean z2);

    @Override // java.net.URLConnection
    public abstract void setDoOutput(boolean z2);

    @Override // java.net.HttpURLConnection
    public abstract void setFixedLengthStreamingMode(int i2);

    @Override // java.net.HttpURLConnection
    public abstract void setFixedLengthStreamingMode(long j2);

    @Override // java.net.URLConnection
    public abstract void setIfModifiedSince(long j2);

    @Override // java.net.HttpURLConnection
    public abstract void setInstanceFollowRedirects(boolean z2);

    @Override // java.net.URLConnection
    public abstract void setReadTimeout(int i2);

    @Override // java.net.HttpURLConnection
    public abstract void setRequestMethod(String str) throws ProtocolException;

    @Override // java.net.URLConnection
    public abstract void setRequestProperty(String str, String str2);

    @Override // java.net.URLConnection
    public abstract void setUseCaches(boolean z2);

    @Override // java.net.URLConnection
    public abstract String toString();

    @Override // java.net.HttpURLConnection
    public abstract boolean usingProxy();
}
