package org.eclipse.paho.client.mqttv3.internal.websocket;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes21.dex */
public final class WebSocketFrame {
    public static final int frameLengthOverhead = 6;
    public final boolean closeFlag;
    public final boolean fin;
    public final byte opcode;
    public final byte[] payload;

    public WebSocketFrame(byte b2, byte[] bArr) {
        this.closeFlag = false;
        this.opcode = b2;
        this.fin = true;
        if (bArr != null) {
            this.payload = (byte[]) bArr.clone();
        }
    }

    public WebSocketFrame(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i2 = 0;
        this.closeFlag = false;
        byte b2 = (byte) inputStream.read();
        this.fin = (b2 & 128) != 0;
        byte b3 = (byte) (b2 & 15);
        this.opcode = b3;
        int i3 = 2;
        if (b3 != 2) {
            if (b3 == 8) {
                this.closeFlag = true;
                return;
            } else {
                throw new IOException("Invalid Frame: Opcode: " + ((int) this.opcode));
            }
        }
        byte b4 = (byte) inputStream.read();
        boolean z2 = (b4 & 128) != 0;
        int i4 = (byte) (b4 & 127);
        if (i4 == 127) {
            i3 = 8;
        } else if (i4 != 126) {
            i3 = 0;
        }
        i4 = i3 > 0 ? 0 : i4;
        while (true) {
            i3--;
            if (i3 < 0) {
                break;
            } else {
                i4 |= (((byte) inputStream.read()) & 255) << (i3 * 8);
            }
        }
        if (z2) {
            bArr = new byte[4];
            inputStream.read(bArr, 0, 4);
        } else {
            bArr = null;
        }
        this.payload = new byte[i4];
        int i5 = 0;
        int i6 = i4;
        while (i5 != i4) {
            int i7 = inputStream.read(this.payload, i5, i6);
            i5 += i7;
            i6 -= i7;
        }
        if (!z2) {
            return;
        }
        while (true) {
            byte[] bArr2 = this.payload;
            if (i2 >= bArr2.length) {
                return;
            }
            bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i2 % 4]);
            i2++;
        }
    }

    public static void appendFinAndOpCode(ByteBuffer byteBuffer, byte b2, boolean z2) {
        byteBuffer.put((byte) ((b2 & 15) | (z2 ? (byte) 128 : (byte) 0)));
    }

    private static void appendLength(ByteBuffer byteBuffer, int i2, boolean z2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("Length cannot be negative");
        }
        int i3 = z2 ? WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT : 0;
        if (i2 <= 65535) {
            if (i2 < 126) {
                byteBuffer.put((byte) (i2 | i3));
                return;
            }
            byteBuffer.put((byte) (i3 | 126));
            byteBuffer.put((byte) (i2 >> 8));
            byteBuffer.put((byte) (i2 & 255));
            return;
        }
        byteBuffer.put((byte) (i3 | 127));
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) ((i2 >> 24) & 255));
        byteBuffer.put((byte) ((i2 >> 16) & 255));
        byteBuffer.put((byte) ((i2 >> 8) & 255));
        byteBuffer.put((byte) (i2 & 255));
    }

    public static void appendLengthAndMask(ByteBuffer byteBuffer, int i2, byte[] bArr) {
        if (bArr == null) {
            appendLength(byteBuffer, i2, false);
        } else {
            appendLength(byteBuffer, i2, true);
            byteBuffer.put(bArr);
        }
    }

    public static byte[] generateMaskingKey() {
        SecureRandom secureRandom = new SecureRandom();
        return new byte[]{(byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255), (byte) secureRandom.nextInt(255)};
    }

    public final byte[] encodeFrame() {
        byte[] bArr = this.payload;
        int length = bArr.length;
        int i2 = length + 6;
        if (bArr.length > 65535) {
            i2 = length + 14;
        } else if (bArr.length >= 126) {
            i2 = length + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i2);
        appendFinAndOpCode(byteBufferAllocate, this.opcode, this.fin);
        byte[] bArrGenerateMaskingKey = generateMaskingKey();
        appendLengthAndMask(byteBufferAllocate, bArr.length, bArrGenerateMaskingKey);
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b2 = (byte) (bArr[i3] ^ bArrGenerateMaskingKey[i3 % 4]);
            bArr[i3] = b2;
            byteBufferAllocate.put(b2);
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate.array();
    }
}
