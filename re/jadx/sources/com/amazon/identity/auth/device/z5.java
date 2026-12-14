package com.amazon.identity.auth.device;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class z5 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f3045a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteArrayOutputStream f3046b = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URLConnection f3047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private OutputStream f3048d;

    public z5(HttpURLConnection httpURLConnection) {
        this.f3047c = httpURLConnection;
    }

    public final void a() throws IOException {
        synchronized (this.f3045a) {
            OutputStream outputStream = this.f3047c.getOutputStream();
            this.f3048d = outputStream;
            outputStream.write(this.f3046b.toByteArray());
            flush();
        }
    }

    public final byte[] b() {
        byte[] byteArray;
        synchronized (this.f3045a) {
            byteArray = this.f3046b.toByteArray();
        }
        return byteArray;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        OutputStream outputStream = this.f3048d;
        if (outputStream != null) {
            outputStream.close();
        }
        super.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        OutputStream outputStream = this.f3048d;
        if (outputStream != null) {
            outputStream.flush();
        }
        super.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        synchronized (this.f3045a) {
            try {
                OutputStream outputStream = this.f3048d;
                if (outputStream != null) {
                    outputStream.write(i2);
                } else {
                    this.f3046b.write(i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
