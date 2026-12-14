package com.amazon.ion.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.work.WorkInfo;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.Decimal;
import com.amazon.ion.IonException;
import com.amazon.ion.SymbolTable;
import com.amazon.ion.SymbolToken;
import com.amazon.ion.Timestamp;
import com.amazon.ion.UnexpectedEofException;
import com.amazon.ion.util.IonStreamUtils;
import com.amazon.ion.util.IonTextUtils;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PushbackReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import org.kotlincrypto.bitops.bits.Counter;

/* JADX INFO: loaded from: classes24.dex */
final class IonBinary {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int SIZE_OF_LONG = 8;
    static final int _ib_FLOAT64_LEN = 8;
    static final int _ib_INT64_LEN_MAX = 8;
    static final int _ib_TOKEN_LEN = 1;
    static final int _ib_VAR_INT32_LEN_MAX = 5;
    static final int _ib_VAR_INT64_LEN_MAX = 10;
    static boolean debugValidation = false;
    private static final BigInteger MAX_LONG_VALUE = new BigInteger(Long.toString(Long.MAX_VALUE));
    private static final Double DOUBLE_POS_ZERO = Double.valueOf(0.0d);
    static final int ZERO_DECIMAL_TYPEDESC = _Private_IonConstants.makeTypeDescriptor(5, 0);
    static final int NULL_DECIMAL_TYPEDESC = _Private_IonConstants.makeTypeDescriptor(5, 15);

