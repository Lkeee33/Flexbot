package org.bouncycastle.mime.encoding;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes21.dex */
public class QuotedPrintableInputStream extends FilterInputStream {
    public QuotedPrintableInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i2;
        int i3;
        int i4 = ((FilterInputStream) this).in.read();
        if (i4 == -1) {
            return -1;
        }
        while (i4 == 61) {
            int i5 = ((FilterInputStream) this).in.read();
            if (i5 == -1) {
                throw new IllegalStateException("Quoted '=' at end of stream");
            }
            if (i5 == 13) {
                i4 = ((FilterInputStream) this).in.read();
                if (i4 == 10) {
                }
            } else if (i5 != 10) {
                if (i5 >= 48 && i5 <= 57) {
                    i2 = i5 - 48;
                } else {
                    if (i5 < 65 || i5 > 70) {
                        throw new IllegalStateException("Expecting '0123456789ABCDEF after quote that was not immediately followed by LF or CRLF");
                    }
                    i2 = i5 - 55;
                }
                int i6 = i2 << 4;
                int i7 = ((FilterInputStream) this).in.read();
                if (i7 >= 48 && i7 <= 57) {
                    i3 = i7 - 48;
                } else {
                    if (i7 < 65 || i7 > 70) {
                        throw new IllegalStateException("Expecting second '0123456789ABCDEF after quote that was not immediately followed by LF or CRLF");
                    }
                    i3 = i7 - 55;
                }
                return i3 | i6;
            }
            i4 = ((FilterInputStream) this).in.read();
        }
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 != i3) {
            int i5 = read();
            if (i5 < 0) {
                break;
            }
            bArr[i4 + i2] = (byte) i5;
            i4++;
        }
        if (i4 == 0) {
            return -1;
        }
        return i4;
    }
}
