package dodola.lib.dspatch;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream;

/* JADX INFO: loaded from: classes19.dex */
public class BSUtil {
    public static final int BUFFER_SIZE = 8192;
    public static final int HEADER_SIZE = 32;

    public static long BZ2_bzRead(InputStream inputStream, byte[] bArr, long j2, long j3) throws IOException {
        long j4 = 0;
        while (j4 < j3) {
            int i2 = inputStream.read(bArr, (int) (j2 + j4), (int) (j3 - j4));
            if (i2 == -1) {
                throw new IOException("Bzip2 EOF");
            }
            j4 += (long) i2;
        }
        return j3;
    }

    public static byte[] inputStreamToByte(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr, 0, 8192);
            if (i2 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public static long offtin(byte[] bArr, int i2) {
        int i3 = i2 + 7;
        byte b2 = bArr[i3];
        long unsigned = b2 & 127;
        boolean z2 = (b2 & 128) != 0;
        for (int i4 = 6; i4 >= 0; i4--) {
            i3--;
            unsigned = (unsigned * 256) + ((long) toUnsigned(bArr[i3]));
        }
        return z2 ? -unsigned : unsigned;
    }

    public static InputStream readBzip2Data(byte[] bArr, long j2, long j3) throws IOException {
        if (j3 == -1) {
            j3 = ((long) bArr.length) - j2;
        }
        return new BZip2CompressorInputStream(new ByteArrayInputStream(bArr, (int) j2, (int) j3));
    }

    public static final boolean readFromStream(InputStream inputStream, byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i4 < i3) {
            int i5 = inputStream.read(bArr, i2 + i4, i3 - i4);
            if (i5 < 0) {
                return false;
            }
            i4 += i5;
        }
        return true;
    }

    public static byte toSigned(int i2) {
        return i2 < 128 ? (byte) i2 : (byte) (i2 - 256);
    }

    public static short toUnsigned(byte b2) {
        return b2 >= 0 ? b2 : (short) (b2 + 256);
    }
}
