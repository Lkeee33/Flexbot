package coil3.svg.internal;

import java.io.IOException;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class UtilsKt {
    public static final String MIME_TYPE_SVG = "image/svg+xml";
    public static final int SVG_DEFAULT_SIZE = 512;
    public static final long SVG_SIZE_BYTES = 2048;

    public static final long indexOf(BufferedSource bufferedSource, ByteString byteString, long j2, long j3) throws IOException {
        if (byteString.getSize$okio() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte bInternalGet$okio = byteString.internalGet$okio(0);
        long size$okio = j3 - ((long) byteString.getSize$okio());
        long j4 = j2;
        while (j4 < size$okio) {
            BufferedSource bufferedSource2 = bufferedSource;
            long jIndexOf = bufferedSource2.indexOf(bInternalGet$okio, j4, size$okio);
            if (jIndexOf == -1 || bufferedSource2.rangeEquals(jIndexOf, byteString)) {
                return jIndexOf;
            }
            j4 = jIndexOf + 1;
            bufferedSource = bufferedSource2;
        }
        return -1L;
    }
}
