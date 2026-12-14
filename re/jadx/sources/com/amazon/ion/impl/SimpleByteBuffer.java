package com.amazon.ion.impl;

import com.amazon.ion.Decimal;
import com.amazon.ion.IonException;
import com.amazon.ion.Timestamp;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;

/* JADX INFO: loaded from: classes24.dex */
final class SimpleByteBuffer implements ByteBuffer {
    byte[] _bytes;
    int _eob;
    boolean _is_read_only;
    int _start;

    public static final class SimpleByteReader implements ByteReader {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        SimpleByteBuffer _buffer;
        int _position;

        public SimpleByteReader(SimpleByteBuffer simpleByteBuffer) {
            this._buffer = simpleByteBuffer;
            this._position = simpleByteBuffer._start;
        }

        private final int readUnicodeScalar_helper(int i2) throws IOException {
            if ((i2 & 224) == 192) {
                int i3 = i2 & (-225);
                int i4 = read();
                if ((i4 & 192) != 128) {
                    throwUTF8Exception();
                }
                return (i3 << 6) | (i4 & (-129));
            }
            if ((i2 & 240) == 224) {
                int i5 = i2 & (-241);
                int i6 = read();
                if ((i6 & 192) != 128) {
                    throwUTF8Exception();
                }
                int i7 = (i5 << 6) | (i6 & (-129));
                int i8 = read();
                if ((i8 & 192) != 128) {
                    throwUTF8Exception();
                }
                int i9 = (i7 << 6) | (i8 & (-129));
                if (i9 <= 55295 || i9 >= 57344) {
                    return i9;
                }
                throw new IonException("illegal surrogate value encountered in input utf-8 stream");
            }
            if ((i2 & 248) != 240) {
                throwUTF8Exception();
                return -1;
            }
            int i10 = i2 & (-249);
            int i11 = read();
            if ((i11 & 192) != 128) {
                throwUTF8Exception();
            }
            int i12 = (i10 << 6) | (i11 & (-129));
            int i13 = read();
            if ((i13 & 192) != 128) {
                throwUTF8Exception();
            }
            int i14 = (i12 << 6) | (i13 & (-129));
            int i15 = read();
            if ((i15 & 192) != 128) {
                throwUTF8Exception();
            }
            int i16 = (i14 << 6) | (i15 & (-129));
            if (i16 <= 1114111) {
                return i16;
            }
            throw new IonException("illegal utf value encountered in input utf-8 stream");
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int position() {
            return this._position - this._buffer._start;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public void position(int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("position must be non-negative");
            }
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            int i3 = i2 + simpleByteBuffer._start;
            if (i3 > simpleByteBuffer._eob) {
                throw new IllegalArgumentException("position is past end of buffer");
            }
            this._position = i3;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int read() {
            int i2 = this._position;
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            if (i2 >= simpleByteBuffer._eob) {
                return -1;
            }
            byte[] bArr = simpleByteBuffer._bytes;
            this._position = i2 + 1;
            return bArr[i2] & 255;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int read(byte[] bArr, int i2, int i3) {
            if (bArr == null || i2 < 0 || i3 < 0 || i2 + i3 > bArr.length) {
                throw new IllegalArgumentException();
            }
            int i4 = this._position;
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            int i5 = simpleByteBuffer._eob;
            if (i4 >= i5) {
                return 0;
            }
            if (i3 + i4 > i5) {
                i3 = i5 - i4;
            }
            System.arraycopy(simpleByteBuffer._bytes, i4, bArr, i2, i3);
            this._position += i3;
            return i3;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public Decimal readDecimal(int i2) throws IOException {
            BigInteger bigInteger;
            MathContext mathContext = MathContext.UNLIMITED;
            int i3 = 0;
            if (i2 == 0) {
                return Decimal.valueOf(0, mathContext);
            }
            int iPosition = position();
            int varInt = readVarInt();
            int iPosition2 = i2 - (position() - iPosition);
            if (iPosition2 > 0) {
                byte[] bArr = new byte[iPosition2];
                read(bArr, 0, iPosition2);
                byte b2 = bArr[0];
                if (b2 < 0) {
                    bArr[0] = (byte) (b2 & 127);
                    i3 = -1;
                } else {
                    i3 = 1;
                }
                bigInteger = new BigInteger(i3, bArr);
            } else {
                bigInteger = BigInteger.ZERO;
            }
            int i4 = -varInt;
            return (bigInteger.signum() == 0 && i3 == -1) ? Decimal.negativeZero(i4, mathContext) : Decimal.valueOf(bigInteger, i4, mathContext);
        }

        @Override // com.amazon.ion.impl.ByteReader
        public double readFloat(int i2) throws IOException {
            if (i2 == 0) {
                return 0.0d;
            }
            if (i2 == 8) {
                return Double.longBitsToDouble(readULong(i2));
            }
            throw new IOException("Length of float read must be 0 or 8");
        }

        @Override // com.amazon.ion.impl.ByteReader
        public String readString(int i2) throws IOException {
            char[] cArr = new char[i2];
            int iPosition = position() + i2;
            int i3 = 0;
            while (position() < iPosition) {
                int unicodeScalar = readUnicodeScalar();
                if (unicodeScalar < 0) {
                    throwUnexpectedEOFException();
                }
                if (unicodeScalar < 65536) {
                    cArr[i3] = (char) unicodeScalar;
                    i3++;
                } else {
                    int i4 = i3 + 1;
                    cArr[i3] = (char) _Private_IonConstants.makeHighSurrogate(unicodeScalar);
                    i3 += 2;
                    cArr[i4] = (char) _Private_IonConstants.makeLowSurrogate(unicodeScalar);
                }
            }
            if (position() < iPosition) {
                throwUnexpectedEOFException();
            }
            return new String(cArr, 0, i3);
        }

        @Override // com.amazon.ion.impl.ByteReader
        public Timestamp readTimestamp(int i2) throws IOException {
            Decimal decimal;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            Timestamp.Precision precision;
            Decimal decimal2 = null;
            if (i2 < 1) {
                return null;
            }
            int iPosition = position() + i2;
            Integer varInteger = readVarInteger();
            int varUInt = 0;
            if (position() < iPosition) {
                int varUInt2 = readVarUInt();
                Timestamp.Precision precision2 = Timestamp.Precision.YEAR;
                if (position() < iPosition) {
                    int varUInt3 = readVarUInt();
                    Timestamp.Precision precision3 = Timestamp.Precision.MONTH;
                    if (position() < iPosition) {
                        int varUInt4 = readVarUInt();
                        Timestamp.Precision precision4 = Timestamp.Precision.DAY;
                        if (position() < iPosition) {
                            int varUInt5 = readVarUInt();
                            int varUInt6 = readVarUInt();
                            Timestamp.Precision precision5 = Timestamp.Precision.MINUTE;
                            if (position() < iPosition) {
                                varUInt = readVarUInt();
                                precision5 = Timestamp.Precision.SECOND;
                                int iPosition2 = iPosition - position();
                                if (iPosition2 > 0) {
                                    decimal2 = readDecimal(iPosition2);
                                }
                            }
                            decimal = decimal2;
                            i8 = varUInt;
                            precision = precision5;
                            i7 = varUInt6;
                            i6 = varUInt5;
                        } else {
                            decimal = null;
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            precision = precision4;
                        }
                        i5 = varUInt4;
                    } else {
                        decimal = null;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        precision = precision3;
                    }
                    i4 = varUInt3;
                } else {
                    decimal = null;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    precision = precision2;
                }
                i3 = varUInt2;
            } else {
                decimal = null;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i8 = 0;
                precision = null;
            }
            return Timestamp.createFromUtcFields(precision, i3, i4, i5, i6, i7, i8, decimal, varInteger);
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int readTypeDesc() {
            return read();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        /* JADX WARN: Code duplicated, block: B:16:0x002c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0038  */
        /* JADX WARN: Code duplicated, block: B:24:0x0044  */
        /* JADX WARN: Code duplicated, block: B:28:0x0050  */
        /* JADX WARN: Code duplicated, block: B:32:0x005c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0068  */
        @Override // com.amazon.ion.impl.ByteReader
        public long readULong(int i2) throws IOException {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            long j2 = 0;
            switch (i2) {
                case 0:
                    return 0L;
                case 1:
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 2:
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 3:
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 4:
                    i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 5:
                    i7 = read();
                    if (i7 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i7);
                    i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 6:
                    i8 = read();
                    if (i8 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i8);
                    i7 = read();
                    if (i7 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i7);
                    i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 7:
                    i9 = read();
                    if (i9 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i9);
                    i8 = read();
                    if (i8 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i8);
                    i7 = read();
                    if (i7 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i7);
                    i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                case 8:
                    int i10 = read();
                    if (i10 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = i10;
                    i9 = read();
                    if (i9 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i9);
                    i8 = read();
                    if (i8 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i8);
                    i7 = read();
                    if (i7 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i7);
                    i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                    i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    return ((long) i3) | (j2 << 8);
                default:
                    throw new IonException("value too large for Java long");
            }
        }

        public final int readUnicodeScalar() throws IOException {
            int i2 = read();
            return i2 >= 128 ? readUnicodeScalar_helper(i2) : i2;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int readVarInt() throws IOException {
            int i2;
            boolean z2 = false;
            while (true) {
                int i3 = read();
                if (i3 < 0) {
                    throwUnexpectedEOFException();
                }
                if ((i3 & 64) != 0) {
                    z2 = true;
                }
                i2 = i3 & 63;
                if ((i3 & 128) != 0) {
                    break;
                }
                int i4 = read();
                if (i4 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i4 & 127);
                if ((i4 & 128) != 0) {
                    break;
                }
                int i5 = read();
                if (i5 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i5 & 127);
                if ((i5 & 128) != 0) {
                    break;
                }
                int i6 = read();
                if (i6 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i6 & 127);
                if ((i6 & 128) != 0) {
                    break;
                }
                int i7 = read();
                if (i7 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i7 & 127);
                if ((i7 & 128) != 0) {
                    break;
                }
                throwIntOverflowExeption();
            }
            return z2 ? -i2 : i2;
        }

        public Integer readVarInteger() throws IOException {
            int i2;
            boolean z2 = false;
            while (true) {
                int i3 = read();
                if (i3 < 0) {
                    throwUnexpectedEOFException();
                }
                if ((i3 & 64) != 0) {
                    z2 = true;
                }
                i2 = i3 & 63;
                if ((i3 & 128) != 0) {
                    break;
                }
                int i4 = read();
                if (i4 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i4 & 127);
                if ((i4 & 128) != 0) {
                    break;
                }
                int i5 = read();
                if (i5 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i5 & 127);
                if ((i5 & 128) != 0) {
                    break;
                }
                int i6 = read();
                if (i6 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i6 & 127);
                if ((i6 & 128) != 0) {
                    break;
                }
                int i7 = read();
                if (i7 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i2 << 7) | (i7 & 127);
                if ((i7 & 128) != 0) {
                    break;
                }
                throwIntOverflowExeption();
            }
            if (!z2) {
                return Integer.valueOf(i2);
            }
            if (i2 != 0) {
                return Integer.valueOf(-i2);
            }
            return null;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public long readVarLong() throws IOException {
            int i2;
            int i3 = read();
            if (i3 < 0) {
                throwUnexpectedEOFException();
            }
            boolean z2 = (i3 & 64) != 0;
            long j2 = i3 & 63;
            if ((i3 & 128) == 0) {
                int i4 = read();
                if (i4 < 0) {
                    throwUnexpectedEOFException();
                }
                j2 = (j2 << 7) | ((long) (i4 & 127));
                if ((i4 & 128) == 0) {
                    do {
                        i2 = read();
                        if (i2 < 0) {
                            throwUnexpectedEOFException();
                        }
                        if (((-144115188075855872L) & j2) != 0) {
                            throwIntOverflowExeption();
                        }
                        j2 = (j2 << 7) | ((long) (i2 & 127));
                    } while ((i2 & 128) == 0);
                }
            }
            return z2 ? -j2 : j2;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public int readVarUInt() throws IOException {
            int i2 = 0;
            while (true) {
                int i3 = read();
                if (i3 < 0) {
                    throwUnexpectedEOFException();
                }
                int i4 = (i2 << 7) | (i3 & 127);
                if ((i3 & 128) != 0) {
                    return i4;
                }
                int i5 = read();
                if (i5 < 0) {
                    throwUnexpectedEOFException();
                }
                int i6 = (i4 << 7) | (i5 & 127);
                if ((i5 & 128) != 0) {
                    return i6;
                }
                int i7 = read();
                if (i7 < 0) {
                    throwUnexpectedEOFException();
                }
                int i8 = (i6 << 7) | (i7 & 127);
                if ((i7 & 128) != 0) {
                    return i8;
                }
                int i9 = read();
                if (i9 < 0) {
                    throwUnexpectedEOFException();
                }
                int i10 = (i8 << 7) | (i9 & 127);
                if ((i9 & 128) != 0) {
                    return i10;
                }
                int i11 = read();
                if (i11 < 0) {
                    throwUnexpectedEOFException();
                }
                i2 = (i10 << 7) | (i11 & 127);
                if ((i11 & 128) != 0) {
                    return i2;
                }
                throwIntOverflowExeption();
            }
        }

        @Override // com.amazon.ion.impl.ByteReader
        public long readVarULong() throws IOException {
            int i2;
            long j2 = 0;
            do {
                i2 = read();
                if (i2 < 0) {
                    throwUnexpectedEOFException();
                }
                if (((-144115188075855872L) & j2) != 0) {
                    throwIntOverflowExeption();
                }
                j2 = (j2 << 7) | ((long) (i2 & 127));
            } while ((i2 & 128) == 0);
            return j2;
        }

        @Override // com.amazon.ion.impl.ByteReader
        public void skip(int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("length to skip must be non-negative");
            }
            int i3 = this._position + i2;
            if (i3 > this._buffer._eob) {
                throw new IllegalArgumentException("skip would skip past end of buffer");
            }
            this._position = i3;
        }

        public void throwIntOverflowExeption() throws IOException {
            throw new IOException("int in stream is too long for a Java int 32 use readLong()");
        }

        public void throwUTF8Exception() throws IOException {
            throw new IOException("Invalid UTF-8 character encounter in a string at pos " + position());
        }

        public void throwUnexpectedEOFException() throws IOException {
            throw new IOException("unexpected EOF in value at offset " + position());
        }
    }

    public static final class SimpleByteWriter extends OutputStream implements ByteWriter {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final Double DOUBLE_POS_ZERO = Double.valueOf(0.0d);
        private static final int _ib_FLOAT64_LEN = 8;
        SimpleByteBuffer _buffer;
        int _position;

        public SimpleByteWriter(SimpleByteBuffer simpleByteBuffer) {
            this._buffer = simpleByteBuffer;
            this._position = simpleByteBuffer._start;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int writeDecimal(BigDecimal bigDecimal, UserByteWriter userByteWriter) throws IOException {
            if (bigDecimal == null || BigDecimal.ZERO.equals(bigDecimal)) {
                return 0;
            }
            BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
            boolean z2 = bigIntegerUnscaledValue.compareTo(BigInteger.ZERO) < 0;
            if (z2) {
                bigIntegerUnscaledValue = bigIntegerUnscaledValue.negate();
            }
            byte[] byteArray = bigIntegerUnscaledValue.toByteArray();
            int i2 = -bigDecimal.scale();
            int iWriteIonInt = userByteWriter != null ? userByteWriter.writeIonInt(i2, IonBinary.lenVarUInt(i2)) : writeIonInt(i2, IonBinary.lenVarUInt(i2));
            byte b2 = byteArray[0];
            if ((b2 & 128) != 0) {
                if (userByteWriter != null) {
                    userByteWriter.write((byte) (z2 ? 128 : 0));
                } else {
                    write((byte) (z2 ? 128 : 0));
                }
                iWriteIonInt++;
            } else if (z2) {
                byteArray[0] = (byte) (b2 | 128);
            }
            if (userByteWriter != null) {
                userByteWriter.write(byteArray, 0, byteArray.length);
            } else {
                write(byteArray, 0, byteArray.length);
            }
            return iWriteIonInt + byteArray.length;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int writeString(String str, UserByteWriter userByteWriter) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i2 < str.length()) {
                int iCharAt = str.charAt(i2);
                if (iCharAt > 127) {
                    if (iCharAt >= 55296 && iCharAt <= 57343) {
                        if (_Private_IonConstants.isHighSurrogate(iCharAt)) {
                            i2++;
                            if (i2 >= str.length()) {
                                throw new IonException("invalid string, unpaired high surrogate character");
                            }
                            char cCharAt = str.charAt(i2);
                            if (!_Private_IonConstants.isLowSurrogate(cCharAt)) {
                                throw new IonException("invalid string, unpaired high surrogate character");
                            }
                            iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                        } else if (_Private_IonConstants.isLowSurrogate(iCharAt)) {
                            throw new IonException("invalid string, unpaired low surrogate character");
                        }
                    }
                    iCharAt = IonBinary.makeUTF8IntFromScalar(iCharAt);
                }
                if (userByteWriter == null) {
                    while (true) {
                        write((byte) (iCharAt & 255));
                        i3++;
                        if ((iCharAt & (-256)) == 0) {
                            break;
                        }
                        iCharAt >>>= 8;
                    }
                } else {
                    while (true) {
                        userByteWriter.write((byte) (iCharAt & 255));
                        i3++;
                        if ((iCharAt & (-256)) == 0) {
                            break;
                        }
                        iCharAt >>>= 8;
                    }
                }
                i2++;
            }
            return i3;
        }

        public void flushTo(OutputStream outputStream) throws IOException {
            this._buffer.writeBytes(outputStream);
            this._position = 0;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void insert(int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("insert length must be non negative");
            }
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            int i3 = simpleByteBuffer._eob;
            int i4 = this._position;
            byte[] bArr = simpleByteBuffer._bytes;
            System.arraycopy(bArr, i4, bArr, i4 + i2, i3 - i4);
            this._buffer._eob += i2;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int position() {
            return this._position - this._buffer._start;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void position(int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("position must be non-negative");
            }
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            int i3 = i2 + simpleByteBuffer._start;
            if (i3 > simpleByteBuffer._eob) {
                throw new IllegalArgumentException("position is past end of buffer");
            }
            this._position = i3;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void remove(int i2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("remove length must be non negative");
            }
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            int i3 = simpleByteBuffer._eob;
            int i4 = this._position;
            byte[] bArr = simpleByteBuffer._bytes;
            System.arraycopy(bArr, i4 + i2, bArr, i4, i3 - i4);
            this._buffer._eob -= i2;
        }

        public void throwException(String str) throws IOException {
            throw new IOException(str);
        }

        public void throwUTF8Exception() throws IOException {
            throwException("Invalid UTF-8 character encounter in a string at pos " + position());
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public final void write(byte b2) {
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            byte[] bArr = simpleByteBuffer._bytes;
            int i2 = this._position;
            int i3 = i2 + 1;
            this._position = i3;
            bArr[i2] = b2;
            if (i3 > simpleByteBuffer._eob) {
                simpleByteBuffer._eob = i3;
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i2) throws IOException {
            write((byte) i2);
        }

        @Override // java.io.OutputStream, com.amazon.ion.impl.ByteWriter
        public void write(byte[] bArr, int i2, int i3) {
            if (bArr == null || i2 < 0 || i2 >= bArr.length || i3 < 0 || i2 + i3 > bArr.length) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(bArr, i2, this._buffer._bytes, this._position, i3);
            int i4 = this._position + i3;
            this._position = i4;
            SimpleByteBuffer simpleByteBuffer = this._buffer;
            if (i4 > simpleByteBuffer._eob) {
                simpleByteBuffer._eob = i4;
            }
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeDecimal(BigDecimal bigDecimal) throws IOException {
            return writeDecimal(bigDecimal, null);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeFloat(double d2) throws IOException {
            if (Double.valueOf(d2).equals(DOUBLE_POS_ZERO)) {
                return 0;
            }
            return writeULong(Double.doubleToRawLongBits(d2), 8);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeIonInt(int i2, int i3) {
            return writeIonInt(i2, i3);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeIonInt(long j2, int i2) {
            if (j2 == 0) {
                return i2;
            }
            if (j2 < 0) {
                j2 = -j2;
            }
            switch (i2) {
                case 8:
                    write((byte) ((j2 >> 56) & 255));
                case 7:
                    write((byte) ((j2 >> 48) & 255));
                case 6:
                    write((byte) ((j2 >> 40) & 255));
                case 5:
                    write((byte) ((j2 >> 32) & 255));
                case 4:
                    write((byte) ((j2 >> 24) & 255));
                case 3:
                    write((byte) ((j2 >> 16) & 255));
                case 2:
                    write((byte) ((j2 >> 8) & 255));
                case 1:
                    write((byte) (j2 & 255));
                    break;
            }
            return i2;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public final int writeString(String str) throws IOException {
            return writeString(str, null);
        }

        public int writeTimestamp(Timestamp timestamp) throws IOException {
            int iWriteVarInt;
            if (timestamp == null) {
                return 0;
            }
            Timestamp.Precision precision = timestamp.getPrecision();
            Integer localOffset = timestamp.getLocalOffset();
            if (localOffset == null) {
                write((byte) -64);
                iWriteVarInt = 1;
            } else {
                iWriteVarInt = writeVarInt(localOffset.intValue(), true);
            }
            if (precision.includes(Timestamp.Precision.YEAR)) {
                iWriteVarInt += writeVarUInt(timestamp.getZYear(), true);
            }
            if (precision.includes(Timestamp.Precision.MONTH)) {
                iWriteVarInt += writeVarUInt(timestamp.getZMonth(), true);
            }
            if (precision.includes(Timestamp.Precision.DAY)) {
                iWriteVarInt += writeVarUInt(timestamp.getZDay(), true);
            }
            if (precision.includes(Timestamp.Precision.MINUTE)) {
                iWriteVarInt = iWriteVarInt + writeVarUInt(timestamp.getZHour(), true) + writeVarUInt(timestamp.getZMinute(), true);
            }
            if (!precision.includes(Timestamp.Precision.SECOND)) {
                return iWriteVarInt;
            }
            int iWriteVarUInt = iWriteVarInt + writeVarUInt(timestamp.getZSecond(), true);
            return timestamp.getZFractionalSecond() != null ? iWriteVarUInt + writeDecimal(timestamp.getZFractionalSecond()) : iWriteVarUInt;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void writeTypeDesc(int i2) {
            write((byte) (i2 & 255));
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeTypeDescWithLength(int i2, int i3) {
            int i4 = (i2 & 15) << 4;
            if (i3 >= 14) {
                writeTypeDesc(i4 | 14);
                return writeVarUInt(i3, IonBinary.lenVarUInt(i3), true) + 1;
            }
            writeTypeDesc(i4 | (i3 & 15));
            return 1;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeTypeDescWithLength(int i2, int i3, int i4) {
            int i5 = (i2 & 15) << 4;
            if (i4 >= 14) {
                writeTypeDesc(i5 | 14);
                return writeVarUInt(i4, i3, true) + 1;
            }
            writeTypeDesc(i5 | (i4 & 15));
            return 1;
        }

        public int writeULong(long j2, int i2) throws IOException {
            switch (i2) {
                case 8:
                    write((byte) ((j2 >> 56) & 255));
                case 7:
                    write((byte) ((j2 >> 48) & 255));
                case 6:
                    write((byte) ((j2 >> 40) & 255));
                case 5:
                    write((byte) ((j2 >> 32) & 255));
                case 4:
                    write((byte) ((j2 >> 24) & 255));
                case 3:
                    write((byte) ((j2 >> 16) & 255));
                case 2:
                    write((byte) ((j2 >> 8) & 255));
                case 1:
                    write((byte) (j2 & 255));
                    break;
            }
            return i2;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarInt(int i2, int i3, boolean z2) {
            if (i2 == 0) {
                if (z2) {
                    write((byte) -128);
                }
                return i3;
            }
            boolean z3 = i2 < 0;
            if (z3) {
                i2 = -i2;
            }
            int i4 = (byte) ((i2 >>> ((i3 - 1) * 7)) & 127);
            if (z3) {
                i4 |= 64;
            }
            if (i3 == 1) {
                i4 |= 128;
            }
            write((byte) i4);
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            return i3;
                        }
                        write((byte) ((i2 >> 21) & 127));
                    }
                    write((byte) ((i2 >> 14) & 127));
                }
                write((byte) ((i2 >> 7) & 127));
            }
            write((byte) ((i2 & 127) | 128));
            return i3;
        }

        public int writeVarInt(int i2, boolean z2) {
            return writeVarInt(i2, IonBinary.lenVarInt(i2), z2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarInt(long j2, int i2, boolean z2) {
            int i3;
            if (j2 == 0) {
                if (z2) {
                    write((byte) -128);
                }
                return i2;
            }
            if (j2 < 0) {
                j2 = -j2;
                if (j2 == Long.MIN_VALUE) {
                    i3 = (byte) ((j2 >>> (i2 * 7)) & 127);
                } else {
                    byte b2 = (byte) ((j2 >>> (i2 * 7)) & 127);
                    i3 = i2 == 1 ? b2 | 128 : b2;
                }
                write((byte) (i3 | 64));
            } else {
                int i4 = (byte) ((j2 >>> (i2 * 7)) & 127);
                if (i2 == 1) {
                    i4 |= 128;
                }
                write((byte) i4);
            }
            switch (i2 - 1) {
                case 9:
                    write((byte) ((j2 >>> 63) & 127));
                case 8:
                    write((byte) ((j2 >> 56) & 127));
                case 7:
                    write((byte) ((j2 >> 49) & 127));
                case 6:
                    write((byte) ((j2 >> 42) & 127));
                case 5:
                    write((byte) ((j2 >> 35) & 127));
                case 4:
                    write((byte) ((j2 >> 28) & 127));
                case 3:
                    write((byte) ((j2 >> 21) & 127));
                case 2:
                    write((byte) ((j2 >> 14) & 127));
                case 1:
                    write((byte) ((j2 >> 7) & 127));
                case 0:
                    write((byte) ((j2 & 127) | 128));
                    break;
            }
            return i2;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarUInt(int i2, int i3, boolean z2) {
            if (i2 < 0) {
                throw new IllegalArgumentException("signed int where unsigned (>= 0) was expected");
            }
            int i4 = i3 - 1;
            if (i4 != -1) {
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    write((byte) ((i2 >> 28) & 127));
                                }
                            }
                            write((byte) ((i2 >> 21) & 127));
                        }
                        write((byte) ((i2 >> 14) & 127));
                    }
                    write((byte) ((i2 >> 7) & 127));
                }
                write((byte) (((long) (i2 & 127)) | 128));
                return i3;
            }
            if (z2) {
                write((byte) -128);
                return 1;
            }
            return i3;
        }

        public int writeVarUInt(int i2, boolean z2) {
            return writeVarUInt(i2, IonBinary.lenVarUInt(i2), z2);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarUInt(long j2, int i2, boolean z2) {
            switch (i2 - 1) {
                case -1:
                    if (z2) {
                        write((byte) -128);
                    }
                    break;
                case 0:
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 1:
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 2:
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 3:
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 4:
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 5:
                    write((byte) ((j2 >> 35) & ((long) 127)));
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 6:
                    write((byte) ((j2 >> 42) & ((long) 127)));
                    write((byte) ((j2 >> 35) & ((long) 127)));
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 7:
                    write((byte) ((j2 >> 49) & ((long) 127)));
                    write((byte) ((j2 >> 42) & ((long) 127)));
                    write((byte) ((j2 >> 35) & ((long) 127)));
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 8:
                    write((byte) ((j2 >> 56) & ((long) 127)));
                    write((byte) ((j2 >> 49) & ((long) 127)));
                    write((byte) ((j2 >> 42) & ((long) 127)));
                    write((byte) ((j2 >> 35) & ((long) 127)));
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
                case 9:
                    write((byte) ((j2 >> 63) & ((long) 127)));
                    write((byte) ((j2 >> 56) & ((long) 127)));
                    write((byte) ((j2 >> 49) & ((long) 127)));
                    write((byte) ((j2 >> 42) & ((long) 127)));
                    write((byte) ((j2 >> 35) & ((long) 127)));
                    write((byte) ((j2 >> 28) & ((long) 127)));
                    write((byte) ((j2 >> 21) & ((long) 127)));
                    write((byte) ((j2 >> 14) & ((long) 127)));
                    write((byte) ((j2 >> 7) & ((long) 127)));
                    write((byte) ((j2 & ((long) 127)) | 128));
                    break;
            }
            return i2;
        }
    }

    public static final class UserByteWriter extends OutputStream implements ByteWriter {
        private static final int MAX_FLOAT_BINARY_LENGTH = 8;
        private static final int MAX_UINT7_BINARY_LENGTH = 5;
        private static final int REQUIRED_BUFFER_SPACE = 8;
        int _buffer_size;
        int _limit;
        int _position;
        SimpleByteWriter _simple_writer;
        OutputStream _user_stream;

        public UserByteWriter(OutputStream outputStream, byte[] bArr) {
            if (bArr == null || bArr.length < 8) {
                throw new IllegalArgumentException("requires a buffer at least 8 bytes long");
            }
            this._simple_writer = new SimpleByteWriter(new SimpleByteBuffer(bArr));
            this._user_stream = outputStream;
            int length = bArr.length;
            this._buffer_size = length;
            this._limit = length;
        }

        private final void checkForSpace(int i2) {
            if (this._position + i2 > this._limit) {
                flush();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            if (this._position + this._buffer_size > this._limit) {
                try {
                    this._simple_writer.flushTo(this._user_stream);
                    this._limit = this._position + this._buffer_size;
                } catch (IOException e2) {
                    throw new IonException(e2);
                }
            }
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void insert(int i2) {
            throw new UnsupportedOperationException("use a SimpleByteWriter if you need to insert");
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int position() {
            return this._position;
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void position(int i2) {
            throw new UnsupportedOperationException("use a SimpleByteWriter if you need to set your position");
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void remove(int i2) {
            throw new UnsupportedOperationException("use a SimpleByteWriter if you need to remove bytes");
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void write(byte b2) throws IOException {
            checkForSpace(1);
            this._simple_writer.write(b2);
            this._position++;
        }

        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
            write((byte) i2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeDecimal(BigDecimal bigDecimal) throws IOException {
            return this._simple_writer.writeDecimal(bigDecimal, this);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeFloat(double d2) throws IOException {
            checkForSpace(8);
            return this._simple_writer.writeFloat(d2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeIonInt(int i2, int i3) throws IOException {
            checkForSpace(i3);
            return this._simple_writer.writeIonInt(i2, i3);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeIonInt(long j2, int i2) throws IOException {
            checkForSpace(i2);
            return this._simple_writer.writeIonInt(j2, i2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeString(String str) throws IOException {
            return this._simple_writer.writeString(str, this);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public void writeTypeDesc(int i2) throws IOException {
            checkForSpace(1);
            this._simple_writer.writeTypeDesc(i2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeTypeDescWithLength(int i2, int i3) throws IOException {
            checkForSpace(6);
            return this._simple_writer.writeTypeDescWithLength(i2, i3);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeTypeDescWithLength(int i2, int i3, int i4) throws IOException {
            checkForSpace(6);
            return this._simple_writer.writeTypeDescWithLength(i2, i3, i4);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarInt(int i2, int i3, boolean z2) throws IOException {
            checkForSpace(i3);
            return this._simple_writer.writeVarInt(i2, i3, z2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarInt(long j2, int i2, boolean z2) throws IOException {
            checkForSpace(i2);
            return this._simple_writer.writeVarInt(j2, i2, z2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarUInt(int i2, int i3, boolean z2) throws IOException {
            checkForSpace(i3);
            return this._simple_writer.writeVarUInt(i2, i3, z2);
        }

        @Override // com.amazon.ion.impl.ByteWriter
        public int writeVarUInt(long j2, int i2, boolean z2) throws IOException {
            checkForSpace(i2);
            return this._simple_writer.writeVarUInt(j2, i2, z2);
        }
    }

    public SimpleByteBuffer(byte[] bArr) {
        this(bArr, 0, bArr.length, false);
    }

    public SimpleByteBuffer(byte[] bArr, int i2, int i3) {
        this(bArr, i2, i3, false);
    }

    public SimpleByteBuffer(byte[] bArr, int i2, int i3, boolean z2) {
        int i4;
        if (bArr == null || i2 < 0 || i2 > bArr.length || i3 < 0 || (i4 = i3 + i2) > bArr.length) {
            throw new IllegalArgumentException();
        }
        this._bytes = bArr;
        this._start = i2;
        this._eob = i4;
        this._is_read_only = z2;
    }

    public SimpleByteBuffer(byte[] bArr, boolean z2) {
        this(bArr, 0, bArr.length, z2);
    }

    @Override // com.amazon.ion.impl.ByteBuffer
    public int getBytes(byte[] bArr, int i2, int i3) {
        if (bArr == null || i2 < 0 || i2 > bArr.length || i3 < 0 || i2 + i3 > bArr.length) {
            throw new IllegalArgumentException();
        }
        int i4 = this._eob;
        int i5 = this._start;
        int i6 = i4 - i5;
        if (i6 > i3) {
            throw new IllegalArgumentException("insufficient space in destination buffer");
        }
        System.arraycopy(this._bytes, i5, bArr, i2, i6);
        return i6;
    }

    @Override // com.amazon.ion.impl.ByteBuffer
    public byte[] getBytes() {
        int i2 = this._eob;
        int i3 = this._start;
        int i4 = i2 - i3;
        byte[] bArr = new byte[i4];
        System.arraycopy(this._bytes, i3, bArr, 0, i4);
        return bArr;
    }

    public int getLength() {
        return this._eob - this._start;
    }

    @Override // com.amazon.ion.impl.ByteBuffer
    public ByteReader getReader() {
        return new SimpleByteReader(this);
    }

    @Override // com.amazon.ion.impl.ByteBuffer
    public ByteWriter getWriter() {
        if (this._is_read_only) {
            throw new IllegalStateException("this buffer is read only");
        }
        return new SimpleByteWriter(this);
    }

    @Override // com.amazon.ion.impl.ByteBuffer
    public void writeBytes(OutputStream outputStream) throws IOException {
        int i2 = this._eob;
        int i3 = this._start;
        outputStream.write(this._bytes, i3, i2 - i3);
    }
}
