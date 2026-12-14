package net.minidev.json.parser;

import androidx.collection.SieveCacheKt;
import com.google.android.material.internal.ViewUtils;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import net.minidev.json.writer.JsonReaderI;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: loaded from: classes20.dex */
public abstract class JSONParserBase {
    public static final byte EOI = 26;
    protected static final char MAX_STOP = '~';
    protected static boolean[] stopAll;
    protected static boolean[] stopArray;
    protected static boolean[] stopKey;
    protected static boolean[] stopValue;
    protected static boolean[] stopX;
    public final boolean acceptLeadinZero;
    public final boolean acceptNaN;
    public final boolean acceptNonQuote;
    public final boolean acceptSimpleQuote;
    public final boolean acceptUselessComma;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public char f9018c;
    public final boolean checkTaillingData;
    public final boolean checkTaillingSpace;
    public final boolean ignoreControlChar;
    public String lastKey;
    public int pos;
    public final boolean reject127;
    public final MSB sb;
    public final boolean unrestictBigDigit;
    public final boolean useHiPrecisionFloat;
    public final boolean useIntegerStorage;
    public Object xo;
    public String xs;

    public static class MSB {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public char[] f9019b;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f9020p;

        public final void append(char c2) {
            int i2 = this.f9020p + 1;
            this.f9020p = i2;
            char[] cArr = this.f9019b;
            if (cArr.length <= i2) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f9019b = cArr2;
            }
            this.f9019b[this.f9020p] = c2;
        }

