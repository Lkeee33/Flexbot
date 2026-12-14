package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.PDF417ResultMetadata;
import com.withpersona.sdk2.inquiry.nfc.NfcUtils;
import io.ktor.util.date.GMTDateParser;
import java.math.BigInteger;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes15.dex */
public final class DecodedBitStreamParser {
    private static final int AL = 28;
    private static final int AS = 27;
    private static final int BEGIN_MACRO_PDF417_CONTROL_BLOCK = 928;
    private static final int BEGIN_MACRO_PDF417_OPTIONAL_FIELD = 923;
    private static final int BYTE_COMPACTION_MODE_LATCH = 901;
    private static final int BYTE_COMPACTION_MODE_LATCH_6 = 924;
    private static final BigInteger[] EXP900;
    private static final int LL = 27;
    private static final int MACRO_PDF417_TERMINATOR = 922;
    private static final int MAX_NUMERIC_CODEWORDS = 15;
    private static final int ML = 28;
    private static final int MODE_SHIFT_TO_BYTE_COMPACTION_MODE = 913;
    private static final int NUMBER_OF_SEQUENCE_CODEWORDS = 2;
    private static final int NUMERIC_COMPACTION_MODE_LATCH = 902;
    private static final int PAL = 29;
    private static final int PL = 25;
    private static final int PS = 29;
    private static final int TEXT_COMPACTION_MODE_LATCH = 900;
    private static final char[] PUNCT_CHARS = {';', NfcUtils.PASSPORT_KEY_FILLER_CHAR, '>', '@', AbstractJsonLexerKt.BEGIN_LIST, AbstractJsonLexerKt.STRING_ESC, AbstractJsonLexerKt.END_LIST, '_', '`', '~', '!', '\r', '\t', AbstractJsonLexerKt.COMMA, AbstractJsonLexerKt.COLON, '\n', '-', '.', '$', '/', '\"', '|', GMTDateParser.ANY, '(', ')', '?', AbstractJsonLexerKt.BEGIN_OBJ, AbstractJsonLexerKt.END_OBJ, '\''};
    private static final char[] MIXED_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '&', '\r', '\t', AbstractJsonLexerKt.COMMA, AbstractJsonLexerKt.COLON, '#', '-', '.', '$', '/', '+', '%', GMTDateParser.ANY, '=', '^'};

    /* JADX INFO: renamed from: com.google.zxing.pdf417.decoder.DecodedBitStreamParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode = iArr;
            try {
                iArr[Mode.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[Mode.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[Mode.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[Mode.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[Mode.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[Mode.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        EXP900 = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i2 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = EXP900;
            if (i2 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i2] = bigIntegerArr2[i2 - 1].multiply(bigIntegerValueOf);
            i2++;
        }
    }

    private DecodedBitStreamParser() {
    }

    private static int byteCompaction(int i2, int[] iArr, int i3, StringBuilder sb) {
        boolean z2;
        int i4;
        int i5;
        int i6 = MACRO_PDF417_TERMINATOR;
        int i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
        long j2 = 0;
        int i8 = 901;
        if (i2 != 901) {
            if (i2 != BYTE_COMPACTION_MODE_LATCH_6) {
                return i3;
            }
            int i9 = i3;
            boolean z3 = false;
            int i10 = 0;
            while (i9 < iArr[0] && !z3) {
                int i11 = i9 + 1;
                int i12 = iArr[i9];
                if (i12 < 900) {
                    i10++;
                    j2 = (j2 * 900) + ((long) i12);
                    i9 = i11;
                } else {
                    if (i12 != 900 && i12 != i8 && i12 != 902 && i12 != BYTE_COMPACTION_MODE_LATCH_6 && i12 != 928) {
                        if (i12 != BEGIN_MACRO_PDF417_OPTIONAL_FIELD && i12 != MACRO_PDF417_TERMINATOR) {
                            i9 = i11;
                        }
                    }
                    z3 = true;
                }
                if (i10 % 5 != 0 || i10 <= 0) {
                    z2 = z3;
                } else {
                    char[] cArr = new char[6];
                    int i13 = 0;
                    while (i13 < 6) {
                        cArr[5 - i13] = (char) (j2 & 255);
                        j2 >>= 8;
                        i13++;
                        z3 = z3;
                    }
                    z2 = z3;
                    sb.append(cArr);
                    i10 = 0;
                }
                z3 = z2;
                i8 = 901;
            }
            return i9;
        }
        char[] cArr2 = new char[6];
        int[] iArr2 = new int[6];
        int i14 = i3 + 1;
        int i15 = iArr[i3];
        boolean z4 = false;
        int i16 = 0;
        while (true) {
            i4 = iArr[0];
            if (i14 >= i4 || z4) {
                break;
            }
            int i17 = i16 + 1;
            iArr2[i16] = i15;
            j2 = (j2 * 900) + ((long) i15);
            i14++;
            i15 = iArr[i14];
            if (i15 == 900 || i15 == 901 || i15 == 902 || i15 == BYTE_COMPACTION_MODE_LATCH_6 || i15 == 928 || i15 == i7 || i15 == i6) {
                i16 = i17;
                i6 = MACRO_PDF417_TERMINATOR;
                i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
                z4 = true;
            } else {
                if (i17 % 5 != 0 || i17 <= 0) {
                    i16 = i17;
                } else {
                    for (int i18 = 0; i18 < 6; i18++) {
                        cArr2[5 - i18] = (char) (j2 % 256);
                        j2 >>= 8;
                    }
                    sb.append(cArr2);
                    i16 = 0;
                }
                i6 = MACRO_PDF417_TERMINATOR;
                i7 = BEGIN_MACRO_PDF417_OPTIONAL_FIELD;
            }
        }
        if (i14 != i4 || i15 >= 900) {
            i5 = i16;
        } else {
            i5 = i16 + 1;
            iArr2[i16] = i15;
        }
        for (int i19 = 0; i19 < i5; i19++) {
            sb.append((char) iArr2[i19]);
        }
        return i14;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    public static DecoderResult decode(int[] iArr, String str) throws FormatException {
        int iByteCompaction;
        int i2 = 2;
        StringBuilder sb = new StringBuilder(iArr.length * 2);
        int i3 = iArr[1];
        PDF417ResultMetadata pDF417ResultMetadata = new PDF417ResultMetadata();
        while (i2 < iArr[0]) {
            if (i3 == 913) {
                iByteCompaction = byteCompaction(i3, iArr, i2, sb);
            } else if (i3 != 928) {
                switch (i3) {
                    case 900:
                        iByteCompaction = textCompaction(iArr, i2, sb);
                        break;
                    case 901:
                        iByteCompaction = byteCompaction(i3, iArr, i2, sb);
                        break;
                    case 902:
                        iByteCompaction = numericCompaction(iArr, i2, sb);
                        break;
                    default:
                        switch (i3) {
                            case MACRO_PDF417_TERMINATOR /* 922 */:
                            case BEGIN_MACRO_PDF417_OPTIONAL_FIELD /* 923 */:
                                throw FormatException.getFormatInstance();
                            case BYTE_COMPACTION_MODE_LATCH_6 /* 924 */:
                                iByteCompaction = byteCompaction(i3, iArr, i2, sb);
                                break;
                            default:
                                iByteCompaction = textCompaction(iArr, i2 - 1, sb);
                                break;
                        }
                        break;
                }
            } else {
                iByteCompaction = decodeMacroBlock(iArr, i2, pDF417ResultMetadata);
            }
            if (iByteCompaction >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            i2 = iByteCompaction + 1;
            i3 = iArr[iByteCompaction];
        }
        if (sb.length() == 0) {
            throw FormatException.getFormatInstance();
        }
        DecoderResult decoderResult = new DecoderResult(null, sb.toString(), null, str);
        decoderResult.other = pDF417ResultMetadata;
        return decoderResult;
    }

    private static String decodeBase900toBase10(int[] iArr, int i2) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i3 = 0; i3 < i2; i3++) {
            bigIntegerAdd = bigIntegerAdd.add(EXP900[(i2 - i3) - 1].multiply(BigInteger.valueOf(iArr[i3])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    private static int decodeMacroBlock(int[] iArr, int i2, PDF417ResultMetadata pDF417ResultMetadata) throws FormatException {
        if (i2 + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i3 = 0;
        while (i3 < 2) {
            iArr2[i3] = iArr[i2];
            i3++;
            i2++;
        }
        Integer.parseInt(decodeBase900toBase10(iArr2, 2));
        pDF417ResultMetadata.getClass();
        int iTextCompaction = textCompaction(iArr, i2, new StringBuilder());
        int i4 = iArr[iTextCompaction];
        if (i4 != BEGIN_MACRO_PDF417_OPTIONAL_FIELD) {
            return i4 == MACRO_PDF417_TERMINATOR ? iTextCompaction + 1 : iTextCompaction;
        }
        int i5 = iTextCompaction + 1;
        int[] iArr3 = new int[iArr[0] - i5];
        boolean z2 = false;
        int i6 = 0;
        while (i5 < iArr[0] && !z2) {
            int i7 = i5 + 1;
            int i8 = iArr[i5];
            if (i8 < 900) {
                iArr3[i6] = i8;
                i6++;
                i5 = i7;
            } else {
                if (i8 != MACRO_PDF417_TERMINATOR) {
                    throw FormatException.getFormatInstance();
                }
                i5 += 2;
                z2 = true;
            }
        }
        Arrays.copyOf(iArr3, i6);
        return i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void decodeTextCompaction(int[] iArr, int[] iArr2, int i2, StringBuilder sb) {
        Mode mode;
        int i3;
        Mode mode2 = Mode.ALPHA;
        Mode mode3 = mode2;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[i4];
            char c2 = ' ';
            switch (AnonymousClass1.$SwitchMap$com$google$zxing$pdf417$decoder$DecodedBitStreamParser$Mode[mode2.ordinal()]) {
                case 1:
                    if (i5 < 26) {
                        i3 = i5 + 65;
                        c2 = (char) i3;
                    } else if (i5 != 26) {
                        if (i5 == 27) {
                            mode2 = Mode.LOWER;
                        } else if (i5 == 28) {
                            mode2 = Mode.MIXED;
                        } else if (i5 == 29) {
                            mode = Mode.PUNCT_SHIFT;
                            Mode mode4 = mode;
                            mode3 = mode2;
                            mode2 = mode4;
                        } else if (i5 == 913) {
                            sb.append((char) iArr2[i4]);
                        } else if (i5 == 900) {
                            mode2 = Mode.ALPHA;
                        }
                        c2 = 0;
                    }
                    break;
                case 2:
                    if (i5 < 26) {
                        i3 = i5 + 97;
                        c2 = (char) i3;
                    } else if (i5 != 26) {
                        if (i5 != 27) {
                            if (i5 == 28) {
                                mode2 = Mode.MIXED;
                            } else if (i5 == 29) {
                                mode = Mode.PUNCT_SHIFT;
                            } else if (i5 == 913) {
                                sb.append((char) iArr2[i4]);
                            } else if (i5 == 900) {
                                mode2 = Mode.ALPHA;
                            }
                            c2 = 0;
                        } else {
                            mode = Mode.ALPHA_SHIFT;
                        }
                        Mode mode5 = mode;
                        mode3 = mode2;
                        mode2 = mode5;
                        c2 = 0;
                    }
                    break;
                case 3:
                    if (i5 < 25) {
                        c2 = MIXED_CHARS[i5];
                    } else {
                        if (i5 == 25) {
                            mode2 = Mode.PUNCT;
                        } else if (i5 != 26) {
                            if (i5 == 27) {
                                mode2 = Mode.LOWER;
                            } else if (i5 == 28) {
                                mode2 = Mode.ALPHA;
                            } else if (i5 == 29) {
                                mode = Mode.PUNCT_SHIFT;
                                Mode mode6 = mode;
                                mode3 = mode2;
                                mode2 = mode6;
                            } else if (i5 == 913) {
                                sb.append((char) iArr2[i4]);
                            } else if (i5 == 900) {
                                mode2 = Mode.ALPHA;
                            }
                        }
                        c2 = 0;
                    }
                    break;
                case 4:
                    if (i5 < 29) {
                        c2 = PUNCT_CHARS[i5];
                    } else {
                        if (i5 == 29) {
                            mode2 = Mode.ALPHA;
                        } else if (i5 == 913) {
                            sb.append((char) iArr2[i4]);
                        } else if (i5 == 900) {
                            mode2 = Mode.ALPHA;
                        }
                        c2 = 0;
                    }
                    break;
                case 5:
                    if (i5 < 26) {
                        c2 = (char) (i5 + 65);
                    } else if (i5 != 26) {
                        if (i5 == 900) {
                            mode2 = Mode.ALPHA;
                            c2 = 0;
                        }
                        c2 = 0;
                    }
                    mode2 = mode3;
                    break;
                case 6:
                    if (i5 >= 29) {
                        if (i5 == 29) {
                            mode2 = Mode.ALPHA;
                        } else {
                            if (i5 == 913) {
                                sb.append((char) iArr2[i4]);
                            } else if (i5 == 900) {
                                mode2 = Mode.ALPHA;
                            }
                            c2 = 0;
                        }
                        c2 = 0;
                    } else {
                        c2 = PUNCT_CHARS[i5];
                    }
                    mode2 = mode3;
                    break;
                default:
                    c2 = 0;
                    break;
            }
            if (c2 != 0) {
                sb.append(c2);
            }
        }
    }

    private static int numericCompaction(int[] iArr, int i2, StringBuilder sb) throws FormatException {
        int[] iArr2 = new int[15];
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            int i4 = iArr[0];
            if (i2 >= i4 || z2) {
                break;
            }
            int i5 = i2 + 1;
            int i6 = iArr[i2];
            if (i5 == i4) {
                z2 = true;
            }
            if (i6 < 900) {
                iArr2[i3] = i6;
                i3++;
            } else {
                if (i6 == 900 || i6 == 901 || i6 == BYTE_COMPACTION_MODE_LATCH_6 || i6 == 928 || i6 == BEGIN_MACRO_PDF417_OPTIONAL_FIELD || i6 == MACRO_PDF417_TERMINATOR) {
                    z2 = true;
                }
                if (i3 % 15 != 0 || i6 == 902 || z2) {
                    sb.append(decodeBase900toBase10(iArr2, i3));
                    i3 = 0;
                }
            }
            i2 = i5;
            if (i3 % 15 != 0) {
            }
            sb.append(decodeBase900toBase10(iArr2, i3));
            i3 = 0;
        }
        return i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0034. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0037. Please report as an issue. */
    private static int textCompaction(int[] iArr, int i2, StringBuilder sb) {
        int i3 = iArr[0];
        int[] iArr2 = new int[(i3 - i2) * 2];
        int[] iArr3 = new int[(i3 - i2) * 2];
        boolean z2 = false;
        int i4 = 0;
        while (i2 < iArr[0] && !z2) {
            int i5 = i2 + 1;
            int i6 = iArr[i2];
            if (i6 < 900) {
                iArr2[i4] = i6 / 30;
                iArr2[i4 + 1] = i6 % 30;
                i4 += 2;
            } else if (i6 != 913) {
                if (i6 != 928) {
                    switch (i6) {
                        case 900:
                            iArr2[i4] = 900;
                            i4++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i6) {
                                case MACRO_PDF417_TERMINATOR /* 922 */:
                                case BEGIN_MACRO_PDF417_OPTIONAL_FIELD /* 923 */:
                                case BYTE_COMPACTION_MODE_LATCH_6 /* 924 */:
                                    break;
                                default:
                                    break;
                            }
                            break;
                    }
                }
                z2 = true;
            } else {
                iArr2[i4] = 913;
                i2 += 2;
                iArr3[i4] = iArr[i5];
                i4++;
            }
            i2 = i5;
        }
        decodeTextCompaction(iArr2, iArr3, i4, sb);
        return i2;
    }
}
