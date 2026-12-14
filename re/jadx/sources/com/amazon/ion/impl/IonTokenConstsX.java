package com.amazon.ion.impl;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import androidx.work.WorkInfo;
import com.amazon.eva.core.config.secsv2.model.Keys;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.ion.IonException;
import com.amazon.ion.IonType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
final class IonTokenConstsX {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CLOB_CHARACTER_LIMIT = 255;
    public static final int ESCAPE_BIG_U = -15;
    public static final int ESCAPE_BIG_U_MINIMUM = 65536;
    public static final int ESCAPE_HEX = -16;
    public static final int ESCAPE_LITTLE_U = -14;
    public static final int ESCAPE_LITTLE_U_MINIMUM = 256;
    public static final int ESCAPE_NOT_DEFINED = -11;
    public static final int ESCAPE_REMOVES_NEWLINE = -12;
    public static final int ESCAPE_REMOVES_NEWLINE2 = -13;
    public static final int KEYWORD_BLOB = 11;
    public static final int KEYWORD_BOOL = 4;
    public static final int KEYWORD_CLOB = 12;
    public static final int KEYWORD_DECIMAL = 7;
    public static final int KEYWORD_FALSE = 2;
    public static final int KEYWORD_FLOAT = 6;
    public static final int KEYWORD_INT = 5;
    public static final int KEYWORD_LIST = 13;
    public static final int KEYWORD_NAN = 16;
    public static final int KEYWORD_NULL = 3;
    public static final int KEYWORD_SEXP = 14;
    public static final int KEYWORD_STRING = 10;
    public static final int KEYWORD_STRUCT = 15;
    public static final int KEYWORD_SYMBOL = 9;
    public static final int KEYWORD_TIMESTAMP = 8;
    public static final int KEYWORD_TRUE = 1;
    public static final int KEYWORD_none = 0;
    public static final int KEYWORD_sid = 17;
    public static final int KEYWORD_unrecognized = -1;
    static final int KW_ALL_BITS = 8191;
    static final int KW_BIT_BLOB = 1;
    static final int KW_BIT_BOOL = 2;
    static final int KW_BIT_CLOB = 4;
    static final int KW_BIT_DECIMAL = 8;
    static final int KW_BIT_FLOAT = 16;
    static final int KW_BIT_INT = 32;
    static final int KW_BIT_LIST = 48;
    static final int KW_BIT_NULL = 128;
    static final int KW_BIT_SEXP = 256;
    static final int KW_BIT_STRING = 512;
    static final int KW_BIT_STRUCT = 1024;
    static final int KW_BIT_SYMBOL = 2048;
    static final int KW_BIT_TIMESTAMP = 4096;
    static final int TN_LETTER_MAX_IDX = 19;
    static final int TN_MAX_NAME_LENGTH;
    public static final int TOKEN_BINARY = 26;
    public static final int TOKEN_CLOSE_BRACE = 21;
    public static final int TOKEN_CLOSE_DOUBLE_BRACE = 25;
    public static final int TOKEN_CLOSE_PAREN = 19;
    public static final int TOKEN_CLOSE_SQUARE = 23;
    public static final int TOKEN_COLON = 16;
    public static final int TOKEN_COMMA = 15;
    public static final int TOKEN_DECIMAL = 4;
    public static final int TOKEN_DOT = 14;
    public static final int TOKEN_DOUBLE_COLON = 17;
    public static final int TOKEN_EOF = 0;
    public static final int TOKEN_ERROR = -1;
    public static final int TOKEN_FLOAT = 5;
    public static final int TOKEN_FLOAT_INF = 6;
    public static final int TOKEN_FLOAT_MINUS_INF = 7;
    public static final int TOKEN_HEX = 3;
    public static final int TOKEN_INT = 2;
    public static final int TOKEN_MAX = 26;
    public static final int TOKEN_OPEN_BRACE = 20;
    public static final int TOKEN_OPEN_DOUBLE_BRACE = 24;
    public static final int TOKEN_OPEN_PAREN = 18;
    public static final int TOKEN_OPEN_SQUARE = 22;
    public static final int TOKEN_STRING_DOUBLE_QUOTE = 12;
    public static final int TOKEN_STRING_TRIPLE_QUOTE = 13;
    public static final int TOKEN_SYMBOL_IDENTIFIER = 9;
    public static final int TOKEN_SYMBOL_OPERATOR = 11;
    public static final int TOKEN_SYMBOL_QUOTED = 10;
    public static final int TOKEN_TIMESTAMP = 8;
    public static final int TOKEN_UNKNOWN_NUMERIC = 1;
    public static final int TOKEN_count = 27;
    static final int[] TypeNameBitIndex;
    public static final int base64FillerCharacter = 61;
    private static final String[] escapeCharacterImage;
    private static final int[] escapeCharactersValues;
    public static final int[] hexValue;
    private static final boolean[] invalidTerminatingCharsForInf;
    public static final boolean[] isHexDigit;
    private static final boolean[] isValidExtendedSymbolCharacter;
    private static final boolean[] isValidStartSymbolCharacter;
    private static final boolean[] isValidSymbolCharacter;
    static final int[] typeNameBits;
    static final int[] typeNameKeyWordIds;
    static final String[] typeNameNames;
    public static final char[] BLOB_TERMINATOR = {AbstractJsonLexerKt.END_OBJ, AbstractJsonLexerKt.END_OBJ};
    public static final char[] CLOB_DOUBLE_QUOTED_TERMINATOR = {'\'', '\'', '\''};
    public static final char[] CLOB_TRIPLE_QUOTED_TERMINATOR = {'\"'};
    public static final boolean[] isBase64Character = makeBase64Array();

