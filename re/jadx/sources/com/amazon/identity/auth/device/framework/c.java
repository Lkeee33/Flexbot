package com.amazon.identity.auth.device.framework;

import com.amazon.identity.auth.device.fc;
import com.amazon.identity.auth.device.n5;
import com.amazon.identity.auth.device.o7;
import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f1706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f1707b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteArrayOutputStream f1708c = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f1709d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f1710e = null;

    public c(URL url) throws IOException {
        if (url == null) {
            throw new IllegalArgumentException("url cannot be null");
        }
        URLConnection uRLConnectionA = n5.a(url);
        if (!(uRLConnectionA instanceof HttpURLConnection)) {
            throw new IllegalArgumentException("url must be at least http");
        }
        this.f1706a = (HttpURLConnection) uRLConnectionA;
    }

    public String a(String str) {
        List list = (List) this.f1707b.get(str);
        if (list == null || list.size() == 0) {
            return null;
        }
        return (String) list.get(0);
    }

    public final HttpURLConnection a() throws IOException {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) n5.a(this.f1706a.getURL());
        } catch (IOException e2) {
            o7.a("HttpURLConnectionBuilder", "IOException while cloning connection. Should not happen", e2);
            httpURLConnection = null;
        }
        if (httpURLConnection == null) {
            return null;
        }
        a(httpURLConnection);
        RetryLogic.a(httpURLConnection.getURL());
        String requestMethod = httpURLConnection.getRequestMethod();
        if ("POST".equalsIgnoreCase(requestMethod) || PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD.equalsIgnoreCase(requestMethod)) {
            try {
                try {
                    outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(this.f1708c.toByteArray());
                    fc.a(outputStream);
                } catch (SecurityException e3) {
                    o7.a("HttpURLConnectionBuilder", "Got a security exception while trying to establish connection. Verify that your app has internet access permission android.permission.INTERNET." + e3.getMessage());
                    throw new IOException(e3.getMessage());
                }
            } catch (Throwable th) {
                fc.a(outputStream);
                throw th;
            }
        }
        return httpURLConnection;
    }

    public void a(int i2) {
        this.f1709d = Integer.valueOf(i2);
    }

    public void a(long j2) {
        this.f1710e = Long.valueOf(j2);
    }

    public void a(String str, String str2) {
        List arrayList = (List) this.f1707b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f1707b.put(str, arrayList);
        }
        arrayList.add(str2);
    }

    public void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.setRequestMethod(this.f1706a.getRequestMethod());
            Integer num = this.f1709d;
            if (num != null) {
                httpURLConnection.setChunkedStreamingMode(num.intValue());
            }
            Long l2 = this.f1710e;
            if (l2 != null) {
                httpURLConnection.setFixedLengthStreamingMode(l2.longValue());
            }
            httpURLConnection.setInstanceFollowRedirects(this.f1706a.getInstanceFollowRedirects());
            httpURLConnection.setAllowUserInteraction(this.f1706a.getAllowUserInteraction());
            httpURLConnection.setConnectTimeout(this.f1706a.getConnectTimeout());
            httpURLConnection.setDefaultUseCaches(this.f1706a.getDefaultUseCaches());
            httpURLConnection.setDoInput(this.f1706a.getDoInput());
            httpURLConnection.setDoOutput(this.f1706a.getDoOutput());
            httpURLConnection.setIfModifiedSince(this.f1706a.getIfModifiedSince());
            httpURLConnection.setReadTimeout(this.f1706a.getReadTimeout());
            httpURLConnection.setUseCaches(this.f1706a.getUseCaches());
            for (Map.Entry entry : this.f1707b.entrySet()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    httpURLConnection.addRequestProperty((String) entry.getKey(), (String) it.next());
                }
            }
        } catch (ProtocolException unused) {
            throw new IllegalStateException("Connection has been already executed");
        }
    }

    public void a(boolean z2) {
        this.f1706a.setAllowUserInteraction(z2);
    }

    public void b(int i2) {
        this.f1706a.setConnectTimeout(i2);
    }

    public void b(long j2) {
        this.f1706a.setIfModifiedSince(j2);
    }

    public void b(String str) throws ProtocolException {
        this.f1706a.setRequestMethod(str);
    }

    public void b(String str, String str2) {
        List arrayList = (List) this.f1707b.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f1707b.put(str, arrayList);
        }
        arrayList.clear();
        arrayList.add(str2);
    }

    public void b(boolean z2) {
        this.f1706a.setDefaultUseCaches(z2);
    }

    public boolean b() {
        return this.f1706a.getAllowUserInteraction();
    }

    public int c() {
        return this.f1706a.getConnectTimeout();
    }

    public void c(int i2) {
        this.f1706a.setReadTimeout(i2);
    }

    public void c(boolean z2) {
        this.f1706a.setDoInput(z2);
    }

    public void d(boolean z2) {
        this.f1706a.setDoOutput(z2);
    }

    public boolean d() {
        return this.f1706a.getDefaultUseCaches();
    }

    public void e(boolean z2) {
        this.f1706a.setInstanceFollowRedirects(z2);
    }

    public boolean e() {
        return this.f1706a.getDoInput();
    }

    public void f(boolean z2) {
        this.f1706a.setUseCaches(z2);
    }

    public boolean f() {
        return this.f1706a.getDoOutput();
    }

    public long g() {
        return this.f1706a.getIfModifiedSince();
    }

    public final HttpURLConnection h() {
        return this.f1706a;
    }

    public boolean i() {
        return this.f1706a.getInstanceFollowRedirects();
    }

    public ByteArrayOutputStream j() {
        return this.f1708c;
    }

    public int k() {
        return this.f1706a.getReadTimeout();
    }

    public String l() {
        return this.f1706a.getRequestMethod();
    }

    public Map<String, List<String>> m() {
        return Collections.unmodifiableMap(this.f1707b);
    }

    public URL n() {
        return this.f1706a.getURL();
    }

    public boolean o() {
        return this.f1706a.getUseCaches();
    }

    public boolean p() {
        return this.f1706a.usingProxy();
    }

    public String toString() {
        return this.f1706a.toString();
    }
}
