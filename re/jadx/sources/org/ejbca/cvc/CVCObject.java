package org.ejbca.cvc;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes21.dex */
public abstract class CVCObject implements Serializable {
    public static final int CVC_VERSION = 0;
    private static final int INT_LENGTH = 4;
    private static final int LONG_LENGTH = 8;
    public static final String NEWLINE = System.getProperty("line.separator");
    private static final long serialVersionUID = 1;
    public AbstractSequence parent;
    public final CVCTagEnum tag;

    public CVCObject(CVCTagEnum cVCTagEnum) {
        this.tag = cVCTagEnum;
    }

    public static int decodeLength(DataInputStream dataInputStream) throws IOException {
        int i2 = dataInputStream.read();
        if (i2 > 127) {
            return (i2 & 15) == 1 ? dataInputStream.readUnsignedByte() : dataInputStream.readShort();
        }
        return i2;
    }

    public static byte[] encodeLength(int i2) {
        int i3;
        if (i2 > 127) {
            i3 = i2 > 255 ? 2 : 1;
        } else {
            i3 = 0;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3 + 1);
        if (i3 == 0) {
            byteBufferAllocate.put(0, (byte) i2);
        } else {
            byteBufferAllocate.put(0, (byte) (i3 + 128));
            if (i3 == 1) {
                byteBufferAllocate.put(1, (byte) i2);
            } else {
                byteBufferAllocate.putShort(1, (short) i2);
            }
        }
        return byteBufferAllocate.array();
    }

    public static byte[] toByteArray(Integer num) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt(num.intValue());
        return trimByteArray(byteBufferAllocate.array());
    }

    public static byte[] toByteArray(Long l2) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(l2.longValue());
        return trimByteArray(byteBufferAllocate.array());
    }

    public static byte[] trimByteArray(byte[] bArr) {
        int i2 = 0;
        boolean z2 = false;
        while (i2 < bArr.length) {
            z2 = bArr[i2] != 0;
            if (z2) {
                break;
            }
            i2++;
        }
        if (!z2) {
            return new byte[]{0};
        }
        byte[] bArr2 = new byte[bArr.length - i2];
        System.arraycopy(bArr, i2, bArr2, 0, bArr.length - i2);
        return bArr2;
    }

    public abstract int encode(DataOutputStream dataOutputStream) throws IOException;

    public String getAsText(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        CVCTagEnum cVCTagEnum = this.tag;
        stringBuffer.append(Integer.toHexString(cVCTagEnum.getValue()));
        stringBuffer.append(' ');
        stringBuffer.append(cVCTagEnum.name());
        stringBuffer.append("  ");
        return stringBuffer.toString();
    }
}