    /* JADX INFO: renamed from: com.amazon.ion.impl.IonTokenConstsX$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$IonType;
        static final /* synthetic */ int[] $SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType;

        static {
            int[] iArr = new int[IonType.values().length];
            $SwitchMap$com$amazon$ion$IonType = iArr;
            try {
                iArr[IonType.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.BOOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.DECIMAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.TIMESTAMP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.SYMBOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.BLOB.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.CLOB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.SEXP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.LIST.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$amazon$ion$IonType[IonType.STRUCT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr2 = new int[EscapeType.values().length];
            $SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType = iArr2;
            try {
                iArr2[EscapeType.ESCAPE_DESTINATION_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType[EscapeType.ESCAPE_DESTINATION_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType[EscapeType.ESCAPE_DESTINATION_SYMBOL.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType[EscapeType.ESCAPE_DESTINATION_CLOB.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public static class CharacterSequence {
        public static final int CHAR_SEQ_EOF = -1;
        public static final int CHAR_SEQ_ESCAPED_NEWLINE_SEQUENCE_1 = -7;
        public static final int CHAR_SEQ_ESCAPED_NEWLINE_SEQUENCE_2 = -8;
        public static final int CHAR_SEQ_ESCAPED_NEWLINE_SEQUENCE_3 = -9;
        public static final int CHAR_SEQ_NEWLINE_SEQUENCE_1 = -4;
        public static final int CHAR_SEQ_NEWLINE_SEQUENCE_2 = -5;
        public static final int CHAR_SEQ_NEWLINE_SEQUENCE_3 = -6;
        public static final int CHAR_SEQ_STRING_NON_TERMINATOR = -3;
        public static final int CHAR_SEQ_STRING_TERMINATOR = -2;
    }

    public enum EscapeType {
        ESCAPE_DESTINATION_NONE,
        ESCAPE_DESTINATION_STRING,
        ESCAPE_DESTINATION_SYMBOL,
        ESCAPE_DESTINATION_CLOB
    }

    static {
        int[] iArrMakeHexValueArray = makeHexValueArray();
        hexValue = iArrMakeHexValueArray;
        isHexDigit = makeHexDigitTestArray(iArrMakeHexValueArray);
        escapeCharactersValues = makeEscapeCharacterValuesArray();
        escapeCharacterImage = makeEscapeCharacterImageArray();
        invalidTerminatingCharsForInf = makeInvalidTerminatingCharsForInfArray();
        isValidExtendedSymbolCharacter = makeIsValidExtendedSymbolCharacterArray();
        isValidSymbolCharacter = makeIsValidSymbolCharacterArray();
        isValidStartSymbolCharacter = makeIsValidStartSymbolCharacterArray();
        TN_MAX_NAME_LENGTH = 10;
        typeNameBits = new int[]{1, 2, 4, 8, 16, 32, 48, 128, 256, 512, 1024, 2048, 4096};
        typeNameNames = new String[]{"blob", Keys.BOOL, "clob", "decimal", "float", "int", "list", "null", "sexp", "string", "struct", "symbol", KirchhoffDaoConstants.COLUMN_TIMESTAMP};
        typeNameKeyWordIds = new int[]{11, 4, 12, 7, 6, 5, 13, 3, 14, 10, 15, 9, 8};
        TypeNameBitIndex = makeTypeNameBitIndex();
    }

    public static final int decimalDigitValue(int i2) {
        if (isDigit(i2)) {
            return i2 - 48;
        }
        throw new IllegalArgumentException("character '" + ((char) i2) + "' is not a hex digit");
    }

    public static int decodeSid(CharSequence charSequence) {
        String string = charSequence.subSequence(1, charSequence.length()).toString();
        try {
            return Integer.parseInt(string);
        } catch (Exception e2) {
            throw new IonException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Unable to parse SID ", string), e2);
        }
    }

    public static final String describeToken(int i2) {
        switch (i2) {
            case 18:
                return "(";
            case 19:
                return CrashDetailKeys.CLOSED_PARENTHESIS;
            case 20:
                return VectorFormat.DEFAULT_PREFIX;
            case 21:
                return VectorFormat.DEFAULT_SUFFIX;
            case 22:
                return "[";
            case 23:
                return "]";
            case 24:
                return "{{";
            case 25:
                return "}}";
            default:
                return getTokenName(i2);
        }
    }

    public static final int escapeReplacementCharacter(int i2) {
        if (isValidEscapeStart(i2)) {
            return escapeCharactersValues[i2];
        }
        throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "not a valid escape sequence character: "));
    }

    public static String escapeSequence(int i2) {
        if (i2 >= 0 || i2 <= 1114111) {
            if (i2 < 128) {
                return escapeCharacterImage[i2];
            }
            if (i2 < 65535) {
                String hexString = Integer.toHexString(i2);
                int length = hexString.length();
                if (length < 4) {
                    hexString = "0000".substring(length);
                }
                return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("\\u", hexString);
            }
            if (i2 < 65535) {
                String hexString2 = Integer.toHexString(i2);
                int length2 = hexString2.length();
                if (length2 < 4) {
                    hexString2 = "00000000".substring(length2);
                }
                return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("\\U", hexString2);
            }
        }
        throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "the value ", " isn't a valid character"));
    }

    public static final String getEscapeCharacterImage(int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("character is outside escapable range (0-255 inclusive)");
        }
        return escapeCharacterImage[i2];
    }

    public static final String getNullImage(IonType ionType) {
        switch (AnonymousClass1.$SwitchMap$com$amazon$ion$IonType[ionType.ordinal()]) {
            case 1:
                return "null";
            case 2:
                return "null.bool";
            case 3:
                return "null.int";
            case 4:
                return "null.float";
            case 5:
                return "null.decimal";
            case 6:
                return "null.timestamp";
            case 7:
                return "null.symbol";
            case 8:
                return "null.string";
            case 9:
                return "null.blob";
            case 10:
                return "null.clob";
            case 11:
                return "null.sexp";
            case 12:
                return "null.list";
            case 13:
                return "null.struct";
            default:
                throw new IllegalStateException("unexpected type " + ionType);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0078 -> B:47:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x007a -> B:47:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x007c -> B:47:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x007e -> B:47:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0084 -> B:47:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:35:0x006a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static final com.amazon.ion.IonType getNullType(java.lang.CharSequence r9) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.ion.impl.IonTokenConstsX.getNullType(java.lang.CharSequence):com.amazon.ion.IonType");
    }

    public static final String getTokenName(int i2) {
        switch (i2) {
            case -1:
                return "TOKEN_ERROR";
            case 0:
                return "TOKEN_EOF";
            case 1:
                return "TOKEN_UNKNOWN_NUMERIC";
            case 2:
                return "TOKEN_INT";
            case 3:
                return "TOKEN_HEX";
            case 4:
                return "TOKEN_DECIMAL";
            case 5:
                return "TOKEN_FLOAT";
            case 6:
                return "TOKEN_FLOAT_INF";
            case 7:
                return "TOKEN_FLOAT_MINUS_INF";
            case 8:
                return "TOKEN_TIMESTAMP";
            case 9:
                return "TOKEN_SYMBOL_IDENTIFIER";
            case 10:
                return "TOKEN_SYMBOL_QUOTED";
            case 11:
                return "TOKEN_SYMBOL_OPERATOR";
            case 12:
                return "TOKEN_STRING_DOUBLE_QUOTE";
            case 13:
                return "TOKEN_STRING_TRIPLE_QUOTE";
            case 14:
                return "TOKEN_DOT";
            case 15:
                return "TOKEN_COMMA";
            case 16:
                return "TOKEN_COLON";
            case 17:
                return "TOKEN_DOUBLE_COLON";
            case 18:
                return "TOKEN_OPEN_PAREN";
            case 19:
                return "TOKEN_CLOSE_PAREN";
            case 20:
                return "TOKEN_OPEN_BRACE";
            case 21:
                return "TOKEN_CLOSE_BRACE";
            case 22:
                return "TOKEN_OPEN_SQUARE";
            case 23:
                return "TOKEN_CLOSE_SQUARE";
            case 24:
                return "TOKEN_OPEN_DOUBLE_BRACE";
            case 25:
                return "TOKEN_CLOSE_DOUBLE_BRACE";
            default:
                return Transition$$ExternalSyntheticLambda2.m(i2, "<invalid token ", ">");
        }
    }

    public static final int hexDigitValue(int i2) {
        if (isHexDigit(i2)) {
            return hexValue[i2];
        }
        throw new IonException(new IllegalArgumentException("character '" + ((char) i2) + "' is not a hex digit"));
    }

    private static void invalid_null_image(CharSequence charSequence) {
        throw new _Private_ScalarConversions.CantConvertException("invalid image " + charSequence.toString());
    }

    public static final IonType ion_type_of_scalar(int i2) {
        if (i2 != 2 && i2 != 3) {
            if (i2 == 4) {
                return IonType.DECIMAL;
            }
            if (i2 == 5) {
                return IonType.FLOAT;
            }
            if (i2 == 26) {
                return IonType.INT;
            }
            switch (i2) {
                case 8:
                    return IonType.TIMESTAMP;
                case 9:
                    return IonType.SYMBOL;
                case 10:
                    return IonType.SYMBOL;
                case 11:
                    return IonType.SYMBOL;
                case 12:
                    return IonType.STRING;
                case 13:
                    return IonType.STRING;
                default:
                    return null;
            }
        }
        return IonType.INT;
    }

    public static final boolean is7bitValue(int i2) {
        return (i2 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0;
    }

    public static final boolean is8bitValue(int i2) {
        return (i2 & (-256)) == 0;
    }

    public static final boolean isBinaryDigit(int i2) {
        return i2 == 48 || i2 == 49;
    }

    public static final boolean isDigit(int i2) {
        return i2 >= 48 && i2 <= 57;
    }

    public static final boolean isHexDigit(int i2) {
        return isHexDigit[i2 & 255] && is8bitValue(i2);
    }

    public static final boolean isValidEscapeStart(int i2) {
        return escapeCharactersValues[i2 & 255] != -11 && is8bitValue(i2);
    }

    public static final boolean isValidExtendedSymbolCharacter(int i2) {
        return isValidExtendedSymbolCharacter[i2 & 255] && is8bitValue(i2);
    }

    public static final boolean isValidStartSymbolCharacter(int i2) {
        return isValidStartSymbolCharacter[i2 & 255] && is8bitValue(i2);
    }

    public static final boolean isValidSymbolCharacter(int i2) {
        return isValidSymbolCharacter[i2 & 255] && is8bitValue(i2);
    }

    public static final boolean isValidTerminatingCharForInf(int i2) {
        return (is8bitValue(i2) && invalidTerminatingCharsForInf[i2 & 255]) ? false : true;
    }

    public static final boolean isWhitespace(int i2) {
        return i2 == 32 || i2 == 9 || i2 == 10 || i2 == 13;
    }

    public static int keyword(CharSequence charSequence, int i2, int i3) {
        char cCharAt = charSequence.charAt(i2);
        int i4 = i3 - i2;
        if (cCharAt == '$') {
            if (i4 <= 1) {
                return -1;
            }
            for (int i5 = i2 + 1; i5 < i3; i5++) {
                if (!isDigit(charSequence.charAt(i5))) {
                    return -1;
                }
            }
            return 17;
        }
        if (cCharAt == 'f') {
            if (i4 == 5) {
                int i6 = i2 + 1;
                if (charSequence.charAt(i6) == 'a' && charSequence.charAt(i2 + 2) == 'l' && charSequence.charAt(i2 + 3) == 's' && charSequence.charAt(i2 + 4) == 'e') {
                    return 2;
                }
                if (charSequence.charAt(i6) == 'l' && charSequence.charAt(i2 + 2) == 'o' && charSequence.charAt(i2 + 3) == 'a' && charSequence.charAt(i2 + 4) == 't') {
                    return 6;
                }
            }
            return -1;
        }
        if (cCharAt == 'i') {
            return (i4 == 3 && charSequence.charAt(i2 + 1) == 'n' && charSequence.charAt(i2 + 2) == 't') ? 5 : -1;
        }
        if (cCharAt == 'l') {
            return (i4 == 4 && charSequence.charAt(i2 + 1) == 'i' && charSequence.charAt(i2 + 2) == 's' && charSequence.charAt(i2 + 3) == 't') ? 13 : -1;
        }
        if (cCharAt == 'n') {
            if (i4 == 4) {
                if (charSequence.charAt(i2 + 1) == 'u' && charSequence.charAt(i2 + 2) == 'l' && charSequence.charAt(i2 + 3) == 'l') {
                    return 3;
                }
            } else if (i4 == 3 && charSequence.charAt(i2 + 1) == 'a' && charSequence.charAt(i2 + 2) == 'n') {
                return 16;
            }
            return -1;
        }
        if (cCharAt == 's') {
            if (i4 == 4) {
                if (charSequence.charAt(i2 + 1) == 'e' && charSequence.charAt(i2 + 2) == 'x' && charSequence.charAt(i2 + 3) == 'p') {
                    return 14;
                }
            } else if (i4 == 6) {
                int i7 = i2 + 1;
                if (charSequence.charAt(i7) == 't' && charSequence.charAt(i2 + 2) == 'r') {
                    int i8 = i2 + 3;
                    if (charSequence.charAt(i8) == 'i' && charSequence.charAt(i2 + 4) == 'n' && charSequence.charAt(i2 + 5) == 'g') {
                        return 10;
                    }
                    return (charSequence.charAt(i8) == 'u' && charSequence.charAt(i2 + 4) == 'c' && charSequence.charAt(i2 + 5) == 't') ? 15 : -1;
                }
                if (charSequence.charAt(i7) == 'y' && charSequence.charAt(i2 + 2) == 'm' && charSequence.charAt(i2 + 3) == 'b' && charSequence.charAt(i2 + 4) == 'o' && charSequence.charAt(i2 + 5) == 'l') {
                    return 9;
                }
            }
            return -1;
        }
        if (cCharAt != 't') {
            switch (cCharAt) {
                case 'b':
                    if (i4 == 4) {
                        int i9 = i2 + 1;
                        if (charSequence.charAt(i9) == 'o' && charSequence.charAt(i2 + 2) == 'o' && charSequence.charAt(i2 + 3) == 'l') {
                            return 4;
                        }
                        if (charSequence.charAt(i9) == 'l' && charSequence.charAt(i2 + 2) == 'o' && charSequence.charAt(i2 + 3) == 'b') {
                            return 11;
                        }
                    }
                    return -1;
                case 'c':
                    return (i4 == 4 && charSequence.charAt(i2 + 1) == 'l' && charSequence.charAt(i2 + 2) == 'o' && charSequence.charAt(i2 + 3) == 'b') ? 12 : -1;
                case 'd':
                    return (i4 == 7 && charSequence.charAt(i2 + 1) == 'e' && charSequence.charAt(i2 + 2) == 'c' && charSequence.charAt(i2 + 3) == 'i' && charSequence.charAt(i2 + 4) == 'm' && charSequence.charAt(i2 + 5) == 'a' && charSequence.charAt(i2 + 6) == 'l') ? 7 : -1;
                default:
                    return -1;
            }
        }
        if (i4 == 4) {
            if (charSequence.charAt(i2 + 1) == 'r' && charSequence.charAt(i2 + 2) == 'u' && charSequence.charAt(i2 + 3) == 'e') {
                return 1;
            }
        } else if (i4 == 9 && charSequence.charAt(i2 + 1) == 'i' && charSequence.charAt(i2 + 2) == 'm' && charSequence.charAt(i2 + 3) == 'e' && charSequence.charAt(i2 + 4) == 's' && charSequence.charAt(i2 + 5) == 't' && charSequence.charAt(i2 + 6) == 'a' && charSequence.charAt(i2 + 7) == 'm' && charSequence.charAt(i2 + 8) == 'p') {
            return 8;
        }
        return -1;
    }

    private static boolean[] makeBase64Array() {
        boolean[] zArr = new boolean[256];
        for (int i2 = 48; i2 <= 57; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 97; i3 <= 122; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 65; i4 <= 90; i4++) {
            zArr[i4] = true;
        }
        zArr[43] = true;
        zArr[47] = true;
        return zArr;
    }

    public static final String[] makeEscapeCharacterImageArray() {
        String[] strArr = new String[256];
        for (int i2 = 0; i2 < 256; i2++) {
            strArr[i2] = null;
        }
        strArr[48] = "\\0";
        strArr[97] = "\\a";
        strArr[98] = "\\b";
        strArr[116] = "\\t";
        strArr[110] = "\\n";
        strArr[102] = "\\f";
        strArr[114] = "\\r";
        strArr[118] = "\\v";
        strArr[34] = "\\\"";
        strArr[39] = "\\'";
        strArr[63] = "\\?";
        strArr[92] = "\\\\";
        strArr[47] = "\\/";
        return strArr;
    }

    private static final int[] makeEscapeCharacterValuesArray() {
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = -11;
        }
        iArr[48] = 0;
        iArr[97] = 7;
        iArr[98] = 8;
        iArr[116] = 9;
        iArr[110] = 10;
        iArr[102] = 12;
        iArr[114] = 13;
        iArr[118] = 11;
        iArr[34] = 34;
        iArr[39] = 39;
        iArr[63] = 63;
        iArr[92] = 92;
        iArr[47] = 47;
        iArr[10] = -12;
        iArr[13] = -13;
        iArr[120] = -16;
        iArr[117] = -14;
        iArr[85] = -15;
        return iArr;
    }

    private static final boolean[] makeHexDigitTestArray(int[] iArr) {
        boolean[] zArr = new boolean[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            zArr[i2] = iArr[i2] >= 0;
        }
        return zArr;
    }

    private static final int[] makeHexValueArray() {
        int[] iArr = new int[256];
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = -1;
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            iArr[i3] = i3 - 48;
        }
        for (int i4 = 97; i4 <= 102; i4++) {
            iArr[i4] = i4 - 87;
        }
        for (int i5 = 65; i5 <= 70; i5++) {
            iArr[i5] = i5 - 55;
        }
        return iArr;
    }

    private static final boolean[] makeInvalidTerminatingCharsForInfArray() {
        boolean[] zArr = new boolean[256];
        for (int i2 = 97; i2 <= 122; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            zArr[i4] = true;
        }
        zArr[36] = true;
        zArr[95] = true;
        return zArr;
    }

    private static final boolean[] makeIsValidExtendedSymbolCharacterArray() {
        boolean[] zArr = new boolean[256];
        zArr[33] = true;
        zArr[35] = true;
        zArr[37] = true;
        zArr[38] = true;
        zArr[42] = true;
        zArr[43] = true;
        zArr[45] = true;
        zArr[46] = true;
        zArr[47] = true;
        zArr[59] = true;
        zArr[60] = true;
        zArr[61] = true;
        zArr[62] = true;
        zArr[63] = true;
        zArr[64] = true;
        zArr[94] = true;
        zArr[96] = true;
        zArr[124] = true;
        zArr[126] = true;
        return zArr;
    }

    private static final boolean[] makeIsValidStartSymbolCharacterArray() {
        boolean[] zArr = new boolean[256];
        for (int i2 = 97; i2 <= 122; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            zArr[i3] = true;
        }
        zArr[36] = true;
        zArr[95] = true;
        return zArr;
    }

    private static final boolean[] makeIsValidSymbolCharacterArray() {
        boolean[] zArr = new boolean[256];
        for (int i2 = 97; i2 <= 122; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 48; i4 <= 57; i4++) {
            zArr[i4] = true;
        }
        zArr[36] = true;
        zArr[95] = true;
        return zArr;
    }

    public static final int[] makeTypeNameBitIndex() {
        int[] iArr = new int[TN_MAX_NAME_LENGTH * 19];
        int i2 = 0;
        while (true) {
            String[] strArr = typeNameNames;
            if (i2 >= strArr.length) {
                return iArr;
            }
            String str = strArr[i2];
            int i3 = typeNameBits[i2];
            for (int i4 = 0; i4 < str.length(); i4++) {
                typename_set_bit(iArr, i4, typeNameLetterIdx(str.charAt(i4)), i3);
            }
            i2++;
        }
    }

    public static final boolean needsClobEscape(int i2) {
        return i2 < 32 || i2 == 34 || i2 == 92 || i2 > 127;
    }

    public static final boolean needsIonEscape(EscapeType escapeType, int i2) {
        int i3 = AnonymousClass1.$SwitchMap$com$amazon$ion$impl$IonTokenConstsX$EscapeType[escapeType.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 == 2) {
            return needsStringEscape(i2);
        }
        if (i3 == 3) {
            return needsSymbolEscape(i2);
        }
        if (i3 == 4) {
            return needsClobEscape(i2);
        }
        throw new IllegalArgumentException("escapeType " + escapeType + " is unrecognized");
    }

    public static final boolean needsStringEscape(int i2) {
        return i2 < 32 || i2 == 34 || i2 == 92;
    }

    public static final boolean needsSymbolEscape(int i2) {
        return i2 < 32 || i2 == 39 || i2 == 92;
    }

    public static final int typeNameKeyWordFromMask(int i2, int i3) {
        if (i2 == KW_ALL_BITS) {
            return -1;
        }
        int i4 = 0;
        while (true) {
            int[] iArr = typeNameBits;
            if (i4 >= iArr.length) {
                return -1;
            }
            if (iArr[i4] == i2) {
                if (typeNameNames[i4].length() == i3) {
                    return typeNameKeyWordIds[i4];
                }
                return -1;
            }
            i4++;
        }
    }

    public static final int typeNameLetterIdx(int i2) {
        switch (i2) {
            case 97:
                return 1;
            case 98:
                return 2;
            case 99:
                return 3;
            case 100:
                return 4;
            case 101:
                return 5;
            case 102:
                return 6;
            case 103:
                return 7;
            case 104:
            case 106:
            case 107:
            case 113:
            case 118:
            case 119:
            default:
                return -1;
            case 105:
                return 8;
            case 108:
                return 9;
            case 109:
                return 10;
            case 110:
                return 11;
            case 111:
                return 12;
            case 112:
                return 13;
            case 114:
                return 14;
            case 115:
                return 15;
            case 116:
                return 16;
            case 117:
                return 17;
            case 120:
                return 18;
            case 121:
                return 19;
        }
    }

    public static final int typeNamePossibilityMask(int i2, int i3) {
        return TypeNameBitIndex[((i2 * 19) + i3) - 1];
    }

    private static final void typename_set_bit(int[] iArr, int i2, int i3, int i4) {
        int i5 = ((i2 * 19) + i3) - 1;
        iArr[i5] = iArr[i5] | i4;
    }
}
