package com.amazon.ion.impl;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.core.view.MotionEventCompat;
import com.amazon.ion.IonException;
import com.amazon.ion.util.IonTextUtils;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.ktor.util.date.GMTDateParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.json.parser.JSONParser;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes24.dex */
final class Base64Encoder {
    static final int BUFSIZE = 1024;
    static final int BUFSIZE_BIN = 384;
    static final int BUFSIZE_TEXT = 512;
    private static final EL[] Base64Alphabet;
    static final int[] Base64EncodingCharToInt;
    static final int[] Base64EncodingIntToChar;
    static final char Base64EncodingTerminator;
    static final int[] URLSafe64CharToInt;
    static final int[] URLSafe64IntToChar;
    static final char URLSafe64IntToCharTerminator;

    public static final class BinaryStream extends Reader {
        int _bufEnd;
        int _bufPos;
        char[] _buffer;
        int[] _chartobin;
        int _otherTerminator;
        boolean _ready;
        Reader _source;
        int _state;
        int _terminatingChar;
        int _terminator;

        public BinaryStream(Reader reader, char c2) {
            this(reader, Base64Encoder.URLSafe64CharToInt, Base64Encoder.URLSafe64IntToCharTerminator, c2);
        }

        public BinaryStream(Reader reader, int[] iArr, char c2, char c3) {
            this._source = reader;
            this._chartobin = iArr;
            this._terminator = c2;
            this._otherTerminator = c3;
            this._terminatingChar = -1;
            this._buffer = new char[5];
            this._ready = true;
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000a  */
        private int characterToBinary(int i2) throws IOException {
            int i3;
            if (i2 >= 0) {
                int[] iArr = this._chartobin;
                if (i2 < iArr.length) {
                    i3 = iArr[i2];
                } else {
                    i3 = -1;
                }
            } else {
                i3 = -1;
            }
            if (i3 >= 0) {
                return i3;
            }
            throw new IonException(Transition$$ExternalSyntheticLambda2.m(i2, "invalid base64 character (", CrashDetailKeys.CLOSED_PARENTHESIS));
        }

        private void loadNextBuffer() throws IOException {
            this._bufEnd = 0;
            this._bufPos = 0;
            if (this._state == 1) {
                return;
            }
            int i2 = 0;
            int i3 = -1;
            while (i2 < 4) {
                i3 = this._source.read();
                if (i3 == -1 || i3 == 65535 || i3 == this._terminator || i3 == this._otherTerminator) {
                    this._terminatingChar = i3;
                    break;
                } else if (!IonTextUtils.isWhitespace(i3)) {
                    this._buffer[i2] = (char) characterToBinary(i3);
                    i2++;
                }
            }
            if (i2 != 4) {
                if (i2 == 0 && i3 != this._terminator) {
                    this._state = 1;
                    return;
                }
                int i4 = i2;
                while (i3 == this._terminator) {
                    i4++;
                    i3 = this._source.read();
                }
                if (i4 != 4) {
                    throw new IonException("base64 character count must be divisible by 4, using '=' for padding");
                }
                if (i2 < 1) {
                    throw new IonException("base64 character count must be divisible by 4, but using no more than 3 '=' chars for padding");
                }
                this._terminatingChar = i3;
            }
            char[] cArr = this._buffer;
            int i5 = (cArr[0] << 18) | (cArr[1] << '\f');
            if (i2 < 3) {
                int i6 = this._bufEnd;
                this._bufEnd = i6 + 1;
                cArr[i6] = (char) ((i5 & 16711680) >> 16);
                this._state = 1;
                return;
            }
            int i7 = i5 | (cArr[2] << 6);
            if (i2 < 4) {
                int i8 = this._bufEnd;
                int i9 = i8 + 1;
                this._bufEnd = i9;
                cArr[i8] = (char) ((16711680 & i7) >> 16);
                this._bufEnd = i8 + 2;
                cArr[i9] = (char) ((i7 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                this._state = 1;
                return;
            }
            int i10 = i7 | cArr[3];
            int i11 = this._bufEnd;
            int i12 = i11 + 1;
            this._bufEnd = i12;
            cArr[i11] = (char) ((16711680 & i10) >> 16);
            int i13 = i11 + 2;
            this._bufEnd = i13;
            cArr[i12] = (char) ((i10 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
            this._bufEnd = i11 + 3;
            cArr[i13] = (char) (i10 & 255);
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this._source.close();
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.Reader
        public int read() throws IOException {
            if (!this._ready) {
                throw new IOException(BinaryStream.class.getName().concat(" is not ready"));
            }
            if (this._bufPos >= this._bufEnd) {
                loadNextBuffer();
            }
            int i2 = this._bufPos;
            if (i2 >= this._bufEnd) {
                return -1;
            }
            char[] cArr = this._buffer;
            this._bufPos = i2 + 1;
            return cArr[i2];
        }

        @Override // java.io.Reader
        public int read(char[] cArr) throws IOException {
            int i2;
            int i3 = 0;
            while (i3 < cArr.length && (i2 = read()) != -1) {
                cArr[i3] = (char) i2;
                i3++;
            }
            return i3;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) throws IOException {
            int i4 = 0;
            while (i4 < i3) {
                int i5 = read();
                if (i5 == -1) {
                    break;
                }
                cArr[i2 + i4] = (char) i5;
                i4++;
            }
            return i4;
        }

        public int terminatingChar() {
            return this._terminatingChar;
        }
    }

    public static class EL {
        public char letter;
        public int value;

        public EL(int i2, char c2) {
            this.value = i2;
            this.letter = c2;
        }
    }

    public static final class TextStream extends Reader {
        final int[] _bintochar;
        byte[] _inbuf;
        int _outBufEnd;
        int _outBufPos;
        char[] _outbuf;
        final char _padding;
        boolean _ready;
        final InputStream _source;
        int _state;

        public TextStream(InputStream inputStream) {
            this(inputStream, Base64Encoder.URLSafe64IntToChar, Base64Encoder.URLSafe64IntToCharTerminator);
        }

        public TextStream(InputStream inputStream, int[] iArr, char c2) {
            this._inbuf = new byte[385];
            this._outbuf = new char[512];
            this._source = inputStream;
            this._bintochar = iArr;
            this._padding = c2;
            this._ready = true;
        }

        private void loadNextBuffer() throws IOException {
            int i2 = 0;
            this._outBufEnd = 0;
            this._outBufPos = 0;
            int i3 = this._source.read(this._inbuf, 0, 384);
            if (i3 < 0) {
                this._state = 1;
                return;
            }
            while (i2 < i3) {
                byte[] bArr = this._inbuf;
                int i4 = i2 + 1;
                int i5 = (bArr[i2] & 255) << 16;
                if (i4 >= i3) {
                    char[] cArr = this._outbuf;
                    int i6 = this._outBufEnd;
                    int i7 = i6 + 1;
                    this._outBufEnd = i7;
                    int[] iArr = this._bintochar;
                    cArr[i6] = (char) iArr[(16515072 & i5) >> 18];
                    int i8 = i6 + 2;
                    this._outBufEnd = i8;
                    cArr[i7] = (char) iArr[(i5 & 258048) >> 12];
                    int i9 = i6 + 3;
                    this._outBufEnd = i9;
                    char c2 = this._padding;
                    cArr[i8] = c2;
                    this._outBufEnd = i6 + 4;
                    cArr[i9] = c2;
                    return;
                }
                int i10 = i2 + 2;
                int i11 = ((bArr[i4] & 255) << 8) | i5;
                if (i10 >= i3) {
                    char[] cArr2 = this._outbuf;
                    int i12 = this._outBufEnd;
                    int i13 = i12 + 1;
                    this._outBufEnd = i13;
                    int[] iArr2 = this._bintochar;
                    cArr2[i12] = (char) iArr2[(16515072 & i11) >> 18];
                    int i14 = i12 + 2;
                    this._outBufEnd = i14;
                    cArr2[i13] = (char) iArr2[(258048 & i11) >> 12];
                    int i15 = i12 + 3;
                    this._outBufEnd = i15;
                    cArr2[i14] = (char) iArr2[(i11 & JSONParser.MODE_JSON_SIMPLE) >> 6];
                    this._outBufEnd = i12 + 4;
                    cArr2[i15] = this._padding;
                    return;
                }
                i2 += 3;
                int i16 = (bArr[i10] & 255) | i11;
                char[] cArr3 = this._outbuf;
                int i17 = this._outBufEnd;
                int i18 = i17 + 1;
                this._outBufEnd = i18;
                int[] iArr3 = this._bintochar;
                cArr3[i17] = (char) iArr3[(16515072 & i16) >> 18];
                int i19 = i17 + 2;
                this._outBufEnd = i19;
                cArr3[i18] = (char) iArr3[(258048 & i16) >> 12];
                int i20 = i17 + 3;
                this._outBufEnd = i20;
                cArr3[i19] = (char) iArr3[(i16 & JSONParser.MODE_JSON_SIMPLE) >> 6];
                this._outBufEnd = i17 + 4;
                cArr3[i20] = (char) iArr3[i16 & 63];
            }
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this._ready) {
                this._ready = false;
                this._source.close();
            }
            this._inbuf = null;
            this._outbuf = null;
        }

        @Override // java.io.Reader
        public void mark(int i2) throws IOException {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.Reader
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.Reader
        public int read() throws IOException {
            if (!this._ready) {
                throw new IOException(TextStream.class.getName().concat(" is closed"));
            }
            if (this._state != 0) {
                return -1;
            }
            if (this._outBufPos >= this._outBufEnd) {
                loadNextBuffer();
            }
            int i2 = this._outBufPos;
            if (i2 >= this._outBufEnd) {
                return -1;
            }
            char[] cArr = this._outbuf;
            this._outBufPos = i2 + 1;
            return cArr[i2];
        }

        @Override // java.io.Reader
        public int read(char[] cArr) throws IOException {
            if (!this._ready) {
                throw new IOException(TextStream.class.getName().concat(" is closed"));
            }
            if (this._state != 0) {
                return -1;
            }
            int length = cArr.length;
            while (length > 0) {
                if (this._outBufPos >= this._outBufEnd) {
                    loadNextBuffer();
                }
                int i2 = this._outBufPos;
                int i3 = this._outBufEnd;
                if (i2 >= i3) {
                    break;
                }
                int i4 = i3 - i2;
                if (i4 > length) {
                    i4 = length;
                }
                System.arraycopy(this._outbuf, i2, cArr, 0, i4);
                this._outBufPos += i4;
                length -= i4;
            }
            return 0;
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i2, int i3) throws IOException {
            if (!this._ready) {
                throw new IOException(TextStream.class.getName().concat(" is closed"));
            }
            if (this._state != 0) {
                return -1;
            }
            while (i3 > 0) {
                if (this._outBufPos >= this._outBufEnd) {
                    loadNextBuffer();
                }
                int i4 = this._outBufPos;
                int i5 = this._outBufEnd;
                if (i4 >= i5) {
                    break;
                }
                int i6 = i5 - i4;
                if (i6 > i3) {
                    i6 = i3;
                }
                System.arraycopy(this._outbuf, i4, cArr, i2, i6);
                this._outBufPos += i6;
                i2 += i6;
                i3 -= i6;
            }
            return i2;
        }

        @Override // java.io.Reader
        public boolean ready() throws IOException {
            return this._ready && this._source.available() > 0;
        }

        @Override // java.io.Reader
        public void reset() throws IOException {
            throw new IOException("reset not supported");
        }

        @Override // java.io.Reader
        public long skip(long j2) throws IOException {
            if (!this._ready) {
                throw new IOException(TextStream.class.getName().concat(" is closed"));
            }
            long j3 = 0;
            if (j2 < 0) {
                throw new IllegalArgumentException("error skip only support non-negative a values for n");
            }
            long j4 = j2;
            while (j4 > 0) {
                int i2 = this._outBufEnd - this._outBufPos;
                if (i2 < 1) {
                    loadNextBuffer();
                    i2 = this._outBufEnd - this._outBufPos;
                    if (i2 < 1) {
                        break;
                    }
                    return j2 - j3;
                }
                long j5 = i2;
                if (j5 > j4) {
                    this._outBufPos += (int) j4;
                    return j2 - j3;
                }
                j4 -= j5;
                this._outBufPos += i2;
            }
            j3 = j4;
            return j2 - j3;
        }
    }

    static {
        EL[] elArr = {new EL(-1, '='), new EL(0, 'A'), new EL(17, Matrix.MATRIX_TYPE_RANDOM_REGULAR), new EL(34, 'i'), new EL(51, GMTDateParser.ZONE), new EL(1, 'B'), new EL(18, 'S'), new EL(35, 'j'), new EL(52, '0'), new EL(2, 'C'), new EL(19, 'T'), new EL(36, 'k'), new EL(53, '1'), new EL(3, 'D'), new EL(20, Matrix.MATRIX_TYPE_RANDOM_UT), new EL(37, 'l'), new EL(54, '2'), new EL(4, 'E'), new EL(21, 'V'), new EL(38, GMTDateParser.MINUTES), new EL(55, '3'), new EL(5, 'F'), new EL(22, 'W'), new EL(39, 'n'), new EL(56, '4'), new EL(6, 'G'), new EL(23, 'X'), new EL(40, 'o'), new EL(57, '5'), new EL(7, 'H'), new EL(24, GMTDateParser.YEAR), new EL(41, 'p'), new EL(58, '6'), new EL(8, 'I'), new EL(25, Matrix.MATRIX_TYPE_ZERO), new EL(42, 'q'), new EL(59, '7'), new EL(9, 'J'), new EL(26, 'a'), new EL(43, 'r'), new EL(60, '8'), new EL(10, 'K'), new EL(27, 'b'), new EL(44, GMTDateParser.SECONDS), new EL(61, '9'), new EL(11, Matrix.MATRIX_TYPE_RANDOM_LT), new EL(28, 'c'), new EL(45, 't'), new EL(62, '+'), new EL(12, GMTDateParser.MONTH), new EL(29, GMTDateParser.DAY_OF_MONTH), new EL(46, AbstractJsonLexerKt.UNICODE_ESC), new EL(63, '/'), new EL(13, 'N'), new EL(30, 'e'), new EL(47, 'v'), new EL(14, 'O'), new EL(31, 'f'), new EL(48, 'w'), new EL(15, 'P'), new EL(32, 'g'), new EL(49, 'x'), new EL(16, 'Q'), new EL(33, GMTDateParser.HOURS), new EL(50, 'y')};
        Base64Alphabet = elArr;
        URLSafe64IntToCharTerminator = init64IntToCharTerminator(elArr);
        URLSafe64IntToChar = init64IntToChar(elArr);
        URLSafe64CharToInt = init64CharToInt(elArr);
        Base64EncodingIntToChar = init64IntToChar(elArr);
        Base64EncodingCharToInt = init64CharToInt(elArr);
        Base64EncodingTerminator = init64IntToCharTerminator(elArr);
    }

    private Base64Encoder() {
    }

    private static int[] init64CharToInt(EL[] elArr) {
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = -1;
        }
        for (EL el : elArr) {
            char c2 = el.letter;
            if (c2 > 255) {
                throw new RuntimeException("fatal base 64 encoding static initializer: letter out of bounds");
            }
            int i3 = el.value;
            if (i3 >= 0) {
                iArr[c2] = i3;
            }
        }
        return iArr;
    }

    private static int[] init64IntToChar(EL[] elArr) {
        int[] iArr = new int[64];
        for (EL el : elArr) {
            int i2 = el.value;
            if (i2 != -1) {
                iArr[i2] = el.letter;
            }
        }
        return iArr;
    }

    private static char init64IntToCharTerminator(EL[] elArr) {
        for (EL el : elArr) {
            if (el.value == -1) {
                return el.letter;
            }
        }
        throw new RuntimeException(new IonException("fatal: invalid char map definition - missing terminator"));
    }

    public static final boolean isBase64Character(int i2) {
        return i2 >= 32 && i2 <= 255 && URLSafe64CharToInt[i2] >= 0;
    }
}
