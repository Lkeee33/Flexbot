package com.amazon.ion.util;

import com.google.common.base.Ascii;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import net.sf.scuba.smartcards.ISOFileInfo;

/* JADX INFO: loaded from: classes24.dex */
class GzipOrRawInputStream extends FilterInputStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final byte[] GZIP_HEADER = {Ascii.US, ISOFileInfo.SECURITY_ATTR_EXP};

    public GzipOrRawInputStream(InputStream inputStream) throws IOException {
        this(inputStream, 512);
    }

    public GzipOrRawInputStream(InputStream inputStream, int i2) throws IOException {
        super(null);
        int length = GZIP_HEADER.length;
        byte[] bArr = new byte[length];
        PushbackInputStream pushbackInputStream = new PushbackInputStream(inputStream, 2);
        int i3 = 0;
        while (i3 < length) {
            int i4 = pushbackInputStream.read();
            if (i4 == -1) {
                break;
            }
            bArr[i3] = (byte) i4;
            i3++;
        }
        pushbackInputStream.unread(bArr, 0, i3);
        if (i3 == 2 && Arrays.equals(bArr, GZIP_HEADER)) {
            ((FilterInputStream) this).in = new GZIPInputStream(pushbackInputStream, i2);
        } else {
            ((FilterInputStream) this).in = pushbackInputStream;
        }
    }
}