        public final String toString() {
            return new String(this.f9019b, 0, this.f9020p + 1);
        }
    }

    static {
        boolean[] zArr = new boolean[126];
        stopAll = zArr;
        boolean[] zArr2 = new boolean[126];
        stopArray = zArr2;
        boolean[] zArr3 = new boolean[126];
        stopKey = zArr3;
        boolean[] zArr4 = new boolean[126];
        stopValue = zArr4;
        boolean[] zArr5 = new boolean[126];
        stopX = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public JSONParserBase(int i2) {
        MSB msb = new MSB();
        msb.f9019b = new char[15];
        msb.f9020p = -1;
        this.sb = msb;
        this.acceptNaN = (i2 & 4) > 0;
        this.acceptNonQuote = (i2 & 2) > 0;
        this.acceptSimpleQuote = (i2 & 1) > 0;
        this.ignoreControlChar = (i2 & 8) > 0;
        this.useIntegerStorage = (i2 & 16) > 0;
        this.acceptLeadinZero = (i2 & 32) > 0;
        this.acceptUselessComma = (i2 & 64) > 0;
        this.useHiPrecisionFloat = (i2 & 128) > 0;
        this.checkTaillingData = (i2 & ViewUtils.EDGE_TO_EDGE_FLAGS) != 768;
        this.checkTaillingSpace = (i2 & 512) == 0;
        this.reject127 = (i2 & 1024) > 0;
        this.unrestictBigDigit = (i2 & 2048) > 0;
    }

    public final void checkLeadinZero() throws ParseException {
        int length = this.xs.length();
        if (length == 1) {
            return;
        }
        if (length == 2) {
            if (this.xs.equals("00")) {
                throw new ParseException(this.pos, 6, this.xs);
            }
            return;
        }
        char cCharAt = this.xs.charAt(0);
        char cCharAt2 = this.xs.charAt(1);
        if (cCharAt != '-') {
            if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new ParseException(this.pos, 6, this.xs);
            }
            return;
        }
        char cCharAt3 = this.xs.charAt(2);
        if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
            throw new ParseException(this.pos, 6, this.xs);
        }
    }

    public final Number extractFloat() throws ParseException {
        if (!this.acceptLeadinZero) {
            checkLeadinZero();
        }
        try {
            if (!this.useHiPrecisionFloat) {
                return Float.valueOf(Float.parseFloat(this.xs));
            }
            if (this.xs.length() <= 18) {
                return Double.valueOf(Double.parseDouble(this.xs));
            }
            BigDecimal bigDecimal = new BigDecimal(this.xs);
            if (!this.unrestictBigDigit) {
                double d2 = Double.parseDouble(this.xs);
                if (String.valueOf(d2).equals(this.xs)) {
                    return Double.valueOf(d2);
                }
            }
            return bigDecimal;
        } catch (NumberFormatException unused) {
            throw new ParseException(this.pos, 1, this.xs);
        }
    }

    public final <T> T parse(JsonReaderI<T> jsonReaderI) throws ParseException {
        this.pos = -1;
        try {
            read();
            T t2 = (T) readFirst(jsonReaderI);
            if (this.checkTaillingData) {
                if (!this.checkTaillingSpace) {
                    skipSpace();
                }
                if (this.f9018c != 26) {
                    throw new ParseException(this.pos - 1, 1, Character.valueOf(this.f9018c));
                }
            }
            this.xs = null;
            this.xo = null;
            return t2;
        } catch (IOException e2) {
            throw new ParseException(this.pos, e2);
        }
    }

    public final Number parseNumber(String str) throws ParseException {
        int i2;
        int i3;
        int length = str.length();
        boolean z2 = false;
        char cCharAt = str.charAt(0);
        boolean z3 = this.acceptLeadinZero;
        if (cCharAt == '-') {
            if (!z3 && length >= 3 && str.charAt(1) == '0') {
                throw new ParseException(this.pos, 6, str);
            }
            i2 = 20;
            i3 = 1;
        } else {
            if (!z3 && length >= 2 && str.charAt(0) == '0') {
                throw new ParseException(this.pos, 6, str);
            }
            i2 = 19;
            i3 = 0;
        }
        int i4 = i3;
        if (length >= i2) {
            if (length > i2) {
                return new BigInteger(str, 10);
            }
            length--;
            z2 = true;
        }
        long jCharAt = 0;
        while (i3 < length) {
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i3)));
            i3++;
        }
        if (z2) {
            if (jCharAt <= -922337203685477580L) {
                if (jCharAt >= -922337203685477580L) {
                    if (i4 != 0) {
                    }
                }
                return new BigInteger(str, 10);
            }
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i3)));
        }
        boolean z4 = this.useIntegerStorage;
        if (i4 != 0) {
            return (!z4 || jCharAt < SieveCacheKt.NodeMetaAndPreviousMask) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
        }
        long j2 = -jCharAt;
        return (!z4 || j2 > SieveCacheKt.NodeLinkMask) ? Long.valueOf(j2) : Integer.valueOf((int) j2);
    }

    public abstract void read() throws IOException;

    public final <T> T readArray(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        char c2;
        Object objCreateArray = jsonReaderI.createArray();
        if (this.f9018c != '[') {
            throw new RuntimeException("Internal Error");
        }
        read();
        char c3 = this.f9018c;
        boolean z2 = this.acceptUselessComma;
        if (c3 == ',' && !z2) {
            throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
        }
        while (true) {
            boolean z3 = false;
            while (true) {
                c2 = this.f9018c;
                if (c2 != '\t' && c2 != '\n' && c2 != '\r') {
                    if (c2 == 26) {
                        throw new ParseException(this.pos - 1, 3, "EOF");
                    }
                    if (c2 != ' ') {
                        if (c2 != ',') {
                            break;
                        }
                        if (z3 && !z2) {
                            throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                        }
                        read();
                        z3 = true;
                    }
                }
                read();
            }
            if (c2 != ':') {
                if (c2 == ']') {
                    if (z3 && !z2) {
                        throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                    }
                    read();
                    return jsonReaderI.convert(objCreateArray);
                }
                if (c2 != '}') {
                    jsonReaderI.addValue(objCreateArray, readMain(jsonReaderI, stopArray));
                }
            }
            throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
        }
    }

    public final <T> T readFirst(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        while (true) {
            char c2 = this.f9018c;
            if (c2 != '\t' && c2 != '\n') {
                boolean z2 = this.acceptNonQuote;
                switch (c2) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        readString();
                        return jsonReaderI.convert(this.xs);
                    case '-':
                        Object number = readNumber(stopX);
                        this.xo = number;
                        return jsonReaderI.convert(number);
                    case 'N':
                        readNQString(stopX);
                        if (!this.acceptNaN) {
                            throw new ParseException(this.pos, 1, this.xs);
                        }
                        if (OrdinateFormat.REP_NAN.equals(this.xs)) {
                            return jsonReaderI.convert(Float.valueOf(Float.NaN));
                        }
                        if (z2) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '[':
                        return (T) readArray(jsonReaderI);
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        readNQString(stopX);
                        if ("false".equals(this.xs)) {
                            return jsonReaderI.convert(Boolean.FALSE);
                        }
                        if (z2) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 'n':
                        readNQString(stopX);
                        if ("null".equals(this.xs)) {
                            return null;
                        }
                        if (z2) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 't':
                        readNQString(stopX);
                        if ("true".equals(this.xs)) {
                            return jsonReaderI.convert(Boolean.TRUE);
                        }
                        if (z2) {
                            return jsonReaderI.convert(this.xs);
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '{':
                        return (T) readObject(jsonReaderI);
                    default:
                        switch (c2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                Object number2 = readNumber(stopX);
                                this.xo = number2;
                                return jsonReaderI.convert(number2);
                            case ':':
                                break;
                            default:
                                readNQString(stopX);
                                if (z2) {
                                    return jsonReaderI.convert(this.xs);
                                }
                                throw new ParseException(this.pos, 1, this.xs);
                        }
                        break;
                }
            }
            read();
        }
        throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
    }

    public final Object readMain(JsonReaderI<?> jsonReaderI, boolean[] zArr) throws ParseException, IOException {
        while (true) {
            char c2 = this.f9018c;
            if (c2 != '\t' && c2 != '\n') {
                boolean z2 = this.acceptNonQuote;
                switch (c2) {
                    case '\r':
                    case ' ':
                        break;
                    case '\"':
                    case '\'':
                        readString();
                        return this.xs;
                    case '-':
                        return readNumber(zArr);
                    case 'N':
                        readNQString(zArr);
                        if (!this.acceptNaN) {
                            throw new ParseException(this.pos, 1, this.xs);
                        }
                        if (OrdinateFormat.REP_NAN.equals(this.xs)) {
                            return Float.valueOf(Float.NaN);
                        }
                        if (z2) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '[':
                        return readArray(jsonReaderI.startArray(this.lastKey));
                    case ']':
                    case '}':
                        break;
                    case 'f':
                        readNQString(zArr);
                        if ("false".equals(this.xs)) {
                            return Boolean.FALSE;
                        }
                        if (z2) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 'n':
                        readNQString(zArr);
                        if ("null".equals(this.xs)) {
                            return null;
                        }
                        if (z2) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case 't':
                        readNQString(zArr);
                        if ("true".equals(this.xs)) {
                            return Boolean.TRUE;
                        }
                        if (z2) {
                            return this.xs;
                        }
                        throw new ParseException(this.pos, 1, this.xs);
                    case '{':
                        return readObject(jsonReaderI.startObject(this.lastKey));
                    default:
                        switch (c2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                return readNumber(zArr);
                            case ':':
                                break;
                            default:
                                readNQString(zArr);
                                if (z2) {
                                    return this.xs;
                                }
                                throw new ParseException(this.pos, 1, this.xs);
                        }
                        break;
                }
            }
            read();
        }
        throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
    }

    public abstract void readNQString(boolean[] zArr) throws IOException;

    public abstract void readNoEnd() throws ParseException, IOException;

    public abstract Object readNumber(boolean[] zArr) throws ParseException, IOException;

    public final <T> T readObject(JsonReaderI<T> jsonReaderI) throws ParseException, IOException {
        if (this.f9018c != '{') {
            throw new RuntimeException("Internal Error");
        }
        Object objCreateObject = jsonReaderI.createObject();
        boolean z2 = false;
        while (true) {
            read();
            char c2 = this.f9018c;
            if (c2 != '\t' && c2 != '\n' && c2 != '\r' && c2 != ' ') {
                boolean z3 = this.acceptUselessComma;
                if (c2 != ',') {
                    if (c2 == ':' || c2 == '[' || c2 == ']' || c2 == '{') {
                        break;
                    }
                    if (c2 == '}') {
                        if (z2 && !z3) {
                            throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                        }
                        read();
                        return jsonReaderI.convert(objCreateObject);
                    }
                    if (c2 == '\"' || c2 == '\'') {
                        readString();
                    } else {
                        readNQString(stopKey);
                        if (!this.acceptNonQuote) {
                            throw new ParseException(this.pos, 1, this.xs);
                        }
                    }
                    String str = this.xs;
                    skipSpace();
                    char c3 = this.f9018c;
                    if (c3 != ':') {
                        if (c3 == 26) {
                            throw new ParseException(this.pos - 1, 3, null);
                        }
                        throw new ParseException(this.pos - 1, 0, Character.valueOf(this.f9018c));
                    }
                    readNoEnd();
                    this.lastKey = str;
                    jsonReaderI.setValue(objCreateObject, readMain(jsonReaderI, stopValue), str);
                    this.lastKey = null;
                    skipSpace();
                    char c4 = this.f9018c;
                    if (c4 == '}') {
                        read();
                        return jsonReaderI.convert(objCreateObject);
                    }
                    if (c4 == 26) {
                        throw new ParseException(this.pos - 1, 3, null);
                    }
                    if (c4 != ',') {
                        throw new ParseException(this.pos - 1, 1, Character.valueOf(this.f9018c));
                    }
                } else if (z2 && !z3) {
                    throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                }
                z2 = true;
            }
        }
        throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
    }

    public abstract void readS() throws IOException;

    public abstract void readString() throws ParseException, IOException;

    public final void readString2() throws ParseException, IOException {
        char c2 = this.f9018c;
        while (true) {
            read();
            char c3 = this.f9018c;
            MSB msb = this.sb;
            if (c3 == '\"' || c3 == '\'') {
                if (c2 == c3) {
                    read();
                    this.xs = msb.toString();
                    return;
                }
                msb.append(c3);
            } else if (c3 != '\\') {
                boolean z2 = this.ignoreControlChar;
                if (c3 != 127) {
                    switch (c3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            if (!z2) {
                                throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                            }
                            continue;
                            break;
                        case 26:
                            throw new ParseException(this.pos - 1, 3, null);
                    }
                    msb.append(c3);
                } else if (z2) {
                    continue;
                } else {
                    if (this.reject127) {
                        throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
                    }
                    msb.append(c3);
                }
            } else {
                read();
                char c4 = this.f9018c;
                if (c4 == '\"') {
                    msb.append('\"');
                } else if (c4 == '\'') {
                    msb.append('\'');
                } else if (c4 == '/') {
                    msb.append('/');
                } else if (c4 == '\\') {
                    msb.append(AbstractJsonLexerKt.STRING_ESC);
                } else if (c4 == 'b') {
                    msb.append('\b');
                } else if (c4 == 'f') {
                    msb.append('\f');
                } else if (c4 == 'n') {
                    msb.append('\n');
                } else if (c4 == 'r') {
                    msb.append('\r');
                } else if (c4 == 'x') {
                    msb.append(readUnicode(2));
                } else if (c4 == 't') {
                    msb.append('\t');
                } else if (c4 == 'u') {
                    msb.append(readUnicode(4));
                }
            }
        }
    }

    public final char readUnicode(int i2) throws ParseException, IOException {
        int i3;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i4 * 16;
            read();
            char c2 = this.f9018c;
            if (c2 <= '9' && c2 >= '0') {
                i3 = c2 - '0';
            } else if (c2 <= 'F' && c2 >= 'A') {
                i3 = c2 - '7';
            } else {
                if (c2 < 'a' || c2 > 'f') {
                    if (c2 == 26) {
                        throw new ParseException(this.pos, 3, "EOF");
                    }
                    throw new ParseException(this.pos, 4, Character.valueOf(this.f9018c));
                }
                i3 = c2 - 'W';
            }
            i4 = i3 + i6;
        }
        return (char) i4;
    }

    public final void skipDigits() throws IOException {
        while (true) {
            char c2 = this.f9018c;
            if (c2 < '0' || c2 > '9') {
                return;
            } else {
                readS();
            }
        }
    }

    public final void skipNQString(boolean[] zArr) throws IOException {
        while (true) {
            char c2 = this.f9018c;
            if (c2 == 26) {
                return;
            }
            if (c2 >= 0 && c2 < '~' && zArr[c2]) {
                return;
            } else {
                readS();
            }
        }
    }

    public final void skipSpace() throws IOException {
        while (true) {
            char c2 = this.f9018c;
            if (c2 > ' ' || c2 == 26) {
                return;
            } else {
                readS();
            }
        }
    }
}
