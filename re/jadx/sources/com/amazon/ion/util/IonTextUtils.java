package com.amazon.ion.util;

import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline0;
import com.amazon.ion.SymbolToken;
import com.amazon.ion.impl._Private_IonConstants;
import com.amazon.ion.impl._Private_IonTextAppender;
import com.amazon.ion.impl._Private_IonTextWriterBuilder;
import java.io.IOException;
import java.math.BigDecimal;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes24.dex */
public class IonTextUtils {

    public enum EscapeMode {
        JSON,
        ION_SYMBOL,
        ION_STRING,
        ION_LONG_STRING
    }

    public enum SymbolVariant {
        IDENTIFIER,
        OPERATOR,
        QUOTED
    }

    public static boolean isAllWhitespace(CharSequence charSequence) {
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (!isWhitespace(Character.codePointAt(charSequence, i2))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isDigit(int i2, int i3) {
        switch (i2) {
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                return i3 == 8 || i3 == 10 || i3 == 16;
            case 56:
            case 57:
                return i3 == 10 || i3 == 16;
            default:
                switch (i2) {
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                    case 69:
                    case 70:
                        break;
                    default:
                        switch (i2) {
                            case 97:
                            case 98:
                            case 99:
                            case 100:
                            case 101:
                            case 102:
                                break;
                            default:
                                return false;
                        }
                        break;
                }
                return i3 == 16;
        }
    }

    public static boolean isIdentifierPart(int i2) {
        return _Private_IonTextAppender.isIdentifierPart(i2);
    }

    public static boolean isIdentifierStart(int i2) {
        return _Private_IonTextAppender.isIdentifierStart(i2);
    }

    public static boolean isNumericStop(int i2) {
        if (i2 == -1 || i2 == 13 || i2 == 32 || i2 == 34 || i2 == 44 || i2 == 91 || i2 == 93 || i2 == 123 || i2 == 125 || i2 == 9 || i2 == 10) {
            return true;
        }
        switch (i2) {
            case 39:
            case 40:
            case 41:
                return true;
            default:
                return false;
        }
    }

    public static boolean isOperatorPart(int i2) {
        return _Private_IonTextAppender.isOperatorPart(i2);
    }

    public static boolean isWhitespace(int i2) {
        return i2 == 9 || i2 == 10 || i2 == 13 || i2 == 32;
    }

    public static String printBlob(byte[] bArr) {
        if (bArr == null) {
            return "null.blob";
        }
        StringBuilder sb = new StringBuilder(64);
        try {
            printBlob(sb, bArr);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printBlob(Appendable appendable, byte[] bArr) throws IOException {
        if (bArr == null) {
            appendable.append("null.blob");
        } else {
            _Private_IonTextAppender.forAppendable(appendable).printBlob(_Private_IonTextWriterBuilder.STANDARD, bArr, 0, bArr.length);
        }
    }

    public static String printClob(byte[] bArr) {
        if (bArr == null) {
            return "null.clob";
        }
        StringBuilder sb = new StringBuilder(64);
        try {
            printClob(sb, bArr);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printClob(Appendable appendable, byte[] bArr) throws IOException {
        if (bArr == null) {
            appendable.append("null.clob");
        } else {
            _Private_IonTextAppender.forAppendable(appendable).printClob(_Private_IonTextWriterBuilder.STANDARD, bArr, 0, bArr.length);
        }
    }

    private static void printCodePoint(Appendable appendable, int i2, EscapeMode escapeMode) throws IOException {
        if (i2 == 0) {
            appendable.append(escapeMode == EscapeMode.JSON ? "\\u0000" : "\\0");
            return;
        }
        if (i2 != 34) {
            if (i2 != 39) {
                if (i2 == 92) {
                    appendable.append("\\\\");
                    return;
                }
                switch (i2) {
                    case 7:
                        appendable.append(escapeMode == EscapeMode.JSON ? "\\u0007" : "\\a");
                        break;
                    case 8:
                        appendable.append("\\b");
                        break;
                    case 9:
                        appendable.append("\\t");
                        break;
                    case 10:
                        if (escapeMode != EscapeMode.ION_LONG_STRING) {
                            appendable.append("\\n");
                        } else {
                            appendable.append('\n');
                        }
                        break;
                    case 11:
                        appendable.append(escapeMode == EscapeMode.JSON ? "\\u000b" : "\\v");
                        break;
                    case 12:
                        appendable.append("\\f");
                        break;
                    case 13:
                        appendable.append("\\r");
                        break;
                }
                return;
            }
            if (escapeMode == EscapeMode.ION_SYMBOL || escapeMode == EscapeMode.ION_LONG_STRING) {
                appendable.append("\\'");
                return;
            }
        } else if (escapeMode == EscapeMode.JSON || escapeMode == EscapeMode.ION_STRING) {
            appendable.append("\\\"");
            return;
        }
        if (i2 < 32) {
            if (escapeMode == EscapeMode.JSON) {
                printCodePointAsFourHexDigits(appendable, i2);
                return;
            } else {
                printCodePointAsTwoHexDigits(appendable, i2);
                return;
            }
        }
        if (i2 < 127) {
            appendable.append((char) i2);
            return;
        }
        if (i2 <= 255) {
            if (escapeMode == EscapeMode.JSON) {
                printCodePointAsFourHexDigits(appendable, i2);
                return;
            } else {
                printCodePointAsTwoHexDigits(appendable, i2);
                return;
            }
        }
        if (i2 <= 65535) {
            printCodePointAsFourHexDigits(appendable, i2);
        } else if (escapeMode == EscapeMode.JSON) {
            printCodePointAsSurrogatePairHexDigits(appendable, i2);
        } else {
            printCodePointAsEightHexDigits(appendable, i2);
        }
    }

    private static void printCodePointAsEightHexDigits(Appendable appendable, int i2) throws IOException {
        String hexString = Integer.toHexString(i2);
        appendable.append("\\U");
        appendable.append(_Private_IonTextAppender.ZERO_PADDING[8 - hexString.length()]);
        appendable.append(hexString);
    }

    private static void printCodePointAsFourHexDigits(Appendable appendable, int i2) throws IOException {
        String hexString = Integer.toHexString(i2);
        appendable.append("\\u");
        appendable.append(_Private_IonTextAppender.ZERO_PADDING[4 - hexString.length()]);
        appendable.append(hexString);
    }

    public static String printCodePointAsString(int i2) {
        StringBuilder sb = new StringBuilder(12);
        sb.append('\"');
        try {
            printStringCodePoint(sb, i2);
            sb.append('\"');
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    private static void printCodePointAsSurrogatePairHexDigits(Appendable appendable, int i2) throws IOException {
        for (char c2 : Character.toChars(i2)) {
            printCodePointAsFourHexDigits(appendable, c2);
        }
    }

    private static void printCodePointAsTwoHexDigits(Appendable appendable, int i2) throws IOException {
        String hexString = Integer.toHexString(i2);
        appendable.append("\\x");
        if (hexString.length() < 2) {
            appendable.append(_Private_IonTextAppender.ZERO_PADDING[2 - hexString.length()]);
        }
        appendable.append(hexString);
    }

    private static void printCodePoints(Appendable appendable, CharSequence charSequence, EscapeMode escapeMode) throws IOException {
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            int iCharAt = charSequence.charAt(i2);
            if (_Private_IonConstants.isHighSurrogate(iCharAt)) {
                i2++;
                if (i2 < length) {
                    char cCharAt = charSequence.charAt(i2);
                    if (_Private_IonConstants.isLowSurrogate(cCharAt)) {
                        iCharAt = _Private_IonConstants.makeUnicodeScalar(iCharAt, cCharAt);
                    }
                }
                throw new IllegalArgumentException("text is invalid UTF-16. It contains an unmatched high surrogate 0x" + Integer.toHexString(iCharAt) + " at index " + i2);
            }
            if (_Private_IonConstants.isLowSurrogate(iCharAt)) {
                throw new IllegalArgumentException("text is invalid UTF-16. It contains an unmatched low surrogate 0x" + Integer.toHexString(iCharAt) + " at index " + i2);
            }
            printCodePoint(appendable, iCharAt, escapeMode);
            i2++;
        }
    }

    public static String printDecimal(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return "null.decimal";
        }
        StringBuilder sb = new StringBuilder(64);
        try {
            printDecimal(sb, bigDecimal);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printDecimal(Appendable appendable, BigDecimal bigDecimal) throws IOException {
        _Private_IonTextAppender.forAppendable(appendable).printDecimal(_Private_IonTextWriterBuilder.STANDARD, bigDecimal);
    }

    public static String printFloat(double d2) {
        StringBuilder sb = new StringBuilder(64);
        try {
            printFloat(sb, d2);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static String printFloat(Double d2) {
        return d2 == null ? "null.float" : printFloat(d2.doubleValue());
    }

    public static void printFloat(Appendable appendable, double d2) throws IOException {
        _Private_IonTextAppender.forAppendable(appendable).printFloat(_Private_IonTextWriterBuilder.STANDARD, d2);
    }

    public static void printFloat(Appendable appendable, Double d2) throws IOException {
        _Private_IonTextAppender.forAppendable(appendable).printFloat(_Private_IonTextWriterBuilder.STANDARD, d2);
    }

    public static void printJsonCodePoint(Appendable appendable, int i2) throws IOException {
        printCodePoint(appendable, i2, EscapeMode.JSON);
    }

    public static void printJsonString(Appendable appendable, CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            appendable.append("null");
            return;
        }
        appendable.append('\"');
        printCodePoints(appendable, charSequence, EscapeMode.JSON);
        appendable.append('\"');
    }

    public static String printLongString(CharSequence charSequence) {
        if (charSequence == null) {
            return "null.string";
        }
        if (charSequence.length() == 0) {
            return "''''''";
        }
        StringBuilder sb = new StringBuilder(charSequence.length() + 6);
        try {
            printLongString(sb, charSequence);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printLongString(Appendable appendable, CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            appendable.append("null.string");
            return;
        }
        appendable.append("'''");
        printCodePoints(appendable, charSequence, EscapeMode.ION_LONG_STRING);
        appendable.append("'''");
    }

    public static String printQuotedSymbol(CharSequence charSequence) {
        if (charSequence == null) {
            return "null.symbol";
        }
        StringBuilder sb = new StringBuilder(charSequence.length() + 2);
        try {
            printQuotedSymbol(sb, charSequence);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printQuotedSymbol(Appendable appendable, CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            appendable.append("null.symbol");
            return;
        }
        appendable.append('\'');
        printCodePoints(appendable, charSequence, EscapeMode.ION_SYMBOL);
        appendable.append('\'');
    }

    public static String printString(CharSequence charSequence) {
        if (charSequence == null) {
            return "null.string";
        }
        if (charSequence.length() == 0) {
            return "\"\"";
        }
        StringBuilder sb = new StringBuilder(charSequence.length() + 2);
        try {
            printString(sb, charSequence);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printString(Appendable appendable, CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            appendable.append("null.string");
            return;
        }
        appendable.append('\"');
        printCodePoints(appendable, charSequence, EscapeMode.ION_STRING);
        appendable.append('\"');
    }

    public static void printStringCodePoint(Appendable appendable, int i2) throws IOException {
        printCodePoint(appendable, i2, EscapeMode.ION_STRING);
    }

    public static String printSymbol(SymbolToken symbolToken) {
        return AudioConfigUtil$$ExternalSyntheticOutline0.m(symbolToken.getSid(), "{$", symbolToken.getText(), ":", VectorFormat.DEFAULT_SUFFIX);
    }

    public static String printSymbol(CharSequence charSequence) {
        if (charSequence == null) {
            return "null.symbol";
        }
        StringBuilder sb = new StringBuilder(charSequence.length() + 2);
        try {
            printSymbol(sb, charSequence);
            return sb.toString();
        } catch (IOException e2) {
            throw new Error(e2);
        }
    }

    public static void printSymbol(Appendable appendable, CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            appendable.append("null.symbol");
        } else if (_Private_IonTextAppender.symbolNeedsQuoting(charSequence, true)) {
            printQuotedSymbol(appendable, charSequence);
        } else {
            appendable.append(charSequence);
        }
    }

    public static void printSymbolCodePoint(Appendable appendable, int i2) throws IOException {
        printCodePoint(appendable, i2, EscapeMode.ION_SYMBOL);
    }

    public static SymbolVariant symbolVariant(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0 || _Private_IonTextAppender.isIdentifierKeyword(charSequence)) {
            return SymbolVariant.QUOTED;
        }
        int i2 = 0;
        char cCharAt = charSequence.charAt(0);
        if (!isIdentifierStart(cCharAt)) {
            if (!isOperatorPart(cCharAt)) {
                return SymbolVariant.QUOTED;
            }
            while (i2 < length) {
                if (!isOperatorPart(charSequence.charAt(i2))) {
                    return SymbolVariant.QUOTED;
                }
                i2++;
            }
            return SymbolVariant.OPERATOR;
        }
        while (i2 < length) {
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt2 == '\'' || cCharAt2 < ' ' || cCharAt2 > '~' || !isIdentifierPart(cCharAt2)) {
                return SymbolVariant.QUOTED;
            }
            i2++;
        }
        return SymbolVariant.IDENTIFIER;
    }
}