    /* JADX INFO: renamed from: com.amazon.ion.impl.IonBinary$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$Timestamp$Precision;

        static {
            int[] iArr = new int[Timestamp.Precision.values().length];
            $SwitchMap$com$amazon$ion$Timestamp$Precision = iArr;
            try {
                iArr[Timestamp.Precision.FRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Timestamp.Precision.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Timestamp.Precision.MINUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Timestamp.Precision.DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Timestamp.Precision.MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$ion$Timestamp$Precision[Timestamp.Precision.YEAR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class BufferManager {
        BlockedBuffer _buf;
        Reader _reader;
        Writer _writer;

        public BufferManager() {
            this._buf = new BlockedBuffer();
            openReader();
            openWriter();
        }

        public BufferManager(BlockedBuffer blockedBuffer) {
            this._buf = blockedBuffer;
            openReader();
            openWriter();
        }

        public BufferManager(InputStream inputStream) {
            this();
            try {
                this._writer.write(inputStream);
            } catch (IOException e2) {
                throw new IonException(e2);
            }
        }

        public BufferManager(InputStream inputStream, int i2) {
            this();
            try {
                this._writer.write(inputStream, i2);
            } catch (IOException e2) {
                throw new IonException(e2);
            }
        }

        public static BufferManager makeReadManager(BlockedBuffer blockedBuffer) {
            BufferManager bufferManager = new BufferManager(blockedBuffer);
            bufferManager.openReader();
            return bufferManager;
        }

        public static BufferManager makeReadWriteManager(BlockedBuffer blockedBuffer) {
            BufferManager bufferManager = new BufferManager(blockedBuffer);
            bufferManager.openReader();
            bufferManager.openWriter();
            return bufferManager;
        }

        public BlockedBuffer buffer() {
            return this._buf;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public BufferManager m12244clone() throws CloneNotSupportedException {
            return new BufferManager(this._buf.m12243clone());
        }

        public Reader openReader() {
            if (this._reader == null) {
                this._reader = new Reader(this._buf);
            }
            return this._reader;
        }

        public Writer openWriter() {
            if (this._writer == null) {
                this._writer = new Writer(this._buf);
            }
            return this._writer;
        }

        public Reader reader() {
            return this._reader;
        }

        public Reader reader(int i2) throws IOException {
            this._reader.setPosition(i2);
            return this._reader;
        }

        public Writer writer() {
            return this._writer;
        }

        public Writer writer(int i2) throws IOException {
            this._writer.setPosition(i2);
            return this._writer;
        }
    }

    public static class PositionMarker {
        int _pos;
        Object _userData;

        public PositionMarker() {
        }

        public PositionMarker(int i2, Object obj) {
            this._pos = i2;
            this._userData = obj;
        }

        public int getPosition() {
            return this._pos;
        }

        public Object getUserData() {
            return this._userData;
        }

        public void setPosition(int i2) {
            this._pos = i2;
        }

        public void setUserData(Object obj) {
            this._userData = obj;
        }
    }

    public static final class Reader extends BlockedBuffer.BlockedByteInputStream {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        public Reader(BlockedBuffer blockedBuffer) {
            super(blockedBuffer);
        }

        public Reader(BlockedBuffer blockedBuffer, int i2) {
            super(blockedBuffer, i2);
        }

        public byte[] getBytes() throws IOException {
            if (this._buf == null) {
                return null;
            }
            sync();
            setPosition(0);
            int size = this._buf.size();
            byte[] bArr = new byte[size];
            if (_Private_Utils.readFully(this, bArr) == size) {
                return bArr;
            }
            throw new UnexpectedEofException();
        }

        public int readActualTypeDesc() throws IOException {
            int lowNibble;
            int i2 = read();
            if (i2 < 0) {
                throwUnexpectedEOFException();
            }
            int typeCode = _Private_IonConstants.getTypeCode(i2);
            if (typeCode == 14 && (lowNibble = _Private_IonConstants.getLowNibble(i2)) != 0) {
                readLength(typeCode, lowNibble);
                for (int varIntAsInt = readVarIntAsInt(); varIntAsInt > 0; varIntAsInt--) {
                    if (read() < 0) {
                        throwUnexpectedEOFException();
                    }
                }
                i2 = read();
                if (i2 < 0) {
                    throwUnexpectedEOFException();
                }
            }
            return i2;
        }

        public int[] readAnnotations() throws IOException {
            int varUIntAsInt = readVarUIntAsInt();
            int iPosition = position();
            int i2 = varUIntAsInt + iPosition;
            int i3 = 0;
            int i4 = 0;
            while (position() < i2) {
                readVarUIntAsInt();
                i4++;
            }
            if (i4 <= 0) {
                return null;
            }
            int[] iArr = new int[i4];
            setPosition(iPosition);
            while (position() < i2) {
                iArr[i3] = readVarUIntAsInt();
                i3++;
            }
            return iArr;
        }

        public Decimal readDecimalValue(int i2) throws IOException {
            BigInteger bigInteger;
            MathContext mathContext = MathContext.UNLIMITED;
            int i3 = 0;
            if (i2 == 0) {
                return Decimal.valueOf(0, mathContext);
            }
            int iPosition = position();
            int varIntAsInt = readVarIntAsInt();
            int iPosition2 = i2 - (position() - iPosition);
            if (iPosition2 > 0) {
                byte[] bArr = new byte[iPosition2];
                IonBinary.readAll(this, bArr, 0, iPosition2);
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
            int i4 = -varIntAsInt;
            return (bigInteger.signum() == 0 && i3 == -1) ? Decimal.negativeZero(i4, mathContext) : Decimal.valueOf(bigInteger, i4, mathContext);
        }

        public double readFloatValue(int i2) throws IOException {
            if (i2 == 0) {
                return 0.0d;
            }
            if (i2 == 8) {
                return Double.longBitsToDouble(readUIntAsLong(i2));
            }
            throw new IonException("Length of float read must be 0 or 8");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:21:0x0035  */
        /* JADX WARN: Code duplicated, block: B:24:0x0041  */
        /* JADX WARN: Code duplicated, block: B:27:0x004a  */
        /* JADX WARN: Code duplicated, block: B:29:0x004c A[RETURN] */
        @Deprecated
        public int readIntAsInt(int i2) throws IOException {
            int i3;
            int i4;
            if (i2 <= 0) {
                return 0;
            }
            int i5 = read();
            if (i5 < 0) {
                throwUnexpectedEOFException();
            }
            int i6 = i5 & 127;
            boolean z2 = (i5 & 128) != 0;
            switch (i2 - 1) {
                case 2:
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    int i7 = i3 | (i6 << 8);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i6 = (i7 << 8) | i4;
                    if (z2) {
                        return -i6;
                    }
                    return i6;
                case 3:
                    int i8 = read();
                    if (i8 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i6 = (i6 << 8) | i8;
                    i3 = read();
                    if (i3 < 0) {
                        throwUnexpectedEOFException();
                    }
                    int i9 = i3 | (i6 << 8);
                    i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i6 = (i9 << 8) | i4;
                    if (z2) {
                        return -i6;
                    }
                    return i6;
                case 4:
                case 5:
                case 6:
                case 7:
                    throw new IonException("overflow attempt to read long value into an int");
                default:
                    if (z2) {
                        return -i6;
                    }
                    return i6;
            }
        }

        public long readIntAsLong(int i2) throws IOException {
            if (i2 <= 0) {
                return 0L;
            }
            int i3 = read();
            if (i3 < 0) {
                throwUnexpectedEOFException();
            }
            long j2 = i3 & 127;
            boolean z2 = (i3 & 128) != 0;
            switch (i2 - 1) {
                case 8:
                    int i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i4);
                case 7:
                    int i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i5);
                case 6:
                    int i6 = read();
                    if (i6 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i6);
                case 5:
                    int i7 = read();
                    if (i7 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i7);
                case 4:
                    int i8 = read();
                    if (i8 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i8);
                case 3:
                    int i9 = read();
                    if (i9 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i9);
                case 2:
                    int i10 = read();
                    if (i10 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i10);
                case 1:
                    int i11 = read();
                    if (i11 < 0) {
                        throwUnexpectedEOFException();
                    }
                    j2 = (j2 << 8) | ((long) i11);
                    break;
            }
            return z2 ? -j2 : j2;
        }

        public int readLength(int i2, int i3) throws IOException {
            if (i2 != 99) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 14:
                        if (i3 != 0) {
                            if (i3 == 14) {
                                return readVarUIntAsInt();
                            }
                            if (i3 != 15) {
                            }
                        }
                    case 0:
                    case 1:
                        return 0;
                    case 13:
                        if (i3 != 0) {
                            if (i3 == 1 || i3 == 14) {
                                return readVarUIntAsInt();
                            }
                            if (i3 != 15) {
                            }
                        }
                        return 0;
                    default:
                        throw new BlockedBuffer.BlockedBufferException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid type id encountered: "));
                }
            } else if (i3 == 14) {
                return readVarUIntAsInt();
            }
            return i3;
        }

        public String readString() throws IOException {
            int i2 = read();
            if (_Private_IonConstants.getTypeCode(i2) != 8) {
                throw new IonException("readString helper only works for string(7) not " + ((i2 >> 4) & 15));
            }
            int varUIntAsInt = i2 & 15;
            if (varUIntAsInt == 15) {
                return null;
            }
            if (varUIntAsInt == 14) {
                varUIntAsInt = readVarUIntAsInt();
            }
            return readString(varUIntAsInt);
        }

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

        public Timestamp readTimestampValue(int i2) throws IOException {
            Timestamp.Precision precision;
            int i3;
            int i4;
            int i5;
            int i6;
            Decimal decimalValue = null;
            if (i2 < 1) {
                return null;
            }
            int iPosition = position() + i2;
            Integer varIntWithNegativeZero = readVarIntWithNegativeZero();
            int varUIntAsInt = readVarUIntAsInt();
            Timestamp.Precision precision2 = Timestamp.Precision.YEAR;
            int varUIntAsInt2 = 0;
            if (position() < iPosition) {
                int varUIntAsInt3 = readVarUIntAsInt();
                precision = Timestamp.Precision.MONTH;
                if (position() < iPosition) {
                    int varUIntAsInt4 = readVarUIntAsInt();
                    Timestamp.Precision precision3 = Timestamp.Precision.DAY;
                    if (position() < iPosition) {
                        int varUIntAsInt5 = readVarUIntAsInt();
                        int varUIntAsInt6 = readVarUIntAsInt();
                        Timestamp.Precision precision4 = Timestamp.Precision.MINUTE;
                        if (position() < iPosition) {
                            varUIntAsInt2 = readVarUIntAsInt();
                            precision4 = Timestamp.Precision.SECOND;
                            int iPosition2 = iPosition - position();
                            if (iPosition2 > 0) {
                                decimalValue = readDecimalValue(iPosition2);
                            }
                        }
                        i3 = varUIntAsInt4;
                        precision = precision4;
                        i5 = varUIntAsInt6;
                        i4 = varUIntAsInt5;
                        decimalValue = decimalValue;
                        i6 = varUIntAsInt2;
                    } else {
                        i3 = varUIntAsInt4;
                        precision = precision3;
                        i4 = 0;
                    }
                    varUIntAsInt2 = varUIntAsInt3;
                } else {
                    i3 = 0;
                    i4 = 0;
                }
                i5 = i4;
                i6 = i5;
                varUIntAsInt2 = varUIntAsInt3;
            } else {
                precision = precision2;
                decimalValue = null;
                i3 = 0;
                i4 = 0;
                i5 = 0;
                i6 = 0;
            }
            try {
                return Timestamp.createFromUtcFields(precision, varUIntAsInt, varUIntAsInt2, i3, i4, i5, i6, decimalValue, varIntWithNegativeZero);
            } catch (IllegalArgumentException e2) {
                throw new IonException(e2.getMessage() + " at: " + position());
            }
        }

        public int readToken() throws IOException, UnexpectedEofException {
            int i2 = read();
            if (i2 < 0) {
                throwUnexpectedEOFException();
            }
            return i2;
        }

        public BigInteger readUIntAsBigInteger(int i2, int i3) throws IOException {
            byte[] bArr = new byte[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = read();
                if (i5 < 0) {
                    throwUnexpectedEOFException();
                }
                bArr[i4] = (byte) i5;
            }
            return new BigInteger(i3, bArr);
        }

        public int readUIntAsInt(int i2) throws IOException {
            int i3 = 0;
            if (i2 == 0) {
                return 0;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IonException("overflow attempt to read long value into an int");
                        }
                        i3 = read();
                        if (i3 < 0) {
                            throwUnexpectedEOFException();
                        }
                    }
                    int i4 = read();
                    if (i4 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i3 = (i3 << 8) | i4;
                }
                int i5 = read();
                if (i5 < 0) {
                    throwUnexpectedEOFException();
                }
                i3 = (i3 << 8) | i5;
            }
            int i6 = read();
            if (i6 < 0) {
                throwUnexpectedEOFException();
            }
            return (i3 << 8) | i6;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:12:0x0020  */
        /* JADX WARN: Code duplicated, block: B:16:0x002c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0038  */
        /* JADX WARN: Code duplicated, block: B:24:0x0044  */
        /* JADX WARN: Code duplicated, block: B:28:0x0050  */
        /* JADX WARN: Code duplicated, block: B:32:0x005c  */
        /* JADX WARN: Code duplicated, block: B:36:0x0068  */
        public long readUIntAsLong(int i2) throws IOException {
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
                    throw new IonException("overflow attempt to read long value into an int");
            }
        }

        public int readUnicodeScalar() throws IOException {
            int i2 = read();
            if (i2 < 0) {
                return -1;
            }
            if ((i2 & 128) == 0) {
                return i2;
            }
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
                throw new IonException("illegal surrgate value encountered in input utf-8 stream");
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
            throw new IonException("illegal surrgate value encountered in input utf-8 stream");
        }

        public int readVarIntAsInt() throws IOException {
            int i2 = read();
            if (i2 < 0) {
                throwUnexpectedEOFException();
            }
            boolean z2 = (i2 & 64) != 0;
            int i3 = i2 & 63;
            if ((i2 & 128) == 0) {
                int i4 = read();
                if (i4 < 0) {
                    throwUnexpectedEOFException();
                }
                i3 = (i3 << 7) | (i4 & 127);
                if ((i4 & 128) == 0) {
                    int i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i3 = (i3 << 7) | (i5 & 127);
                    if ((i5 & 128) == 0) {
                        int i6 = read();
                        if (i6 < 0) {
                            throwUnexpectedEOFException();
                        }
                        i3 = (i3 << 7) | (i6 & 127);
                        if ((i6 & 128) == 0) {
                            int i7 = read();
                            if (i7 < 0) {
                                throwUnexpectedEOFException();
                            }
                            i3 = (i3 << 7) | (i7 & 127);
                            if ((i7 & 128) == 0) {
                                throw new IonException("var int overflow at: " + position());
                            }
                        }
                    }
                }
            }
            return z2 ? -i3 : i3;
        }

        public long readVarIntAsLong() throws IOException {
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
                            throw new IonException("overflow attempt to read long value into a long");
                        }
                        j2 = (j2 << 7) | ((long) (i2 & 127));
                    } while ((i2 & 128) == 0);
                }
            }
            return z2 ? -j2 : j2;
        }

        public Integer readVarIntWithNegativeZero() throws IOException {
            int i2 = read();
            if (i2 < 0) {
                throwUnexpectedEOFException();
            }
            boolean z2 = (i2 & 64) != 0;
            int i3 = i2 & 63;
            if ((i2 & 128) == 0) {
                int i4 = read();
                if (i4 < 0) {
                    throwUnexpectedEOFException();
                }
                i3 = (i3 << 7) | (i4 & 127);
                if ((i4 & 128) == 0) {
                    int i5 = read();
                    if (i5 < 0) {
                        throwUnexpectedEOFException();
                    }
                    i3 = (i3 << 7) | (i5 & 127);
                    if ((i5 & 128) == 0) {
                        int i6 = read();
                        if (i6 < 0) {
                            throwUnexpectedEOFException();
                        }
                        i3 = (i3 << 7) | (i6 & 127);
                        if ((i6 & 128) == 0) {
                            int i7 = read();
                            if (i7 < 0) {
                                throwUnexpectedEOFException();
                            }
                            i3 = (i3 << 7) | (i7 & 127);
                            if ((i7 & 128) == 0) {
                                throw new IonException("var int overflow at: " + position());
                            }
                        }
                    }
                }
            }
            if (!z2) {
                return Integer.valueOf(i3);
            }
            if (i3 != 0) {
                return Integer.valueOf(-i3);
            }
            return null;
        }

        public int readVarUIntAsInt() throws IOException {
            int i2 = read();
            if (i2 < 0) {
                throwUnexpectedEOFException();
            }
            int i3 = i2 & 127;
            if ((i2 & 128) != 0) {
                return i3;
            }
            int i4 = read();
            if (i4 < 0) {
                throwUnexpectedEOFException();
            }
            int i5 = (i3 << 7) | (i4 & 127);
            if ((i4 & 128) != 0) {
                return i5;
            }
            int i6 = read();
            if (i6 < 0) {
                throwUnexpectedEOFException();
            }
            int i7 = (i5 << 7) | (i6 & 127);
            if ((i6 & 128) != 0) {
                return i7;
            }
            int i8 = read();
            if (i8 < 0) {
                throwUnexpectedEOFException();
            }
            int i9 = (i7 << 7) | (i8 & 127);
            if ((i8 & 128) != 0) {
                return i9;
            }
            int i10 = read();
            if (i10 < 0) {
                throwUnexpectedEOFException();
            }
            int i11 = (i9 << 7) | (i10 & 127);
            if ((i10 & 128) != 0) {
                return i11;
            }
            throw new IonException("var int overflow at: " + position());
        }

        public long readVarUIntAsLong() throws IOException {
            int i2;
            long j2 = 0;
            do {
                i2 = read();
                if (i2 < 0) {
                    throwUnexpectedEOFException();
                }
                if (((-144115188075855872L) & j2) != 0) {
                    throw new IonException("overflow attempt to read long value into a long");
                }
                j2 = (j2 << 7) | ((long) (i2 & 127));
            } while ((i2 & 128) == 0);
            return j2;
        }

        public boolean skipThroughNopPad() throws IOException {
            int i2 = this._pos;
            boolean z2 = _Private_IonConstants.getTypeCode(read()) == 14;
            setPosition(i2);
            int actualTypeDesc = readActualTypeDesc();
            int typeCode = _Private_IonConstants.getTypeCode(actualTypeDesc);
            int lowNibble = _Private_IonConstants.getLowNibble(actualTypeDesc);
            if (typeCode != 0 || lowNibble == 15) {
                setPosition(i2);
                return false;
            }
            if (z2) {
                throw new IonException("NOP padding is not allowed within annotation wrappers.");
            }
            int length = readLength(99, lowNibble);
            long j2 = length;
            long jSkip = skip(j2);
            if (length <= 0 || j2 == jSkip) {
                return true;
            }
            throw new IonException("Nop pad too short declared length: " + length + " pad actual size: " + jSkip);
        }

        public void throwUTF8Exception() {
            throw new IonException("Invalid UTF-8 character encounter in a string at pos " + position());
        }

        public void throwUnexpectedEOFException() {
            throw new BlockedBuffer.BlockedBufferException("unexpected EOF in value at offset " + position());
        }
    }

    public static final class Writer extends BlockedBuffer.BlockedByteOutputStream {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final byte[] negativeZeroBitArray = {-128};
        private static final byte[] positiveZeroBitArray = _Private_Utils.EMPTY_BYTE_ARRAY;
        static final int stringBufferLen = 128;
        int _pending_high_surrogate;
        Stack<Integer> _pending_high_surrogate_stack;
        Stack<PositionMarker> _pos_stack;
        private byte[] numberBuffer;
        byte[] singleCodepointUtf8Buffer;
        byte[] stringBuffer;

        public static class lhNode {
            int _hn;
            boolean _length_follows;
            int _lownibble;

            public lhNode(int i2, int i3, boolean z2) {
                this._hn = i2;
                this._lownibble = i3;
                this._length_follows = z2;
            }
        }

        public Writer() {
            this.numberBuffer = new byte[10];
            this.singleCodepointUtf8Buffer = new byte[4];
            this.stringBuffer = new byte[128];
        }

        public Writer(BlockedBuffer blockedBuffer) {
            super(blockedBuffer);
            this.numberBuffer = new byte[10];
            this.singleCodepointUtf8Buffer = new byte[4];
            this.stringBuffer = new byte[128];
        }

        public Writer(BlockedBuffer blockedBuffer, int i2) {
            super(blockedBuffer, i2);
            this.numberBuffer = new byte[10];
            this.singleCodepointUtf8Buffer = new byte[4];
            this.stringBuffer = new byte[128];
        }

        private final int _writeUnicodeScalarToByteBuffer(int i2, byte[] bArr, int i3) throws IOException {
            if (i2 < 2048) {
                bArr[i3] = (byte) (((i2 >> 6) | 192) & 255);
                bArr[i3 + 1] = (byte) (((i2 & 63) | 128) & 255);
                return 2;
            }
            if (i2 < 65536) {
                if (i2 > 55295 && i2 < 57344) {
                    throwUTF8Exception();
                }
                bArr[i3] = (byte) (((i2 >> 12) | 224) & 255);
                bArr[i3 + 1] = (byte) ((((i2 >> 6) & 63) | 128) & 255);
                bArr[i3 + 2] = (byte) (((i2 & 63) | 128) & 255);
                return 3;
            }
            if (i2 > 1114111) {
                throwUTF8Exception();
                return -1;
            }
            bArr[i3] = (byte) (((i2 >> 18) | 240) & 255);
            bArr[i3 + 1] = (byte) ((((i2 >> 12) & 63) | 128) & 255);
            bArr[i3 + 2] = (byte) ((((i2 >> 6) & 63) | 128) & 255);
            bArr[i3 + 3] = (byte) (((i2 & 63) | 128) & 255);
            return 4;
        }

        public void appendToLongValue(int i2, boolean z2, boolean z3, boolean z4, PushbackReader pushbackReader) throws IOException, UnexpectedEofException {
            int iMakeUnicodeScalar;
            if (IonBinary.debugValidation) {
                if (i2 == -1 && z2) {
                    throw new IllegalStateException("longstrings have to have a terminator, no eof termination");
                }
                _validate();
            }
            while (true) {
                iMakeUnicodeScalar = pushbackReader.read();
                if (iMakeUnicodeScalar == i2) {
                    if (z2 && !isLongTerminator(i2, pushbackReader)) {
                        break;
                        break;
                    }
                    break;
                }
                if (iMakeUnicodeScalar == -1) {
                    throw new UnexpectedEofException();
                }
                if (iMakeUnicodeScalar == 10 || iMakeUnicodeScalar == 13) {
                    if (i2 != -1 && !z2) {
                        throw new IonException("unexpected line terminator encountered in quoted string");
                    }
                } else if (!z4 || iMakeUnicodeScalar != 92 || (iMakeUnicodeScalar = IonTokenReader.readEscapedCharacter(pushbackReader, z3)) != -2) {
                }
                if (!z3) {
                    int i3 = this._pending_high_surrogate;
                    if (i3 == 0) {
                        int i4 = iMakeUnicodeScalar & _Private_IonConstants.surrogate_mask;
                        if (i4 == 55296) {
                            int escapedCharacter = pushbackReader.read();
                            if (escapedCharacter == i2) {
                                if (z2 && isLongTerminator(i2, pushbackReader)) {
                                    this._pending_high_surrogate = iMakeUnicodeScalar;
                                    iMakeUnicodeScalar = i2;
                                    break;
                                } else {
                                    throw new IonException("Text contains unmatched UTF-16 high surrogate " + IonTextUtils.printCodePointAsString(iMakeUnicodeScalar));
                                }
                            }
                            if (escapedCharacter == -1) {
                                throw new UnexpectedEofException();
                            }
                            while (z4 && escapedCharacter == 92) {
                                escapedCharacter = IonTokenReader.readEscapedCharacter(pushbackReader, z3);
                                if (escapedCharacter != -2) {
                                    break;
                                }
                                escapedCharacter = pushbackReader.read();
                                if (escapedCharacter == i2) {
                                    if (z2 && isLongTerminator(i2, pushbackReader)) {
                                        this._pending_high_surrogate = iMakeUnicodeScalar;
                                        iMakeUnicodeScalar = escapedCharacter;
                                        break;
                                    } else {
                                        throw new IonException("Text contains unmatched UTF-16 high surrogate " + IonTextUtils.printCodePointAsString(iMakeUnicodeScalar));
                                    }
                                }
                                if (escapedCharacter == -1) {
                                    throw new UnexpectedEofException();
                                }
                            }
                            if (this._pending_high_surrogate != 0) {
                                break;
                            }
                            if ((escapedCharacter & _Private_IonConstants.surrogate_mask) != 56320) {
                                throw new IonException("Text contains unmatched UTF-16 high surrogate " + IonTextUtils.printCodePointAsString(iMakeUnicodeScalar));
                            }
                            iMakeUnicodeScalar = _Private_IonConstants.makeUnicodeScalar(iMakeUnicodeScalar, escapedCharacter);
                        } else if (i4 == 56320) {
                            throw new IonException("Text contains unmatched UTF-16 low surrogate " + IonTextUtils.printCodePointAsString(iMakeUnicodeScalar));
                        }
                    } else {
                        if ((iMakeUnicodeScalar & _Private_IonConstants.surrogate_mask) != 56320) {
                            throw new IonException("Text contains unmatched UTF-16 high surrogate " + IonTextUtils.printCodePointAsString(this._pending_high_surrogate));
                        }
                        iMakeUnicodeScalar = _Private_IonConstants.makeUnicodeScalar(i3, iMakeUnicodeScalar);
                        this._pending_high_surrogate = 0;
                    }
                    writeUnicodeScalarAsUTF8(iMakeUnicodeScalar);
                } else {
                    if ((iMakeUnicodeScalar & (-256)) != 0) {
                        throw new IonException("escaped character value too large in clob (0 to 255 only)");
                    }
                    write((byte) (iMakeUnicodeScalar & 255));
                }
            }
            if (iMakeUnicodeScalar != i2) {
                throw new UnexpectedEofException();
            }
            if (IonBinary.debugValidation) {
                _validate();
            }
        }

        public void appendToLongValue(CharSequence charSequence, boolean z2) throws IOException {
            if (IonBinary.debugValidation) {
                _validate();
            }
            int length = charSequence.length();
            int i2 = 0;
            while (i2 < length) {
                int iCharAt = charSequence.charAt(i2);
                if (!z2) {
                    int i3 = this._pending_high_surrogate;
                    if (i3 == 0) {
                        int i4 = iCharAt & _Private_IonConstants.surrogate_mask;
                        if (i4 == 55296) {
                            i2++;
                            if (i2 >= length) {
                                this._pending_high_surrogate = iCharAt;
                                break;
                            }
                            char cCharAt = charSequence.charAt(i2);
                            if ((cCharAt & _Private_IonConstants.surrogate_mask) != 56320) {
                                throw new IonException("unmatched high surrogate character encountered, invalid utf-16");
                            }
                            iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                        } else if (i4 == 56320) {
                            throw new IonException("unmatched low surrogate character encountered, invalid utf-16");
                        }
                    } else {
                        if ((iCharAt & _Private_IonConstants.surrogate_mask) != 56320) {
                            throw new IonException("unmatched high surrogate character encountered, invalid utf-16");
                        }
                        iCharAt = _Private_IonConstants.makeUnicodeScalar(i3, iCharAt);
                        this._pending_high_surrogate = 0;
                    }
                    writeUnicodeScalarAsUTF8(iCharAt);
                } else {
                    if (iCharAt > 255) {
                        throw new IonException("escaped character value too large in clob (0 to 255 only)");
                    }
                    write((byte) (iCharAt & 255));
                }
                i2++;
            }
            if (IonBinary.debugValidation) {
                _validate();
            }
        }

        public final boolean isLongTerminator(int i2, PushbackReader pushbackReader) throws IOException {
            int i3 = pushbackReader.read();
            if (i3 != i2) {
                pushbackReader.unread(i3);
                return false;
            }
            int i4 = pushbackReader.read();
            if (i4 == i2) {
                return true;
            }
            pushbackReader.unread(i4);
            pushbackReader.unread(i2);
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0036  */
        /* JADX WARN: Code duplicated, block: B:16:0x0039  */
        public void patchLongHeader(int i2, int i3) throws IOException {
            int iPosition = position();
            if (IonBinary.debugValidation) {
                _validate();
            }
            PositionMarker positionMarkerPopPosition = popPosition();
            lhNode lhnode = (lhNode) positionMarkerPopPosition.getUserData();
            int position = iPosition - positionMarkerPopPosition.getPosition();
            if (i3 == -1) {
                i3 = lhnode._lownibble;
            }
            int i4 = position - 1;
            long j2 = i4;
            int iLenVarUInt = IonBinary.lenVarUInt(j2);
            if (lhnode._length_follows) {
                if (i3 != 1) {
                    if (i4 < 14) {
                        i3 = i4;
                        iLenVarUInt = 0;
                    } else {
                        i3 = 14;
                    }
                }
            } else if (i4 < 14) {
                i3 = i4;
                iLenVarUInt = 0;
            } else {
                i3 = 14;
            }
            setPosition(positionMarkerPopPosition.getPosition());
            if (iLenVarUInt > 0) {
                insert(iLenVarUInt);
            }
            writeByte(_Private_IonConstants.makeTypeDescriptor(i2, i3));
            if (iLenVarUInt > 0) {
                writeVarUIntValue(j2, true);
            }
            if (iLenVarUInt < 0) {
                remove(-iLenVarUInt);
            }
            setPosition(iPosition + iLenVarUInt);
            if (IonBinary.debugValidation) {
                _validate();
            }
        }

        public PositionMarker popPosition() {
            if (this._pending_high_surrogate != 0) {
                throw new IonException("unmatched high surrogate encountered in input, illegal utf-16 character sequence");
            }
            PositionMarker positionMarkerPop = this._pos_stack.pop();
            this._pending_high_surrogate = this._pending_high_surrogate_stack.pop().intValue();
            return positionMarkerPop;
        }

        public void pushLongHeader(int i2, int i3, boolean z2) {
            pushPosition(new lhNode(i2, i3, z2));
        }

        public void pushPosition(Object obj) {
            PositionMarker positionMarker = new PositionMarker(position(), obj);
            if (this._pos_stack == null) {
                this._pos_stack = new Stack<>();
                this._pending_high_surrogate_stack = new Stack<>();
            }
            this._pos_stack.push(positionMarker);
            this._pending_high_surrogate_stack.push(Integer.valueOf(this._pending_high_surrogate));
            this._pending_high_surrogate = 0;
        }

        public void startLongWrite(int i2) throws IOException {
            if (IonBinary.debugValidation) {
                _validate();
            }
            pushLongHeader(i2, 0, false);
            writeCommonHeader(i2, 0);
            if (IonBinary.debugValidation) {
                _validate();
            }
        }

        public void throwException(String str) {
            throw new BlockedBuffer.BlockedBufferException(str);
        }

        public void throwUTF8Exception() {
            throwException("Invalid UTF-8 character encounter in a string at pos " + position());
        }

        public int writeAnnotations(ArrayList<Integer> arrayList) throws IOException {
            int iPosition = position();
            Iterator<Integer> it = arrayList.iterator();
            int iLenVarUInt = 0;
            while (it.hasNext()) {
                iLenVarUInt += IonBinary.lenVarUInt(it.next().intValue());
            }
            writeVarUIntValue(iLenVarUInt, true);
            Iterator<Integer> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                writeVarUIntValue(it2.next().intValue(), true);
            }
            return position() - iPosition;
        }

        public int writeAnnotations(SymbolToken[] symbolTokenArr, SymbolTable symbolTable) throws IOException {
            int iPosition = position();
            int iLenVarUInt = 0;
            for (SymbolToken symbolToken : symbolTokenArr) {
                iLenVarUInt += IonBinary.lenVarUInt(symbolToken.getSid());
            }
            writeVarUIntValue(iLenVarUInt, true);
            for (SymbolToken symbolToken2 : symbolTokenArr) {
                writeVarUIntValue(symbolToken2.getSid(), true);
            }
            return position() - iPosition;
        }

        public int writeByte(byte b2) throws IOException {
            write(b2);
            return 1;
        }

        public int writeByte(int i2) throws IOException {
            write(i2);
            return 1;
        }

        public int writeByte(_Private_IonConstants.HighNibble highNibble, int i2) throws IOException {
            if (i2 < 0) {
                throw new IonException("negative token length encountered");
            }
            if (i2 > 13) {
                i2 = 14;
            }
            write(_Private_IonConstants.makeTypeDescriptor(highNibble.value(), i2));
            return 1;
        }

        public int writeCommonHeader(int i2, int i3) throws IOException {
            if (i3 < 14) {
                return writeByte(_Private_IonConstants.makeTypeDescriptor(i2, i3));
            }
            return writeVarUIntValue(i3, false) + writeByte(_Private_IonConstants.makeTypeDescriptor(i2, 14));
        }

        public int writeDecimalContent(BigDecimal bigDecimal) throws IOException {
            byte[] byteArray;
            if (bigDecimal == null || IonBinary.isNibbleZero(bigDecimal)) {
                return 0;
            }
            int iWriteVarIntValue = writeVarIntValue(-bigDecimal.scale(), true);
            BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
            int iSignum = bigIntegerUnscaledValue.signum();
            if (iSignum == -1) {
                byteArray = bigIntegerUnscaledValue.negate().toByteArray();
                byteArray[0] = (byte) (byteArray[0] | 128);
            } else if (iSignum == 0) {
                byteArray = Decimal.isNegativeZero(bigDecimal) ? negativeZeroBitArray : positiveZeroBitArray;
            } else {
                if (iSignum != 1) {
                    throw new IllegalStateException("mantissa signum out of range");
                }
                byteArray = bigIntegerUnscaledValue.toByteArray();
            }
            write(byteArray, 0, byteArray.length);
            return iWriteVarIntValue + byteArray.length;
        }

        public int writeDecimalWithTD(BigDecimal bigDecimal) throws IOException {
            int iWriteByte;
            if (bigDecimal == null) {
                return writeByte(IonBinary.NULL_DECIMAL_TYPEDESC);
            }
            if (IonBinary.isNibbleZero(bigDecimal)) {
                return writeByte(IonBinary.ZERO_DECIMAL_TYPEDESC);
            }
            int iLenIonDecimal = IonBinary.lenIonDecimal(bigDecimal);
            if (iLenIonDecimal < 14) {
                iWriteByte = writeByte(_Private_IonConstants.makeTypeDescriptor(5, iLenIonDecimal));
            } else {
                int iWriteByte2 = writeByte(_Private_IonConstants.makeTypeDescriptor(5, 14));
                writeVarIntValue(iLenIonDecimal, false);
                iWriteByte = iWriteByte2;
            }
            return writeDecimalContent(bigDecimal) + iWriteByte;
        }

        public int writeFloatValue(double d2) throws IOException {
            if (Double.valueOf(d2).equals(IonBinary.DOUBLE_POS_ZERO)) {
                return 0;
            }
            return writeUIntValue(Double.doubleToRawLongBits(d2), 8);
        }

        public int writeIntValue(long j2) throws IOException {
            int length = this.numberBuffer.length;
            boolean z2 = j2 < 0;
            if (z2) {
                j2 = -j2;
            }
            while (j2 > 0) {
                length--;
                this.numberBuffer[length] = (byte) (255 & j2);
                j2 >>>= 8;
            }
            byte[] bArr = this.numberBuffer;
            if ((bArr[length] & 128) == 64) {
                length--;
                bArr[length] = 0;
            }
            if (z2) {
                bArr[length] = (byte) (bArr[length] | 128);
            }
            int length2 = bArr.length - length;
            write(bArr, length, length2);
            return length2;
        }

        public int writeNullWithTD(_Private_IonConstants.HighNibble highNibble) throws IOException {
            writeByte(highNibble, 15);
            return 1;
        }

        public int writeStringData(String str) throws IOException {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < str.length()) {
                int iCharAt = str.charAt(i2);
                if (i3 > 124) {
                    write(this.stringBuffer, 0, i3);
                    i3 = 0;
                }
                if (iCharAt < 128) {
                    this.stringBuffer[i3] = (byte) iCharAt;
                    i4++;
                    i3++;
                } else {
                    if (iCharAt >= 55296 && iCharAt <= 57343) {
                        if (_Private_IonConstants.isHighSurrogate(iCharAt)) {
                            i2++;
                            if (i2 >= str.length()) {
                                throw new IllegalArgumentException("invalid string, unpaired high surrogate character");
                            }
                            char cCharAt = str.charAt(i2);
                            if (!_Private_IonConstants.isLowSurrogate(cCharAt)) {
                                throw new IllegalArgumentException("invalid string, unpaired high surrogate character");
                            }
                            iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                        } else if (_Private_IonConstants.isLowSurrogate(iCharAt)) {
                            throw new IllegalArgumentException("invalid string, unpaired low surrogate character");
                        }
                    }
                    int i_writeUnicodeScalarToByteBuffer = _writeUnicodeScalarToByteBuffer(iCharAt, this.stringBuffer, i3);
                    i3 += i_writeUnicodeScalarToByteBuffer;
                    i4 += i_writeUnicodeScalarToByteBuffer;
                }
                i2++;
            }
            if (i3 > 0) {
                write(this.stringBuffer, 0, i3);
            }
            return i4;
        }

        public int writeStringWithTD(String str) throws IOException {
            int iLenIonString = IonBinary.lenIonString(str);
            if (iLenIonString < 0) {
                throwUTF8Exception();
            }
            int iWriteCommonHeader = writeCommonHeader(8, iLenIonString) + iLenIonString;
            writeStringData(str);
            return iWriteCommonHeader;
        }

        public void writeStubStructHeader(int i2, int i3) throws IOException {
            writeByte(_Private_IonConstants.makeTypeDescriptor(i2, i3));
        }

        public int writeSymbolWithTD(int i2) throws IOException {
            long j2 = i2;
            int iLenUInt = IonBinary.lenUInt(j2);
            return writeUIntValue(j2, iLenUInt) + writeCommonHeader(7, iLenUInt);
        }

        public int writeTimestamp(Timestamp timestamp) throws IOException {
            int iWriteVarIntValue;
            if (timestamp == null) {
                return 0;
            }
            Timestamp.Precision precision = timestamp.getPrecision();
            Integer localOffset = timestamp.getLocalOffset();
            if (localOffset == null) {
                write(-64);
                iWriteVarIntValue = 1;
            } else {
                iWriteVarIntValue = writeVarIntValue(localOffset.intValue(), true);
            }
            if (precision.includes(Timestamp.Precision.YEAR)) {
                iWriteVarIntValue += writeVarUIntValue(timestamp.getZYear(), true);
            }
            if (precision.includes(Timestamp.Precision.MONTH)) {
                iWriteVarIntValue += writeVarUIntValue(timestamp.getZMonth(), true);
            }
            if (precision.includes(Timestamp.Precision.DAY)) {
                iWriteVarIntValue += writeVarUIntValue(timestamp.getZDay(), true);
            }
            if (precision.includes(Timestamp.Precision.MINUTE)) {
                iWriteVarIntValue = writeVarUIntValue(timestamp.getZMinute(), true) + writeVarUIntValue(timestamp.getZHour(), true) + iWriteVarIntValue;
            }
            if (!precision.includes(Timestamp.Precision.SECOND)) {
                return iWriteVarIntValue;
            }
            int iWriteVarUIntValue = writeVarUIntValue(timestamp.getZSecond(), true) + iWriteVarIntValue;
            BigDecimal zFractionalSecond = timestamp.getZFractionalSecond();
            return zFractionalSecond != null ? writeDecimalContent(zFractionalSecond) + iWriteVarUIntValue : iWriteVarUIntValue;
        }

        public int writeTimestampWithTD(Timestamp timestamp) throws IOException {
            if (timestamp == null) {
                return writeCommonHeader(6, 15);
            }
            return writeTimestamp(timestamp) + writeCommonHeader(6, IonBinary.lenIonTimestamp(timestamp));
        }

        public int writeUIntValue(long j2) throws IOException {
            int length = this.numberBuffer.length;
            while (j2 != 0) {
                length--;
                this.numberBuffer[length] = (byte) (255 & j2);
                j2 >>>= 8;
            }
            byte[] bArr = this.numberBuffer;
            int length2 = bArr.length - length;
            write(bArr, length, length2);
            return length2;
        }

        public int writeUIntValue(long j2, int i2) throws IOException {
            int length = this.numberBuffer.length;
            for (int i3 = 0; i3 < i2; i3++) {
                length--;
                this.numberBuffer[length] = (byte) (255 & j2);
                j2 >>>= 8;
            }
            write(this.numberBuffer, length, i2);
            return i2;
        }

        public int writeUIntValue(BigInteger bigInteger, int i2) throws IOException {
            int iSignum = bigInteger.signum();
            if (iSignum != 0) {
                if (iSignum < 0) {
                    throw new IllegalArgumentException("value must be greater than or equal to 0");
                }
                if (bigInteger.compareTo(IonBinary.MAX_LONG_VALUE) == -1) {
                    writeUIntValue(bigInteger.longValue(), i2);
                } else {
                    byte[] byteArray = bigInteger.toByteArray();
                    int i3 = 0;
                    while (i3 < byteArray.length && byteArray[i3] == 0) {
                        i3++;
                    }
                    write(byteArray, i3, byteArray.length - i3);
                }
            }
            return i2;
        }

        public int writeUnicodeScalarAsUTF8(int i2) throws IOException {
            if (i2 >= 128) {
                int i_writeUnicodeScalarToByteBuffer = _writeUnicodeScalarToByteBuffer(i2, this.singleCodepointUtf8Buffer, 0);
                write(this.singleCodepointUtf8Buffer, 0, i_writeUnicodeScalarToByteBuffer);
                return i_writeUnicodeScalarToByteBuffer;
            }
            start_write();
            _write((byte) (i2 & 255));
            end_write();
            return 1;
        }

        public int writeVarIntValue(long j2, boolean z2) throws IOException {
            if (j2 == 0) {
                if (!z2) {
                    return 0;
                }
                write(WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT);
                return 1;
            }
            int length = this.numberBuffer.length;
            boolean z3 = j2 < 0;
            if (z3) {
                j2 = -j2;
            }
            while (j2 > 0) {
                length--;
                this.numberBuffer[length] = (byte) (127 & j2);
                j2 >>>= 7;
            }
            byte[] bArr = this.numberBuffer;
            int length2 = bArr.length - 1;
            bArr[length2] = (byte) (bArr[length2] | 128);
            if ((bArr[length] & 64) == 64) {
                length--;
                bArr[length] = 0;
            }
            if (z3) {
                bArr[length] = (byte) (bArr[length] | 64);
            }
            int length3 = bArr.length - length;
            write(bArr, length, length3);
            return length3;
        }

        public int writeVarUIntValue(long j2, boolean z2) throws IOException {
            if (j2 == 0) {
                if (!z2) {
                    return 0;
                }
                write(WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT);
                return 1;
            }
            int length = this.numberBuffer.length;
            while (j2 > 0) {
                length--;
                this.numberBuffer[length] = (byte) (127 & j2);
                j2 >>>= 7;
            }
            byte[] bArr = this.numberBuffer;
            int length2 = bArr.length - 1;
            bArr[length2] = (byte) (bArr[length2] | 128);
            int length3 = bArr.length - length;
            write(bArr, length, length3);
            return length3;
        }
    }

    private IonBinary() {
    }

    public static boolean isNibbleZero(BigDecimal bigDecimal) {
        return !Decimal.isNegativeZero(bigDecimal) && bigDecimal.signum() == 0 && bigDecimal.scale() == 0;
    }

    public static int lenAnnotationListWithLen(ArrayList<Integer> arrayList) {
        Iterator<Integer> it = arrayList.iterator();
        int iLenVarUInt = 0;
        while (it.hasNext()) {
            iLenVarUInt += lenVarUInt(it.next().intValue());
        }
        return iLenVarUInt + lenVarUInt(iLenVarUInt);
    }

    public static int lenAnnotationListWithLen(String[] strArr, SymbolTable symbolTable) {
        if (strArr == null) {
            return 0;
        }
        int iLenVarUInt = 0;
        for (String str : strArr) {
            iLenVarUInt += lenVarUInt(symbolTable.findSymbol(str));
        }
        return iLenVarUInt + lenVarUInt(iLenVarUInt);
    }

    public static int lenInt(long j2) {
        if (j2 != 0) {
            return 0;
        }
        if (j2 < 0) {
            j2 = -j2;
        }
        if (j2 < 128) {
            return 1;
        }
        if (j2 < PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
            return 2;
        }
        if (j2 < 8388608) {
            return 3;
        }
        if (j2 < 2147483648L) {
            return 4;
        }
        if (j2 < 549755813888L) {
            return 5;
        }
        if (j2 < 140737488355328L) {
            return 6;
        }
        if (j2 < 36028797018963968L) {
            return 7;
        }
        return j2 == Long.MIN_VALUE ? 9 : 8;
    }

    public static int lenInt(BigInteger bigInteger, boolean z2) {
        int iBitLength = bigInteger.abs().bitLength();
        int iSignum = bigInteger.signum();
        if (iSignum != -1) {
            if (iSignum == 0) {
                return z2 ? 1 : 0;
            }
            if (iSignum != 1) {
                return 0;
            }
        }
        return (iBitLength / 8) + 1;
    }

    public static int lenIonBlobWithTypeDesc(byte[] bArr) {
        int iLenLenFieldWithOptionalNibble;
        if (bArr != null) {
            int length = bArr.length;
            iLenLenFieldWithOptionalNibble = length + lenLenFieldWithOptionalNibble(length);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenIonBooleanWithTypeDesc(Boolean bool) {
        return 1;
    }

    public static int lenIonClobWithTypeDesc(String str) {
        return lenIonStringWithTypeDesc(str);
    }

    public static int lenIonDecimal(BigDecimal bigDecimal) {
        if (bigDecimal == null || isNibbleZero(bigDecimal)) {
            return 0;
        }
        int iLenInt = lenInt(bigDecimal.unscaledValue(), Decimal.isNegativeZero(bigDecimal));
        int iLenVarInt = lenVarInt(bigDecimal.scale());
        if (iLenVarInt == 0) {
            iLenVarInt = 1;
        }
        return iLenVarInt + iLenInt;
    }

    public static int lenIonDecimalWithTypeDesc(BigDecimal bigDecimal) {
        int iLenLenFieldWithOptionalNibble;
        if (bigDecimal != null) {
            int iLenIonDecimal = lenIonDecimal(bigDecimal);
            iLenLenFieldWithOptionalNibble = iLenIonDecimal + lenLenFieldWithOptionalNibble(iLenIonDecimal);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenIonFloat(double d2) {
        return Double.valueOf(d2).equals(DOUBLE_POS_ZERO) ? 0 : 8;
    }

    public static int lenIonFloatWithTypeDesc(Double d2) {
        int iLenLenFieldWithOptionalNibble;
        if (d2 != null) {
            int iLenIonFloat = lenIonFloat(d2.doubleValue());
            iLenLenFieldWithOptionalNibble = iLenIonFloat + lenLenFieldWithOptionalNibble(iLenIonFloat);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenIonInt(long j2) {
        if (j2 < 0) {
            if (j2 == Long.MIN_VALUE) {
                return 8;
            }
            return lenUInt(-j2);
        }
        if (j2 > 0) {
            return lenUInt(j2);
        }
        return 0;
    }

    public static int lenIonInt(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            bigInteger = bigInteger.negate();
        }
        return lenUInt(bigInteger);
    }

    public static int lenIonIntWithTypeDesc(Long l2) {
        int iLenLenFieldWithOptionalNibble;
        if (l2 != null) {
            int iLenIonInt = lenIonInt(l2.longValue());
            iLenLenFieldWithOptionalNibble = iLenIonInt + lenLenFieldWithOptionalNibble(iLenIonInt);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenIonNullWithTypeDesc() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[PHI: r0
      0x0013: PHI (r0v12 int) = (r0v1 int), (r0v2 int) binds: [B:9:0x0011, B:31:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    public static int lenIonString(String str) {
        int i2 = 0;
        if (str == null) {
            return 0;
        }
        int i3 = 0;
        while (i2 < str.length()) {
            int iCharAt = str.charAt(i2);
            if (iCharAt >= 128) {
                if (iCharAt >= 55296 && iCharAt <= 57343) {
                    if (_Private_IonConstants.isHighSurrogate(iCharAt)) {
                        int i4 = i2 + 1;
                        if (i4 >= str.length()) {
                            throw new IllegalArgumentException("Text ends with unmatched UTF-16 surrogate " + IonTextUtils.printCodePointAsString(iCharAt));
                        }
                        char cCharAt = str.charAt(i4);
                        if (!_Private_IonConstants.isLowSurrogate(cCharAt)) {
                            throw new IllegalArgumentException("Text contains unmatched UTF-16 high surrogate " + IonTextUtils.printCodePointAsString(iCharAt) + " at index " + i2);
                        }
                        iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                        i2 = i4;
                    } else if (_Private_IonConstants.isLowSurrogate(iCharAt)) {
                        throw new IllegalArgumentException("Text contains unmatched UTF-16 low surrogate " + IonTextUtils.printCodePointAsString(iCharAt) + " at index " + i2);
                    }
                }
                if (iCharAt < 128) {
                    i3++;
                } else if (iCharAt < 2048) {
                    i3 += 2;
                } else if (iCharAt < 65536) {
                    i3 += 3;
                } else {
                    if (iCharAt > 1114111) {
                        throw new IllegalArgumentException("invalid string, illegal Unicode scalar (character) encountered");
                    }
                    i3 += 4;
                }
            } else {
                i3++;
            }
            i2++;
        }
        return i3;
    }

    public static int lenIonStringWithTypeDesc(String str) {
        int iLenLenFieldWithOptionalNibble;
        if (str != null) {
            int iLenIonString = lenIonString(str);
            if (iLenIonString < 0) {
                return -1;
            }
            iLenLenFieldWithOptionalNibble = iLenIonString + lenLenFieldWithOptionalNibble(iLenIonString);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenIonTimestamp(Timestamp timestamp) {
        int iLenVarUInt = 0;
        if (timestamp == null) {
            return 0;
        }
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$Timestamp$Precision[timestamp.getPrecision().ordinal()]) {
            case 1:
            case 2:
                BigDecimal fractionalSecond = timestamp.getFractionalSecond();
                iLenVarUInt = (fractionalSecond != null ? lenIonDecimal(fractionalSecond) : 0) + 1;
            case 3:
                iLenVarUInt += 2;
            case 4:
                iLenVarUInt++;
            case 5:
                iLenVarUInt++;
            case 6:
                iLenVarUInt += lenVarUInt(timestamp.getZYear());
                break;
        }
        Integer localOffset = timestamp.getLocalOffset();
        if (localOffset != null && localOffset.intValue() != 0) {
            return iLenVarUInt + lenVarInt(localOffset.longValue());
        }
        return iLenVarUInt + 1;
    }

    public static int lenIonTimestampWithTypeDesc(Timestamp timestamp) {
        int iLenLenFieldWithOptionalNibble;
        if (timestamp != null) {
            int iLenIonTimestamp = lenIonTimestamp(timestamp);
            iLenLenFieldWithOptionalNibble = iLenIonTimestamp + lenLenFieldWithOptionalNibble(iLenIonTimestamp);
        } else {
            iLenLenFieldWithOptionalNibble = 0;
        }
        return iLenLenFieldWithOptionalNibble + 1;
    }

    public static int lenLenFieldWithOptionalNibble(int i2) {
        if (i2 < 14) {
            return 0;
        }
        return lenVarUInt(i2);
    }

    public static int lenTypeDescWithAppropriateLenField(int i2, int i3) {
        switch (i2) {
            case 0:
            case 1:
                return 1;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                if (i3 < 14) {
                    return 1;
                }
                return lenVarUInt(i3) + 1;
            default:
                throw new IonException("invalid type");
        }
    }

    public static int lenUInt(long j2) {
        if (j2 == 0) {
            return 0;
        }
        if (j2 < 0) {
            throw new BlockedBuffer.BlockedBufferException("fatal signed long where unsigned was promised");
        }
        if (j2 < 256) {
            return 1;
        }
        if (j2 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            return 2;
        }
        if (j2 < CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
            return 3;
        }
        if (j2 < 4294967296L) {
            return 4;
        }
        if (j2 < Counter.Bit64.MAX_INCREMENT) {
            return 5;
        }
        if (j2 < 281474976710656L) {
            return 6;
        }
        return j2 < 72057594037927936L ? 7 : 8;
    }

    public static int lenUInt(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            throw new IllegalArgumentException("lenUInt expects a non-negative a value");
        }
        int iBitLength = bigInteger.bitLength();
        int i2 = iBitLength >> 3;
        return (iBitLength & 7) != 0 ? i2 + 1 : i2;
    }

    public static int lenVarInt(long j2) {
        if (j2 == 0) {
            return 0;
        }
        if (j2 < 0) {
            j2 = -j2;
        }
        if (j2 < 64) {
            return 1;
        }
        if (j2 < PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
            return 2;
        }
        if (j2 < 1048576) {
            return 3;
        }
        if (j2 < 134217728) {
            return 4;
        }
        if (j2 < 17179869184L) {
            return 5;
        }
        if (j2 < 2199023255552L) {
            return 6;
        }
        if (j2 < 281474976710656L) {
            return 7;
        }
        if (j2 < 36028797018963968L) {
            return 8;
        }
        return j2 < 4611686018427387904L ? 9 : 10;
    }

    public static int lenVarUInt(long j2) {
        if (j2 < 128) {
            return 1;
        }
        if (j2 < 16384) {
            return 2;
        }
        if (j2 < 2097152) {
            return 3;
        }
        if (j2 < 268435456) {
            return 4;
        }
        if (j2 < 34359738368L) {
            return 5;
        }
        if (j2 < 4398046511104L) {
            return 6;
        }
        if (j2 < 562949953421312L) {
            return 7;
        }
        if (j2 < 72057594037927936L) {
            return 8;
        }
        return j2 < Long.MIN_VALUE ? 9 : 10;
    }

    public static final int makeUTF8IntFromScalar(int i2) throws IOException {
        if (i2 < 128) {
            return i2 & 255;
        }
        if (i2 < 2048) {
            return ((((i2 & 63) | 128) & 255) << 8) | (((i2 >> 6) | 192) & 255);
        }
        if (i2 < 65536) {
            if (i2 > 55295 && i2 < 57344) {
                throwUTF8Exception();
            }
            return ((((i2 & 63) | 128) & 255) << 16) | (((i2 >> 12) | 224) & 255) | (((((i2 >> 6) & 63) | 128) & 255) << 8);
        }
        if (i2 <= 1114111) {
            return ((((i2 & 63) | 128) & 255) << 24) | (((i2 >> 18) | 240) & 255) | (((((i2 >> 12) & 63) | 128) & 255) << 8) | (((((i2 >> 6) & 63) | 128) & 255) << 16);
        }
        throwUTF8Exception();
        return 0;
    }

    public static void readAll(InputStream inputStream, byte[] bArr, int i2, int i3) throws IOException {
        while (i3 > 0) {
            int i4 = inputStream.read(bArr, i2, i3);
            if (i4 <= 0) {
                if (inputStream instanceof Reader) {
                    ((Reader) inputStream).throwUnexpectedEOFException();
                }
                throw new IonException("Unexpected EOF");
            }
            i3 -= i4;
            i2 += i4;
        }
    }

    public static void throwUTF8Exception() throws IOException {
        throw new IOException("Invalid UTF-8 character encountered");
    }

    public static BigInteger unsignedLongToBigInteger(int i2, long j2) {
        return new BigInteger(i2, new byte[]{(byte) ((j2 >> 56) & 255), (byte) ((j2 >> 48) & 255), (byte) ((j2 >> 40) & 255), (byte) ((j2 >> 32) & 255), (byte) ((j2 >> 24) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 8) & 255), (byte) (j2 & 255)});
    }

    public static void verifyBinaryVersionMarker(Reader reader) throws IonException {
        try {
            int iPosition = reader.position();
            int i2 = _Private_IonConstants.BINARY_VERSION_MARKER_SIZE;
            byte[] bArr = new byte[i2];
            int fully = _Private_Utils.readFully(reader, bArr);
            if (fully < i2) {
                throw new IonException("Binary data is too short: at least " + i2 + " bytes are required, but only " + fully + " were found.");
            }
            if (IonStreamUtils.isIonBinary(bArr)) {
                reader.setPosition(iPosition);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Binary data has unrecognized header");
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = bArr[i3] & 255;
                sb.append(" 0x");
                sb.append(Integer.toHexString(i4).toUpperCase());
            }
            throw new IonException(sb.toString());
        } catch (IOException e2) {
            throw new IonException(e2);
        }
    }

    public static int writeIonInt(OutputStream outputStream, long j2, int i2) throws IOException {
        if (j2 == 0) {
            return i2;
        }
        if (j2 < 0) {
            j2 = -j2;
        }
        switch (i2) {
            case 8:
                outputStream.write((byte) ((j2 >> 56) & 255));
            case 7:
                outputStream.write((byte) ((j2 >> 48) & 255));
            case 6:
                outputStream.write((byte) ((j2 >> 40) & 255));
            case 5:
                outputStream.write((byte) ((j2 >> 32) & 255));
            case 4:
                outputStream.write((byte) ((j2 >> 24) & 255));
            case 3:
                outputStream.write((byte) ((j2 >> 16) & 255));
            case 2:
                outputStream.write((byte) ((j2 >> 8) & 255));
            case 1:
                outputStream.write((byte) (j2 & 255));
                break;
        }
        return i2;
    }

    public static int writeString(OutputStream outputStream, String str) throws IOException {
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int iCharAt = str.charAt(i2);
            if (iCharAt < 128) {
                outputStream.write((byte) iCharAt);
                i3++;
            } else {
                if (iCharAt >= 55296 && iCharAt <= 57343) {
                    if (_Private_IonConstants.isHighSurrogate(iCharAt)) {
                        i2++;
                        if (i2 >= str.length()) {
                            throw new IllegalArgumentException("invalid string, unpaired high surrogate character");
                        }
                        char cCharAt = str.charAt(i2);
                        if (!_Private_IonConstants.isLowSurrogate(cCharAt)) {
                            throw new IllegalArgumentException("invalid string, unpaired high surrogate character");
                        }
                        iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                    } else if (_Private_IonConstants.isLowSurrogate(iCharAt)) {
                        throw new IllegalArgumentException("invalid string, unpaired low surrogate character");
                    }
                }
                int iMakeUTF8IntFromScalar = makeUTF8IntFromScalar(iCharAt);
                while ((iMakeUTF8IntFromScalar & (-256)) != 0) {
                    outputStream.write((byte) (iMakeUTF8IntFromScalar & 255));
                    iMakeUTF8IntFromScalar >>>= 8;
                    i3++;
                }
            }
            i2++;
        }
        return i3;
    }

    public static int writeTypeDescWithLength(OutputStream outputStream, int i2, int i3) throws IOException {
        int i4 = (i2 & 15) << 4;
        if (i3 < 14) {
            outputStream.write((byte) ((i4 | (i3 & 15)) & 255));
            return 1;
        }
        outputStream.write((byte) ((i4 | 14) & 255));
        long j2 = i3;
        return writeVarUInt(outputStream, j2, lenVarUInt(j2), true) + 1;
    }

    public static int writeTypeDescWithLength(OutputStream outputStream, int i2, int i3, int i4) throws IOException {
        int i5 = (i2 & 15) << 4;
        if (i4 >= 14) {
            outputStream.write((byte) ((i5 | 14) & 255));
            return writeVarUInt(outputStream, i4, i3, true) + 1;
        }
        outputStream.write((byte) ((i5 | (i4 & 15)) & 255));
        return 1;
    }

    public static int writeVarUInt(OutputStream outputStream, long j2) throws IOException {
        int iLenVarUInt = lenVarUInt(j2);
        writeVarUInt(outputStream, j2, iLenVarUInt, false);
        return iLenVarUInt;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int writeVarUInt(OutputStream outputStream, long j2, int i2, boolean z2) throws IOException {
        switch (i2 - 1) {
            case -1:
                if (z2) {
                    outputStream.write(WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT);
                }
                break;
            case 0:
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 1:
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 2:
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 3:
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 4:
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 5:
                outputStream.write((byte) ((j2 >> 35) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 6:
                outputStream.write((byte) ((j2 >> 42) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 35) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 7:
                outputStream.write((byte) ((j2 >> 49) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 42) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 35) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 8:
                outputStream.write((byte) ((j2 >> 56) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 49) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 42) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 35) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
            case 9:
                outputStream.write((byte) ((j2 >> 63) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 56) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 49) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 42) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 35) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 28) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 21) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 14) & ((long) 127)));
                outputStream.write((byte) ((j2 >> 7) & ((long) 127)));
                outputStream.write((byte) ((j2 & ((long) 127)) | 128));
                break;
        }
        return i2;
    }
}
