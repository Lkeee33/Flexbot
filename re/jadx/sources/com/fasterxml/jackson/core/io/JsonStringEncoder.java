package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes5.dex */
public final class JsonStringEncoder {
    private static final int INITIAL_BYTE_BUFFER_SIZE = 200;
    private static final int INITIAL_CHAR_BUFFER_SIZE = 120;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    private static final char[] HC = CharTypes.copyHexChars();
    private static final byte[] HB = CharTypes.copyHexBytes();
    private static final JsonStringEncoder instance = new JsonStringEncoder();

    private int _appendByte(int i2, int i3, ByteArrayBuilder byteArrayBuilder, int i4) {
        byteArrayBuilder.setCurrentSegmentLength(i4);
        byteArrayBuilder.append(92);
        if (i3 < 0) {
            byteArrayBuilder.append(117);
            if (i2 > 255) {
                byte[] bArr = HB;
                byteArrayBuilder.append(bArr[i2 >> 12]);
                byteArrayBuilder.append(bArr[(i2 >> 8) & 15]);
                i2 &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byte[] bArr2 = HB;
            byteArrayBuilder.append(bArr2[i2 >> 4]);
            byteArrayBuilder.append(bArr2[i2 & 15]);
        } else {
            byteArrayBuilder.append((byte) i3);
        }
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _appendNamed(int i2, char[] cArr) {
        cArr[1] = (char) i2;
        return 2;
    }

    private int _appendNumeric(int i2, char[] cArr) {
        cArr[1] = AbstractJsonLexerKt.UNICODE_ESC;
        char[] cArr2 = HC;
        cArr[4] = cArr2[i2 >> 4];
        cArr[5] = cArr2[i2 & 15];
        return 6;
    }

    private static int _convert(int i2, int i3) {
        if (i3 >= 56320 && i3 <= 57343) {
            return (i3 - 56320) + ((i2 - 55296) << 10) + 65536;
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i2) + ", second 0x" + Integer.toHexString(i3) + "; illegal combination");
    }

    private static void _illegal(int i2) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(i2));
    }

    private char[] _qbuf() {
        return new char[]{AbstractJsonLexerKt.STRING_ESC, 0, '0', '0', 0, 0};
    }

    public static JsonStringEncoder getInstance() {
        return instance;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 A[SYNTHETIC] */
    public byte[] encodeAsUTF8(String str) {
        int i2;
        int i3;
        int length = str.length();
        int length2 = 200;
        byte[] bArrFinishCurrentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i4 = 0;
        int i5 = 0;
        loop0: while (i4 < length) {
            int i6 = i4 + 1;
            char cCharAt = str.charAt(i4);
            while (cCharAt <= 127) {
                if (i5 >= length2) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i5);
                    }
                    byte[] bArrFinishCurrentSegment2 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment2;
                    length2 = bArrFinishCurrentSegment2.length;
                    i5 = 0;
                }
                int i7 = i5 + 1;
                bArrFinishCurrentSegment[i5] = (byte) cCharAt;
                if (i6 >= length) {
                    i5 = i7;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i6);
                i6++;
                cCharAt = cCharAt2;
                i5 = i7;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i5);
            }
            if (i5 >= length2) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                length2 = bArrFinishCurrentSegment.length;
                i5 = 0;
            }
            if (cCharAt < 2048) {
                i2 = i5 + 1;
                bArrFinishCurrentSegment[i5] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i8 = i5 + 1;
                    bArrFinishCurrentSegment[i5] = (byte) ((cCharAt >> '\f') | 224);
                    if (i8 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i8 = 0;
                    }
                    bArrFinishCurrentSegment[i8] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i2 = i8 + 1;
                } else {
                    if (cCharAt > 56319) {
                        _illegal(cCharAt);
                    }
                    if (i6 >= length) {
                        _illegal(cCharAt);
                    }
                    int i9 = i6 + 1;
                    int i_convert = _convert(cCharAt, str.charAt(i6));
                    if (i_convert > 1114111) {
                        _illegal(i_convert);
                    }
                    int i10 = i5 + 1;
                    bArrFinishCurrentSegment[i5] = (byte) ((i_convert >> 18) | 240);
                    if (i10 >= length2) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        length2 = bArrFinishCurrentSegment.length;
                        i10 = 0;
                    }
                    int i11 = i10 + 1;
                    bArrFinishCurrentSegment[i10] = (byte) (((i_convert >> 12) & 63) | 128);
                    if (i11 >= length2) {
                        byte[] bArrFinishCurrentSegment3 = byteArrayBuilderFromInitial.finishCurrentSegment();
                        bArrFinishCurrentSegment = bArrFinishCurrentSegment3;
                        length2 = bArrFinishCurrentSegment3.length;
                        i11 = 0;
                    }
                    int i12 = i11 + 1;
                    bArrFinishCurrentSegment[i11] = (byte) (((i_convert >> 6) & 63) | 128);
                    i3 = i_convert;
                    i4 = i9;
                    i2 = i12;
                }
                if (i2 >= length2) {
                    byte[] bArrFinishCurrentSegment4 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment4;
                    length2 = bArrFinishCurrentSegment4.length;
                    i2 = 0;
                }
                bArrFinishCurrentSegment[i2] = (byte) ((i3 & 63) | 128);
                i5 = i2 + 1;
            }
            i3 = cCharAt;
            i4 = i6;
            if (i2 >= length2) {
                byte[] bArrFinishCurrentSegment5 = byteArrayBuilderFromInitial.finishCurrentSegment();
                bArrFinishCurrentSegment = bArrFinishCurrentSegment5;
                length2 = bArrFinishCurrentSegment5.length;
                i2 = 0;
            }
            bArrFinishCurrentSegment[i2] = (byte) ((i3 & 63) | 128);
            i5 = i2 + 1;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i5) : byteArrayBuilderFromInitial.completeAndCoalesce(i5);
    }

    public char[] quoteAsString(String str) {
        char[] cArrFinishCurrentSegment = new char[120];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = str.length();
        TextBuffer textBufferFromInitial = null;
        int i2 = 0;
        int i3 = 0;
        char[] cArr_qbuf = null;
        loop0: while (i2 < length2) {
            while (true) {
                char cCharAt = str.charAt(i2);
                if (cCharAt >= length || iArr[cCharAt] == 0) {
                    if (i3 >= cArrFinishCurrentSegment.length) {
                        if (textBufferFromInitial == null) {
                            textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                        }
                        cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                        i3 = 0;
                    }
                    int i4 = i3 + 1;
                    cArrFinishCurrentSegment[i3] = cCharAt;
                    i2++;
                    if (i2 >= length2) {
                        i3 = i4;
                        break loop0;
                    }
                    i3 = i4;
                }
            }
            if (cArr_qbuf == null) {
                cArr_qbuf = _qbuf();
            }
            int i5 = i2 + 1;
            char cCharAt2 = str.charAt(i2);
            int i6 = iArr[cCharAt2];
            int i_appendNumeric = i6 < 0 ? _appendNumeric(cCharAt2, cArr_qbuf) : _appendNamed(i6, cArr_qbuf);
            int i7 = i3 + i_appendNumeric;
            if (i7 > cArrFinishCurrentSegment.length) {
                int length3 = cArrFinishCurrentSegment.length - i3;
                if (length3 > 0) {
                    System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i3, length3);
                }
                if (textBufferFromInitial == null) {
                    textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                }
                cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                int i8 = i_appendNumeric - length3;
                System.arraycopy(cArr_qbuf, length3, cArrFinishCurrentSegment, 0, i8);
                i3 = i8;
            } else {
                System.arraycopy(cArr_qbuf, 0, cArrFinishCurrentSegment, i3, i_appendNumeric);
                i3 = i7;
            }
            i2 = i5;
        }
        if (textBufferFromInitial == null) {
            return Arrays.copyOfRange(cArrFinishCurrentSegment, 0, i3);
        }
        textBufferFromInitial.setCurrentLength(i3);
        return textBufferFromInitial.contentsAsArray();
    }

    public byte[] quoteAsUTF8(String str) {
        int i2;
        int i3;
        int i4;
        int length = str.length();
        byte[] bArrFinishCurrentSegment = new byte[200];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i5 = 0;
        int i_appendByte = 0;
        loop0: while (i5 < length) {
            int[] iArr = CharTypes.get7BitOutputEscapes();
            while (true) {
                char cCharAt = str.charAt(i5);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (i_appendByte >= bArrFinishCurrentSegment.length) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i_appendByte);
                    }
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i_appendByte = 0;
                }
                int i6 = i_appendByte + 1;
                bArrFinishCurrentSegment[i_appendByte] = (byte) cCharAt;
                i5++;
                if (i5 >= length) {
                    i_appendByte = i6;
                    break loop0;
                }
                i_appendByte = i6;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i_appendByte);
            }
            if (i_appendByte >= bArrFinishCurrentSegment.length) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                i_appendByte = 0;
            }
            int i7 = i5 + 1;
            char cCharAt2 = str.charAt(i5);
            if (cCharAt2 <= 127) {
                i_appendByte = _appendByte(cCharAt2, iArr[cCharAt2], byteArrayBuilderFromInitial, i_appendByte);
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.getCurrentSegment();
            } else {
                if (cCharAt2 <= 2047) {
                    i4 = i_appendByte + 1;
                    bArrFinishCurrentSegment[i_appendByte] = (byte) ((cCharAt2 >> 6) | 192);
                    i3 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i8 = i_appendByte + 1;
                        bArrFinishCurrentSegment[i_appendByte] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i8 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i8 = 0;
                        }
                        bArrFinishCurrentSegment[i8] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i2 = i8 + 1;
                        i3 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            _illegal(cCharAt2);
                        }
                        if (i7 >= length) {
                            _illegal(cCharAt2);
                        }
                        int i9 = i5 + 2;
                        int i_convert = _convert(cCharAt2, str.charAt(i7));
                        if (i_convert > 1114111) {
                            _illegal(i_convert);
                        }
                        int i10 = i_appendByte + 1;
                        bArrFinishCurrentSegment[i_appendByte] = (byte) ((i_convert >> 18) | 240);
                        if (i10 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i10 = 0;
                        }
                        int i11 = i10 + 1;
                        bArrFinishCurrentSegment[i10] = (byte) (((i_convert >> 12) & 63) | 128);
                        if (i11 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i11 = 0;
                        }
                        int i12 = i11 + 1;
                        bArrFinishCurrentSegment[i11] = (byte) (((i_convert >> 6) & 63) | 128);
                        i3 = (i_convert & 63) | 128;
                        i2 = i12;
                        i7 = i9;
                    }
                    i4 = i2;
                }
                if (i4 >= bArrFinishCurrentSegment.length) {
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i4 = 0;
                }
                bArrFinishCurrentSegment[i4] = (byte) i3;
                i_appendByte = i4 + 1;
            }
            i5 = i7;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i_appendByte) : byteArrayBuilderFromInitial.completeAndCoalesce(i_appendByte);
    }
}
