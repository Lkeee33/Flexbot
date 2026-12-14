package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes21.dex */
public final class CountingInputStream extends InputStream {
    public int counter = 0;
    public final InputStream in;

    public CountingInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.in.read();
        if (i2 != -1) {
            this.counter++;
        }
        return i2;
    }
}
