package com.amazon.ion.impl;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.IonException;
import com.google.common.base.Ascii;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import net.minidev.json.parser.JSONParser;

/* JADX INFO: loaded from: classes24.dex */
class IonUTF8 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int HIGH_SURROGATE = 55296;
    private static final int LOW_SURROGATE = 56320;
    private static final int MAXIMUM_UTF16_1_CHAR_CODE_POINT = 65535;
    private static final int SURROGATE_MASK = -1024;
    private static final int SURROGATE_OFFSET = 65536;
    private static final int UNICODE_CONTINUATION_BYTE_HEADER = 128;
    private static final int UNICODE_CONTINUATION_BYTE_MASK = 63;
    private static final int UNICODE_FOUR_BYTE_HEADER = 240;
    private static final int UNICODE_FOUR_BYTE_MASK = 7;
    private static final int UNICODE_MAX_FOUR_BYTE_SCALAR = 1114111;
    private static final int UNICODE_MAX_ONE_BYTE_SCALAR = 127;
    private static final int UNICODE_MAX_THREE_BYTE_SCALAR = 65535;
    private static final int UNICODE_MAX_TWO_BYTE_SCALAR = 2047;
    private static final int UNICODE_THREE_BYTES_OR_FEWER_MASK = -65536;
    private static final int UNICODE_THREE_BYTE_HEADER = 224;
    private static final int UNICODE_THREE_BYTE_MASK = 15;
    private static final int UNICODE_TWO_BYTE_HEADER = 192;
    private static final int UNICODE_TWO_BYTE_MASK = 31;

    public static class InvalidUnicodeCodePoint extends IonException {
        private static final long serialVersionUID = -3200811216940328945L;

        public InvalidUnicodeCodePoint() {
            super("invalid UTF8");
        }

        public InvalidUnicodeCodePoint(Exception exc) {
            super(exc);
        }

        public InvalidUnicodeCodePoint(String str) {
            super(str);
        }

        public InvalidUnicodeCodePoint(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static final class UTF8ToChar extends OutputStream implements Closeable {
        private final Appendable _char_stream;
        private int _pending_c1;
        private int _pending_c2;
        private int _pending_c3;
        private int _expected_count = 0;
        private int _pending_count = 0;

        public UTF8ToChar(Appendable appendable) {
            this._char_stream = appendable;
        }

        private void throwBadContinuationByte() throws IOException {
            throw new IOException("continuation byte expected");
        }

        private final void write_helper_continue(int i2) throws IOException {
            int i3 = this._pending_count + 1;
            this._pending_count = i3;
            if (this._expected_count == i3) {
                write_helper_write_char(i2);
            } else if (i3 == 2) {
                this._pending_c2 = i2;
            } else {
                if (i3 != 3) {
                    throw new IOException("invalid state for pending vs expected UTF8 bytes");
                }
                this._pending_c3 = i2;
            }
        }

        private final void write_helper_start_sequence(int i2) throws IOException {
            this._expected_count = IonUTF8.getUTF8LengthFromFirstByte(i2);
            this._pending_count = 1;
            this._pending_c1 = i2;
        }

        private final void write_helper_write_char(int i2) throws IOException {
            int i3 = this._pending_count;
            if (i3 == 2) {
                if (!IonUTF8.isContinueByteUTF8(i2)) {
                    throwBadContinuationByte();
                }
                this._char_stream.append(IonUTF8.twoByteScalar(this._pending_c1, i2));
                return;
            }
            if (i3 == 3) {
                if (!IonUTF8.isContinueByteUTF8(i2)) {
                    throwBadContinuationByte();
                }
                if (!IonUTF8.isContinueByteUTF8(this._pending_c2)) {
                    throwBadContinuationByte();
                }
                int iThreeByteScalar = IonUTF8.threeByteScalar(this._pending_c1, this._pending_c2, i2);
                if (!IonUTF8.needsSurrogateEncoding(iThreeByteScalar)) {
                    this._char_stream.append((char) iThreeByteScalar);
                    return;
                } else {
                    this._char_stream.append(IonUTF8.lowSurrogate(iThreeByteScalar));
                    this._char_stream.append(IonUTF8.highSurrogate(iThreeByteScalar));
                    return;
                }
            }
            if (i3 != 4) {
                throw new IOException("invalid state for UTF8 sequence length " + this._pending_count);
            }
            if (!IonUTF8.isContinueByteUTF8(i2)) {
                throwBadContinuationByte();
            }
            if (!IonUTF8.isContinueByteUTF8(this._pending_c2)) {
                throwBadContinuationByte();
            }
            if (!IonUTF8.isContinueByteUTF8(this._pending_c3)) {
                throwBadContinuationByte();
            }
            int iFourByteScalar = IonUTF8.fourByteScalar(this._pending_c1, this._pending_c2, this._pending_c3, i2);
            if (!IonUTF8.needsSurrogateEncoding(iFourByteScalar)) {
                this._char_stream.append((char) iFourByteScalar);
            } else {
                this._char_stream.append(IonUTF8.lowSurrogate(iFourByteScalar));
                this._char_stream.append(IonUTF8.highSurrogate(iFourByteScalar));
            }
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this._pending_count > 0) {
                throw new IOException("unfinished utf8 sequence still open");
            }
        }

        public final Appendable getAppendable() {
            return this._char_stream;
        }

        @Override // java.io.OutputStream
        public final void write(int i2) throws IOException {
            int i3 = i2 & 255;
            if (this._expected_count > 0) {
                write_helper_continue(i3);
            } else if (i3 <= 127) {
                this._char_stream.append((char) i3);
            } else {
                if (!IonUTF8.isStartByte(i3)) {
                    throw new IOException("invalid UTF8 sequence: byte > 127 is not a UTF8 leading byte");
                }
                write_helper_start_sequence(i3);
            }
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) throws IOException {
            write(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i2, int i3) throws IOException {
            for (int i4 = i2; i4 < i2 + i3; i4++) {
                int i5 = bArr[i4] & 255;
                if (this._pending_count != 0 || i5 >= 128) {
                    write(i5);
                } else {
                    this._char_stream.append((char) i5);
                }
            }
        }
    }

    public static final int convertToUTF8Bytes(int i2, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i4 + i3;
        int uTF8ByteCount = getUTF8ByteCount(i2);
        if (uTF8ByteCount != 1) {
            if (uTF8ByteCount == 2) {
                int i8 = i3 + 1;
                if (i8 >= i7) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                bArr[i3] = getByte1Of2(i2);
                i6 = i3 + 2;
                bArr[i8] = getByte2Of2(i2);
            } else if (uTF8ByteCount != 3) {
                if (uTF8ByteCount != 4) {
                    i5 = i3;
                } else {
                    if (i3 + 3 >= i7) {
                        throw new ArrayIndexOutOfBoundsException();
                    }
                    bArr[i3] = getByte1Of4(i2);
                    bArr[i3 + 1] = getByte2Of4(i2);
                    bArr[i3 + 2] = getByte3Of4(i2);
                    i5 = i3 + 4;
                    bArr[i3 + 3] = getByte4Of4(i2);
                }
            } else {
                if (i3 + 2 >= i7) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                bArr[i3] = getByte1Of3(i2);
                bArr[i3 + 1] = getByte2Of3(i2);
                i6 = i3 + 3;
                bArr[i3 + 2] = getByte3Of3(i2);
            }
            i5 = i6;
        } else {
            if (i3 >= i7) {
                throw new ArrayIndexOutOfBoundsException();
            }
            i5 = i3 + 1;
            bArr[i3] = (byte) (i2 & 255);
        }
        return i5 - i3;
    }

    public static final int fourByteScalar(int i2, int i3, int i4, int i5) {
        return ((i2 & 7) << 18) | ((i3 & 63) << 12) | ((i4 & 63) << 6) | (i5 & 63);
    }

    public static final int getAs4BytesReversed(int i2) {
        int byte1Of2;
        int byte2Of2;
        int uTF8ByteCount = getUTF8ByteCount(i2);
        if (uTF8ByteCount == 1) {
            return i2;
        }
        if (uTF8ByteCount == 2) {
            byte1Of2 = getByte1Of2(i2);
            byte2Of2 = getByte2Of2(i2) << 8;
        } else if (uTF8ByteCount == 3) {
            byte1Of2 = getByte1Of3(i2) | (getByte2Of3(i2) << 8);
            byte2Of2 = getByte3Of3(i2) << 16;
        } else {
            if (uTF8ByteCount != 4) {
                throw new InvalidUnicodeCodePoint();
            }
            byte1Of2 = getByte1Of4(i2) | (getByte2Of4(i2) << 8) | (getByte3Of4(i2) << 16);
            byte2Of2 = getByte4Of4(i2) << Ascii.CAN;
        }
        return byte2Of2 | byte1Of2;
    }

    public static final byte getByte1Of2(int i2) {
        return (byte) (((i2 >> 6) & 31) | 192);
    }

    public static final byte getByte1Of3(int i2) {
        return (byte) (((i2 >> 12) & 15) | 224);
    }

    public static final byte getByte1Of4(int i2) {
        return (byte) (((i2 >> 18) & 7) | 240);
    }

    public static final byte getByte2Of2(int i2) {
        return (byte) ((i2 & 63) | 128);
    }

    public static final byte getByte2Of3(int i2) {
        return (byte) (((i2 >> 6) & 63) | 128);
    }

    public static final byte getByte2Of4(int i2) {
        return (byte) (((i2 >> 12) & 63) | 128);
    }

    public static final byte getByte3Of3(int i2) {
        return (byte) ((i2 & 63) | 128);
    }

    public static final byte getByte3Of4(int i2) {
        return (byte) (((i2 >> 6) & 63) | 128);
    }

    public static final byte getByte4Of4(int i2) {
        return (byte) ((i2 & 63) | 128);
    }

    public static final int getScalarFrom4BytesReversed(int i2) {
        int i3;
        int i4;
        int i5 = i2 & 255;
        int uTF8LengthFromFirstByte = getUTF8LengthFromFirstByte(i5);
        if (uTF8LengthFromFirstByte == 1) {
            return i5;
        }
        if (uTF8LengthFromFirstByte == 2) {
            i3 = (i2 & 31) << 6;
            i4 = i2 >> 8;
        } else if (uTF8LengthFromFirstByte == 3) {
            i3 = ((i2 & 15) << 12) | ((i2 >> 2) & JSONParser.MODE_JSON_SIMPLE);
            i4 = i2 >> 16;
        } else {
            if (uTF8LengthFromFirstByte != 4) {
                throw new InvalidUnicodeCodePoint();
            }
            i3 = ((i2 & 7) << 18) | ((i2 << 4) & 258048) | ((i2 >> 2) & JSONParser.MODE_JSON_SIMPLE);
            i4 = i2 >> 24;
        }
        return (i4 & 63) | i3;
    }

    public static final int getScalarFromBytes(byte[] bArr, int i2, int i3) {
        int i4 = i3 + i2;
        if (i2 >= i4) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i5 = i2 + 1;
        byte b2 = bArr[i2];
        int i6 = b2 & 255;
        int uTF8LengthFromFirstByte = getUTF8LengthFromFirstByte(i6);
        if (i5 + uTF8LengthFromFirstByte > i4) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (uTF8LengthFromFirstByte == 1) {
            return i6;
        }
        if (uTF8LengthFromFirstByte == 2) {
            return (bArr[i5] & 63) | (b2 & Ascii.US);
        }
        if (uTF8LengthFromFirstByte == 3) {
            int i7 = bArr[i5] & 63;
            return (bArr[i2 + 2] & 63) | i7 | (b2 & 15);
        }
        if (uTF8LengthFromFirstByte != 4) {
            throw new InvalidUnicodeCodePoint(j$a$$ExternalSyntheticOutline1.m(uTF8LengthFromFirstByte, "code point is invalid: "));
        }
        return (bArr[i2 + 3] & 63) | (b2 & 7) | (bArr[i5] & 63) | (bArr[i2 + 2] & 63);
    }

    public static final int getScalarReadLengthFromBytes(byte[] bArr, int i2, int i3) {
        int i4 = i3 + i2;
        if (i2 >= i4) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int uTF8LengthFromFirstByte = getUTF8LengthFromFirstByte(bArr[i2] & 255);
        if (i2 + 1 + uTF8LengthFromFirstByte <= i4) {
            return uTF8LengthFromFirstByte;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public static final int getUTF8ByteCount(int i2) {
        if (((-65536) & i2) == 0) {
            if (i2 <= 127) {
                return 1;
            }
            return i2 <= UNICODE_MAX_TWO_BYTE_SCALAR ? 2 : 3;
        }
        if (i2 < 0 || i2 > UNICODE_MAX_FOUR_BYTE_SCALAR) {
            throw new InvalidUnicodeCodePoint();
        }
        return 4;
    }

    public static final int getUTF8LengthFromFirstByte(int i2) {
        int i3 = i2 & 255;
        if (isOneByteUTF8(i3)) {
            return 1;
        }
        if (isTwoByteUTF8(i3)) {
            return 2;
        }
        if (isThreeByteUTF8(i3)) {
            return 3;
        }
        return isFourByteUTF8(i3) ? 4 : -1;
    }

    public static final int getUnicodeScalarFromSurrogates(int i2, int i3) {
        return (i3 & 1023) + ((i2 & 1023) << 10) + 65536;
    }

    public static final char highSurrogate(int i2) {
        return (char) ((((i2 - 65536) >> 10) | 55296) & 65535);
    }

    public static final boolean isContinueByteUTF8(int i2) {
        return (i2 & (-64)) == 128;
    }

    public static final boolean isFourByteScalar(int i2) {
        return i2 <= UNICODE_MAX_FOUR_BYTE_SCALAR;
    }

    public static final boolean isFourByteUTF8(int i2) {
        return (i2 & (-8)) == 240;
    }

    public static final boolean isHighSurrogate(int i2) {
        return (i2 & (-1024)) == 55296;
    }

    public static final boolean isLowSurrogate(int i2) {
        return (i2 & (-1024)) == 56320;
    }

    public static final boolean isOneByteScalar(int i2) {
        return i2 <= 127;
    }

    public static final boolean isOneByteUTF8(int i2) {
        return (i2 & 128) == 0;
    }

    public static final boolean isStartByte(int i2) {
        return isOneByteUTF8(i2) || !isContinueByteUTF8(i2);
    }

    public static final boolean isSurrogate(int i2) {
        return i2 >= 55296 && i2 <= 57343;
    }

    public static final boolean isThreeByteScalar(int i2) {
        return i2 <= 65535;
    }

    public static final boolean isThreeByteUTF8(int i2) {
        return (i2 & (-16)) == 224;
    }

    public static final boolean isTwoByteScalar(int i2) {
        return i2 <= UNICODE_MAX_TWO_BYTE_SCALAR;
    }

    public static final boolean isTwoByteUTF8(int i2) {
        return (i2 & (-32)) == 192;
    }

    public static final char lowSurrogate(int i2) {
        return (char) ((((i2 - 65536) & 1023) | 56320) & 65535);
    }

    public static final boolean needsSurrogateEncoding(int i2) {
        if (i2 <= UNICODE_MAX_FOUR_BYTE_SCALAR) {
            return i2 > 65535;
        }
        throw new IonException("Invalid encoding: encountered non-Unicode character.");
    }

    public static final int packBytesAfter1(int i2, int i3) {
        int byte2Of3;
        int byte3Of3;
        if (i3 == 2) {
            return getByte2Of2(i2);
        }
        if (i3 == 3) {
            byte2Of3 = getByte2Of3(i2);
            byte3Of3 = getByte3Of3(i2) << 8;
        } else {
            if (i3 != 4) {
                throw new IllegalArgumentException("pack requires len > 1");
            }
            byte2Of3 = getByte2Of4(i2) | (getByte3Of4(i2) << 8);
            byte3Of3 = getByte4Of4(i2) << 16;
        }
        return byte3Of3 | byte2Of3;
    }

    public static final int threeByteScalar(int i2, int i3, int i4) {
        return ((i2 & 15) << 12) | ((i3 & 63) << 6) | (i4 & 63);
    }

    public static final char twoByteScalar(int i2, int i3) {
        return (char) (((i2 & 31) << 6) | (i3 & 63));
    }
}
