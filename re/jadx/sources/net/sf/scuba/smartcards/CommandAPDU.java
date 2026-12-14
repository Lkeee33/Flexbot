package net.sf.scuba.smartcards;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes20.dex */
public final class CommandAPDU implements Serializable {
    private static final int MAX_APDU_SIZE = 65544;
    private static final long serialVersionUID = 398698301286670877L;
    private byte[] apdu;
    private transient int dataOffset;
    private transient int nc;
    private transient int ne;

    public CommandAPDU(int i2, int i3, int i4, int i5) {
        this(i2, i3, i4, i5, null, 0, 0, 0);
    }

    public CommandAPDU(int i2, int i3, int i4, int i5, int i6) {
        this(i2, i3, i4, i5, null, 0, 0, i6);
    }

    public CommandAPDU(int i2, int i3, int i4, int i5, byte[] bArr) {
        this(i2, i3, i4, i5, bArr, 0, arrayLength(bArr), 0);
    }

    public CommandAPDU(int i2, int i3, int i4, int i5, byte[] bArr, int i6) {
        this(i2, i3, i4, i5, bArr, 0, arrayLength(bArr), i6);
    }

    public CommandAPDU(int i2, int i3, int i4, int i5, byte[] bArr, int i6, int i7) {
        this(i2, i3, i4, i5, bArr, i6, i7, 0);
    }

    public CommandAPDU(int i2, int i3, int i4, int i5, byte[] bArr, int i6, int i7, int i8) {
        byte b2;
        checkArrayBounds(bArr, i6, i7);
        if (i7 > 65535) {
            throw new IllegalArgumentException("dataLength is too large");
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("ne must not be negative");
        }
        if (i8 > 65536) {
            throw new IllegalArgumentException("ne is too large");
        }
        this.ne = i8;
        this.nc = i7;
        byte b3 = 0;
        if (i7 == 0) {
            if (i8 == 0) {
                this.apdu = new byte[4];
                setHeader(i2, i3, i4, i5);
                return;
            }
            if (i8 <= 256) {
                b3 = i8 != 256 ? (byte) i8 : (byte) 0;
                this.apdu = new byte[5];
                setHeader(i2, i3, i4, i5);
                this.apdu[4] = b3;
                return;
            }
            if (i8 == 65536) {
                b2 = 0;
            } else {
                b3 = (byte) (i8 >> 8);
                b2 = (byte) i8;
            }
            this.apdu = new byte[7];
            setHeader(i2, i3, i4, i5);
            byte[] bArr2 = this.apdu;
            bArr2[5] = b3;
            bArr2[6] = b2;
            return;
        }
        if (i8 == 0) {
            if (i7 <= 255) {
                this.apdu = new byte[i7 + 5];
                setHeader(i2, i3, i4, i5);
                byte[] bArr3 = this.apdu;
                bArr3[4] = (byte) i7;
                this.dataOffset = 5;
                System.arraycopy(bArr, i6, bArr3, 5, i7);
                return;
            }
            this.apdu = new byte[i7 + 7];
            setHeader(i2, i3, i4, i5);
            byte[] bArr4 = this.apdu;
            bArr4[4] = 0;
            bArr4[5] = (byte) (i7 >> 8);
            bArr4[6] = (byte) i7;
            this.dataOffset = 7;
            System.arraycopy(bArr, i6, bArr4, 7, i7);
            return;
        }
        if (i7 <= 255 && i8 <= 256) {
            this.apdu = new byte[i7 + 6];
            setHeader(i2, i3, i4, i5);
            byte[] bArr5 = this.apdu;
            bArr5[4] = (byte) i7;
            this.dataOffset = 5;
            System.arraycopy(bArr, i6, bArr5, 5, i7);
            byte[] bArr6 = this.apdu;
            bArr6[bArr6.length - 1] = i8 != 256 ? (byte) i8 : (byte) 0;
            return;
        }
        this.apdu = new byte[i7 + 9];
        setHeader(i2, i3, i4, i5);
        byte[] bArr7 = this.apdu;
        bArr7[4] = 0;
        bArr7[5] = (byte) (i7 >> 8);
        bArr7[6] = (byte) i7;
        this.dataOffset = 7;
        System.arraycopy(bArr, i6, bArr7, 7, i7);
        if (i8 != 65536) {
            byte[] bArr8 = this.apdu;
            int length = bArr8.length;
            bArr8[length - 2] = (byte) (i8 >> 8);
            bArr8[length - 1] = (byte) i8;
        }
    }

    public CommandAPDU(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        this.apdu = bArr;
        byteBuffer.get(bArr);
        parse();
    }

