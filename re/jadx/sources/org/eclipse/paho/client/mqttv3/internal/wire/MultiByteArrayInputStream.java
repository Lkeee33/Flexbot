package org.eclipse.paho.client.mqttv3.internal.wire;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes21.dex */
public final class MultiByteArrayInputStream extends InputStream {
    public byte[] bytesA;
    public byte[] bytesB;
    public int lengthA;
    public int lengthB;
    public int offsetA;
    public int offsetB;
    public int pos;

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2;
        int i3 = this.pos;
        int i4 = this.lengthA;
        if (i3 < i4) {
            i2 = this.bytesA[this.offsetA + i3];
        } else {
            if (i3 >= this.lengthB + i4) {
                return -1;
            }
            i2 = this.bytesB[(this.offsetB + i3) - i4];
        }
        if (i2 < 0) {
            i2 += 256;
        }
        this.pos = i3 + 1;
        return i2;
    }
}
