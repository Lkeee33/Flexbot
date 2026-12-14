package net.sf.scuba.tlv;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes20.dex */
public class TLVUtil implements ASN1Constants {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba.tlv");

    private TLVUtil() {
    }

    public static byte[] getLengthAsBytes(int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (i2 < 128) {
            byteArrayOutputStream.write(i2);
        } else {
            int iLog = log(i2, 256);
            byteArrayOutputStream.write(iLog | 128);
            for (int i3 = 0; i3 < iLog; i3++) {
                int i4 = ((iLog - i3) - 1) * 8;
                byteArrayOutputStream.write(((255 << i4) & i2) >> i4);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static int getLengthLength(int i2) {
        return getLengthAsBytes(i2).length;
    }

    public static byte[] getTagAsBytes(int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iLog = ((int) (Math.log(i2) / Math.log(256.0d))) + 1;
        for (int i3 = 0; i3 < iLog; i3++) {
            int i4 = ((iLog - i3) - 1) * 8;
            byteArrayOutputStream.write(((255 << i4) & i2) >> i4);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int tagClass = getTagClass(i2);
        if (tagClass == 1) {
            byteArray[0] = (byte) (byteArray[0] | 64);
        } else if (tagClass == 2) {
            byteArray[0] = (byte) (byteArray[0] | 128);
        } else if (tagClass == 3) {
            byteArray[0] = (byte) (byteArray[0] | 192);
        }
        if (!isPrimitive(i2)) {
            byteArray[0] = (byte) (byteArray[0] | 32);
        }
        return byteArray;
    }

    public static int getTagClass(int i2) {
        int i3 = 3;
        while (i3 >= 0 && ((255 << (i3 * 8)) & i2) == 0) {
            i3--;
        }
        int i4 = i3 * 8;
        int i5 = ((i2 & (255 << i4)) >> i4) & 192;
        if (i5 == 0) {
            return 0;
        }
        if (i5 != 64) {
            return i5 != 128 ? 3 : 2;
        }
        return 1;
    }

    public static int getTagLength(int i2) {
        return getTagAsBytes(i2).length;
    }

    public static boolean isPrimitive(int i2) {
        int i3 = 3;
        while (i3 >= 0 && ((255 << (i3 * 8)) & i2) == 0) {
            i3--;
        }
        int i4 = i3 * 8;
        return (((i2 & (255 << i4)) >> i4) & 32) == 0;
    }

    private static int log(int i2, int i3) {
        int i4 = 0;
        while (i2 > 0) {
            i2 /= i3;
            i4++;
        }
        return i4;
    }

    public static byte[] unwrapDO(int i2, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            throw new IllegalArgumentException("Wrapped data is null or length < 2");
        }
        TLVInputStream tLVInputStream = new TLVInputStream(new ByteArrayInputStream(bArr));
        try {
            try {
                int tag = tLVInputStream.readTag();
                if (tag != i2) {
                    throw new IllegalArgumentException("Expected tag " + Integer.toHexString(i2) + ", found tag " + Integer.toHexString(tag));
                }
                int length = tLVInputStream.readLength();
                byte[] bArr2 = new byte[length];
                System.arraycopy(tLVInputStream.readValue(), 0, bArr2, 0, length);
                try {
                    tLVInputStream.close();
                    return bArr2;
                } catch (IOException e2) {
                    LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e2);
                    return bArr2;
                }
            } catch (IOException e3) {
                throw new IllegalStateException("Error reading from stream", e3);
            }
        } catch (Throwable th) {
            try {
                tLVInputStream.close();
            } catch (IOException e4) {
                LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e4);
            }
            throw th;
        }
    }

    public static byte[] wrapDO(int i2, byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Data to wrap is null");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                TLVOutputStream tLVOutputStream = new TLVOutputStream(byteArrayOutputStream);
                tLVOutputStream.writeTag(i2);
                tLVOutputStream.writeValue(bArr);
                tLVOutputStream.flush();
                tLVOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (IOException e2) {
                    LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e2);
                    return byteArray;
                }
            } catch (IOException e3) {
                throw new IllegalStateException("Error writing stream", e3);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                LOGGER.log(Level.FINE, "Error closing stream", (Throwable) e4);
            }
            throw th;
        }
    }
}