    public CommandAPDU(byte[] bArr) {
        this.apdu = (byte[]) bArr.clone();
        parse();
    }

    public CommandAPDU(byte[] bArr, int i2, int i3) {
        checkArrayBounds(bArr, i2, i3);
        byte[] bArr2 = new byte[i3];
        this.apdu = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        parse();
    }

    private static int arrayLength(byte[] bArr) {
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    private void checkArrayBounds(byte[] bArr, int i2, int i3) {
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Offset and length must not be negative");
        }
        if (bArr != null) {
            if (i2 > bArr.length - i3) {
                throw new IllegalArgumentException("Offset plus length exceed array size");
            }
        } else if (i2 != 0 && i3 != 0) {
            throw new IllegalArgumentException("offset and length must be 0 if array is null");
        }
    }

    private void parse() {
        byte[] bArr = this.apdu;
        if (bArr.length < 4) {
            throw new IllegalArgumentException("apdu must be at least 4 bytes long");
        }
        if (bArr.length == 4) {
            return;
        }
        int i2 = bArr[4] & 255;
        if (bArr.length == 5) {
            if (i2 == 0) {
                i2 = 256;
            }
            this.ne = i2;
            return;
        }
        if (i2 != 0) {
            if (bArr.length == i2 + 5) {
                this.nc = i2;
                this.dataOffset = 5;
                return;
            } else {
                if (bArr.length != i2 + 6) {
                    throw new IllegalArgumentException(FragmentTransaction$$ExternalSyntheticOutline0.m(", b1=", this.apdu.length, i2, new StringBuilder("Invalid APDU: length=")));
                }
                this.nc = i2;
                this.dataOffset = 5;
                int i3 = bArr[bArr.length - 1] & 255;
                this.ne = i3 != 0 ? i3 : 256;
                return;
            }
        }
        if (bArr.length < 7) {
            throw new IllegalArgumentException(FragmentTransaction$$ExternalSyntheticOutline0.m(", b1=", this.apdu.length, i2, new StringBuilder("Invalid APDU: length=")));
        }
        int i4 = ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        if (bArr.length == 7) {
            if (i4 == 0) {
                i4 = 65536;
            }
            this.ne = i4;
            return;
        }
        if (i4 == 0) {
            StringBuilder sb = new StringBuilder("Invalid APDU: length=");
            MetricSchema$$ExternalSyntheticOutline1.m(this.apdu.length, i2, ", b1=", ", b2||b3=", sb);
            sb.append(i4);
            throw new IllegalArgumentException(sb.toString());
        }
        if (bArr.length == i4 + 7) {
            this.nc = i4;
            this.dataOffset = 7;
        } else {
            if (bArr.length != i4 + 9) {
                StringBuilder sb2 = new StringBuilder("Invalid APDU: length=");
                MetricSchema$$ExternalSyntheticOutline1.m(this.apdu.length, i2, ", b1=", ", b2||b3=", sb2);
                sb2.append(i4);
                throw new IllegalArgumentException(sb2.toString());
            }
            this.nc = i4;
            this.dataOffset = 7;
            int length = bArr.length;
            int i5 = (bArr[length - 1] & 255) | ((bArr[length - 2] & 255) << 8);
            this.ne = i5 != 0 ? i5 : 65536;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.apdu = (byte[]) objectInputStream.readUnshared();
        parse();
    }

    private void setHeader(int i2, int i3, int i4, int i5) {
        byte[] bArr = this.apdu;
        bArr[0] = (byte) i2;
        bArr[1] = (byte) i3;
        bArr[2] = (byte) i4;
        bArr[3] = (byte) i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommandAPDU) {
            return Arrays.equals(this.apdu, ((CommandAPDU) obj).apdu);
        }
        return false;
    }

    public byte[] getBytes() {
        return (byte[]) this.apdu.clone();
    }

    public int getCLA() {
        return this.apdu[0] & 255;
    }

    public byte[] getData() {
        int i2 = this.nc;
        byte[] bArr = new byte[i2];
        System.arraycopy(this.apdu, this.dataOffset, bArr, 0, i2);
        return bArr;
    }

    public int getINS() {
        return this.apdu[1] & 255;
    }

    public int getNc() {
        return this.nc;
    }

    public int getNe() {
        return this.ne;
    }

    public int getP1() {
        return this.apdu[2] & 255;
    }

    public int getP2() {
        return this.apdu[3] & 255;
    }

    public int hashCode() {
        return Arrays.hashCode(this.apdu);
    }

    public String toString() {
        return "CommmandAPDU: " + this.apdu.length + " bytes, nc=" + this.nc + ", ne=" + this.ne;
    }
}
