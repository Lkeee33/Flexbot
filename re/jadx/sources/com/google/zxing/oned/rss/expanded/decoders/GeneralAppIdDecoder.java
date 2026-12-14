package com.google.zxing.oned.rss.expanded.decoders;

import androidx.media3.muxer.WebmConstants;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.BitArray;
import com.withpersona.sdk2.inquiry.nfc.NfcUtils;
import io.ktor.util.date.GMTDateParser;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes15.dex */
public final class GeneralAppIdDecoder {
    public final BitArray information;
    public final CurrentParsingState current = new CurrentParsingState();
    public final StringBuilder buffer = new StringBuilder();

    public GeneralAppIdDecoder(BitArray bitArray) {
        this.information = bitArray;
    }

    public static int extractNumericValueFromBitArray(BitArray bitArray, int i2, int i3) {
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            if (bitArray.get(i2 + i5)) {
                i4 |= 1 << ((i3 - i5) - 1);
            }
        }
        return i4;
    }

    public final String decodeAllCodes(int i2, StringBuilder sb) throws NotFoundException, FormatException {
        String str = null;
        while (true) {
            DecodedInformation decodedInformationDecodeGeneralPurposeField = decodeGeneralPurposeField(i2, str);
            String fieldsInGeneralPurpose = FieldParser.parseFieldsInGeneralPurpose(decodedInformationDecodeGeneralPurposeField.newString);
            if (fieldsInGeneralPurpose != null) {
                sb.append(fieldsInGeneralPurpose);
            }
            String strValueOf = decodedInformationDecodeGeneralPurposeField.remaining ? String.valueOf(decodedInformationDecodeGeneralPurposeField.remainingValue) : null;
            int i3 = decodedInformationDecodeGeneralPurposeField.api;
            if (i2 == i3) {
                return sb.toString();
            }
            i2 = i3;
            str = strValueOf;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0223  */
    /* JADX WARN: Code duplicated, block: B:140:0x022b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0230  */
    /* JADX WARN: Code duplicated, block: B:209:0x0335  */
    /* JADX WARN: Code duplicated, block: B:210:0x0337  */
    /* JADX WARN: Code duplicated, block: B:214:0x033d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x0343  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    public final DecodedInformation decodeGeneralPurposeField(int i2, String str) throws FormatException {
        boolean z2;
        boolean z3;
        boolean z4;
        BlockParsedResult blockParsedResult;
        boolean z5;
        boolean z6;
        DecodedNumeric decodedNumeric;
        int i3;
        int i4;
        int i5;
        boolean z7;
        int iExtractNumericValueFromBitArray;
        int iExtractNumericValueFromBitArray2;
        int iExtractNumericValueFromBitArray3;
        char c2;
        DecodedChar decodedChar;
        DecodedChar decodedChar2;
        int i6;
        boolean z8;
        int i7;
        int i8;
        int i9;
        int iExtractNumericValueFromBitArray4;
        int iExtractNumericValueFromBitArray5;
        char c3;
        DecodedChar decodedChar3;
        DecodedChar decodedChar4;
        StringBuilder sb = this.buffer;
        sb.setLength(0);
        if (str != null) {
            sb.append(str);
        }
        CurrentParsingState currentParsingState = this.current;
        currentParsingState.position = i2;
        do {
            int i10 = currentParsingState.position;
            CurrentParsingState.State state = currentParsingState.encoding;
            CurrentParsingState.State state2 = CurrentParsingState.State.ALPHA;
            BitArray bitArray = this.information;
            int i11 = 16;
            if (state != state2) {
                if (state == CurrentParsingState.State.ISO_IEC_646) {
                    while (true) {
                        int i12 = currentParsingState.position;
                        if (i12 + 5 <= bitArray.size && (((iExtractNumericValueFromBitArray = extractNumericValueFromBitArray(bitArray, i12, 5)) >= 5 && iExtractNumericValueFromBitArray < i11) || (i12 + 7 <= bitArray.size && (((iExtractNumericValueFromBitArray2 = extractNumericValueFromBitArray(bitArray, i12, 7)) >= 64 && iExtractNumericValueFromBitArray2 < 116) || (i12 + 8 <= bitArray.size && (iExtractNumericValueFromBitArray3 = extractNumericValueFromBitArray(bitArray, i12, 8)) >= 232 && iExtractNumericValueFromBitArray3 < 253))))) {
                            int i13 = currentParsingState.position;
                            int iExtractNumericValueFromBitArray6 = extractNumericValueFromBitArray(bitArray, i13, 5);
                            if (iExtractNumericValueFromBitArray6 == 15) {
                                decodedChar2 = new DecodedChar(i13 + 5, '$');
                            } else {
                                if (iExtractNumericValueFromBitArray6 < 5 || iExtractNumericValueFromBitArray6 >= 15) {
                                    int iExtractNumericValueFromBitArray7 = extractNumericValueFromBitArray(bitArray, i13, 7);
                                    if (iExtractNumericValueFromBitArray7 >= 64 && iExtractNumericValueFromBitArray7 < 90) {
                                        decodedChar = new DecodedChar(i13 + 7, (char) (iExtractNumericValueFromBitArray7 + 1));
                                    } else if (iExtractNumericValueFromBitArray7 < 90 || iExtractNumericValueFromBitArray7 >= 116) {
                                        switch (extractNumericValueFromBitArray(bitArray, i13, 8)) {
                                            case 232:
                                                c2 = '!';
                                                break;
                                            case 233:
                                                c2 = '\"';
                                                break;
                                            case 234:
                                                c2 = '%';
                                                break;
                                            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED /* 235 */:
                                                c2 = '&';
                                                break;
                                            case 236:
                                                c2 = '\'';
                                                break;
                                            case ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR /* 237 */:
                                                c2 = '(';
                                                break;
                                            case 238:
                                                c2 = ')';
                                                break;
                                            case ErrorCode.TE_FORFEIT_SCHEDULINGOFFER /* 239 */:
                                                c2 = GMTDateParser.ANY;
                                                break;
                                            case 240:
                                                c2 = '+';
                                                break;
                                            case 241:
                                                c2 = AbstractJsonLexerKt.COMMA;
                                                break;
                                            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED /* 242 */:
                                                c2 = '-';
                                                break;
                                            case ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE /* 243 */:
                                                c2 = '.';
                                                break;
                                            case ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC /* 244 */:
                                                c2 = '/';
                                                break;
                                            case ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION /* 245 */:
                                                c2 = ':';
                                                break;
                                            case 246:
                                                c2 = ';';
                                                break;
                                            case WebmConstants.MkvEbmlElement.CUE_TRACK /* 247 */:
                                                c2 = NfcUtils.PASSPORT_KEY_FILLER_CHAR;
                                                break;
                                            case 248:
                                                c2 = '=';
                                                break;
                                            case 249:
                                                c2 = '>';
                                                break;
                                            case 250:
                                                c2 = '?';
                                                break;
                                            case 251:
                                                c2 = '_';
                                                break;
                                            case ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC /* 252 */:
                                                c2 = ' ';
                                                break;
                                            default:
                                                throw FormatException.getFormatInstance();
                                        }
                                        decodedChar = new DecodedChar(i13 + 8, c2);
                                    } else {
                                        decodedChar = new DecodedChar(i13 + 7, (char) (iExtractNumericValueFromBitArray7 + 7));
                                    }
                                } else {
                                    decodedChar = new DecodedChar(i13 + 5, (char) (iExtractNumericValueFromBitArray6 + 43));
                                }
                                decodedChar2 = decodedChar;
                            }
                            int i14 = decodedChar2.api;
                            currentParsingState.position = i14;
                            char c4 = decodedChar2.value;
                            if (c4 == '$') {
                                blockParsedResult = new BlockParsedResult(new DecodedInformation(i14, sb.toString()), true);
                            } else {
                                sb.append(c4);
                                i11 = 16;
                            }
                        } else {
                            int i15 = currentParsingState.position;
                            int i16 = i15 + 3;
                            if (i16 <= bitArray.size) {
                                while (true) {
                                    if (i15 >= i16) {
                                        currentParsingState.position += 3;
                                        currentParsingState.encoding = CurrentParsingState.State.NUMERIC;
                                    } else if (!bitArray.get(i15)) {
                                        i15++;
                                    } else if (isAlphaTo646ToAlphaLatch(currentParsingState.position)) {
                                        i3 = currentParsingState.position;
                                        i4 = i3 + 5;
                                        i5 = bitArray.size;
                                        if (i4 < i5) {
                                            currentParsingState.position = i3 + 5;
                                        } else {
                                            currentParsingState.position = i5;
                                        }
                                        currentParsingState.encoding = CurrentParsingState.State.ALPHA;
                                    }
                                }
                            } else if (isAlphaTo646ToAlphaLatch(currentParsingState.position)) {
                                i3 = currentParsingState.position;
                                i4 = i3 + 5;
                                i5 = bitArray.size;
                                if (i4 < i5) {
                                    currentParsingState.position = i3 + 5;
                                } else {
                                    currentParsingState.position = i5;
                                }
                                currentParsingState.encoding = CurrentParsingState.State.ALPHA;
                            }
                            blockParsedResult = new BlockParsedResult(null, false);
                        }
                    }
                    z7 = blockParsedResult.finished;
                } else {
                    while (true) {
                        int i17 = currentParsingState.position;
                        int i18 = i17 + 7;
                        int i19 = bitArray.size;
                        if (i18 > i19) {
                            z2 = i17 + 4 <= i19;
                        } else {
                            int i20 = i17;
                            while (true) {
                                int i21 = i17 + 3;
                                if (i20 >= i21) {
                                    z2 = bitArray.get(i21);
                                } else if (!bitArray.get(i20)) {
                                    i20++;
                                }
                            }
                        }
                        if (z2) {
                            int i22 = currentParsingState.position;
                            int i23 = i22 + 7;
                            if (i23 > bitArray.size) {
                                int iExtractNumericValueFromBitArray8 = extractNumericValueFromBitArray(bitArray, i22, 4);
                                decodedNumeric = iExtractNumericValueFromBitArray8 == 0 ? new DecodedNumeric(bitArray.size, 10, 10) : new DecodedNumeric(bitArray.size, iExtractNumericValueFromBitArray8 - 1, 10);
                            } else {
                                int iExtractNumericValueFromBitArray9 = extractNumericValueFromBitArray(bitArray, i22, 7) - 8;
                                decodedNumeric = new DecodedNumeric(i23, iExtractNumericValueFromBitArray9 / 11, iExtractNumericValueFromBitArray9 % 11);
                            }
                            int i24 = decodedNumeric.api;
                            currentParsingState.position = i24;
                            int i25 = decodedNumeric.firstDigit;
                            boolean z9 = i25 == 10;
                            int i26 = decodedNumeric.secondDigit;
                            if (z9) {
                                blockParsedResult = new BlockParsedResult(i26 == 10 ? new DecodedInformation(i24, sb.toString()) : new DecodedInformation(i24, sb.toString(), i26), true);
                                z3 = true;
                            } else {
                                sb.append(i25);
                                if (i26 == 10) {
                                    z3 = true;
                                    blockParsedResult = new BlockParsedResult(new DecodedInformation(currentParsingState.position, sb.toString()), true);
                                } else {
                                    sb.append(i26);
                                }
                            }
                            z5 = false;
                        } else {
                            z3 = true;
                            int i27 = currentParsingState.position;
                            if (i27 + 1 > bitArray.size) {
                                z4 = false;
                            } else {
                                int i28 = 0;
                                while (true) {
                                    if (i28 < 4) {
                                        int i29 = i28 + i27;
                                        if (i29 < bitArray.size) {
                                            if (bitArray.get(i29)) {
                                                z4 = false;
                                            } else {
                                                i28++;
                                            }
                                        }
                                    }
                                    z4 = true;
                                }
                            }
                            if (z4) {
                                currentParsingState.encoding = CurrentParsingState.State.ALPHA;
                                currentParsingState.position += 4;
                            }
                            z5 = false;
                            blockParsedResult = new BlockParsedResult(null, false);
                        }
                    }
                    z6 = blockParsedResult.finished;
                }
                i6 = currentParsingState.position;
                if (i10 != i6) {
                    z8 = z3;
                } else {
                    z8 = z5;
                }
                if (!z8 || z6) {
                }
                DecodedInformation decodedInformation = blockParsedResult.decodedInformation;
                return (decodedInformation == null && decodedInformation.remaining) ? new DecodedInformation(i6, sb.toString(), decodedInformation.remainingValue) : new DecodedInformation(i6, sb.toString());
            }
            while (true) {
                int i30 = currentParsingState.position;
                if (i30 + 5 <= bitArray.size && (((iExtractNumericValueFromBitArray4 = extractNumericValueFromBitArray(bitArray, i30, 5)) >= 5 && iExtractNumericValueFromBitArray4 < 16) || (i30 + 6 <= bitArray.size && (iExtractNumericValueFromBitArray5 = extractNumericValueFromBitArray(bitArray, i30, 6)) >= 16 && iExtractNumericValueFromBitArray5 < 63))) {
                    int i31 = currentParsingState.position;
                    int iExtractNumericValueFromBitArray10 = extractNumericValueFromBitArray(bitArray, i31, 5);
                    if (iExtractNumericValueFromBitArray10 == 15) {
                        decodedChar4 = new DecodedChar(i31 + 5, '$');
                    } else {
                        if (iExtractNumericValueFromBitArray10 < 5 || iExtractNumericValueFromBitArray10 >= 15) {
                            int iExtractNumericValueFromBitArray11 = extractNumericValueFromBitArray(bitArray, i31, 6);
                            if (iExtractNumericValueFromBitArray11 < 32 || iExtractNumericValueFromBitArray11 >= 58) {
                                switch (iExtractNumericValueFromBitArray11) {
                                    case 58:
                                        c3 = GMTDateParser.ANY;
                                        break;
                                    case 59:
                                        c3 = AbstractJsonLexerKt.COMMA;
                                        break;
                                    case 60:
                                        c3 = '-';
                                        break;
                                    case 61:
                                        c3 = '.';
                                        break;
                                    case 62:
                                        c3 = '/';
                                        break;
                                    default:
                                        throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(iExtractNumericValueFromBitArray11, "Decoding invalid alphanumeric value: "));
                                }
                                decodedChar3 = new DecodedChar(i31 + 6, c3);
                            } else {
                                decodedChar3 = new DecodedChar(i31 + 6, (char) (iExtractNumericValueFromBitArray11 + 33));
                            }
                        } else {
                            decodedChar3 = new DecodedChar(i31 + 5, (char) (iExtractNumericValueFromBitArray10 + 43));
                        }
                        decodedChar4 = decodedChar3;
                    }
                    int i32 = decodedChar4.api;
                    currentParsingState.position = i32;
                    char c5 = decodedChar4.value;
                    if (c5 == '$') {
                        blockParsedResult = new BlockParsedResult(new DecodedInformation(i32, sb.toString()), true);
                    } else {
                        sb.append(c5);
                    }
                } else {
                    int i33 = currentParsingState.position;
                    int i34 = i33 + 3;
                    if (i34 <= bitArray.size) {
                        while (true) {
                            if (i33 >= i34) {
                                currentParsingState.position += 3;
                                currentParsingState.encoding = CurrentParsingState.State.NUMERIC;
                            } else if (!bitArray.get(i33)) {
                                i33++;
                            } else if (isAlphaTo646ToAlphaLatch(currentParsingState.position)) {
                                i7 = currentParsingState.position;
                                i8 = i7 + 5;
                                i9 = bitArray.size;
                                if (i8 < i9) {
                                    currentParsingState.position = i7 + 5;
                                } else {
                                    currentParsingState.position = i9;
                                }
                                currentParsingState.encoding = CurrentParsingState.State.ISO_IEC_646;
                            }
                        }
                    } else if (isAlphaTo646ToAlphaLatch(currentParsingState.position)) {
                        i7 = currentParsingState.position;
                        i8 = i7 + 5;
                        i9 = bitArray.size;
                        if (i8 < i9) {
                            currentParsingState.position = i7 + 5;
                        } else {
                            currentParsingState.position = i9;
                        }
                        currentParsingState.encoding = CurrentParsingState.State.ISO_IEC_646;
                    }
                    blockParsedResult = new BlockParsedResult(null, false);
                }
            }
            z7 = blockParsedResult.finished;
            z6 = z7;
            z5 = false;
            z3 = true;
            i6 = currentParsingState.position;
            if (i10 != i6) {
                z8 = z3;
            } else {
                z8 = z5;
            }
            if (!z8) {
            }
            DecodedInformation decodedInformation2 = blockParsedResult.decodedInformation;
            if (decodedInformation2 == null) {
            }
        } while (!z6);
        DecodedInformation decodedInformation3 = blockParsedResult.decodedInformation;
        if (decodedInformation3 == null) {
        }
    }

    public final boolean isAlphaTo646ToAlphaLatch(int i2) {
        int i3;
        int i4 = i2 + 1;
        BitArray bitArray = this.information;
        if (i4 > bitArray.size) {
            return false;
        }
        for (int i5 = 0; i5 < 5 && (i3 = i5 + i2) < bitArray.size; i5++) {
            if (i5 == 2) {
                if (!bitArray.get(i2 + 2)) {
                    return false;
                }
            } else if (bitArray.get(i3)) {
                return false;
            }
        }
        return true;
    }
}
