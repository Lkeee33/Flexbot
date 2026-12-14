package net.minidev.json.parser;

import java.io.IOException;

/* JADX INFO: loaded from: classes20.dex */
public abstract class JSONParserMemory extends JSONParserBase {
    public int len;

    public abstract void extractString(int i2, int i3);

    public abstract void extractStringTrim(int i2, int i3);

    public abstract int indexOf(char c2, int i2);

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readNQString(boolean[] zArr) throws IOException {
        int i2 = this.pos;
        skipNQString(zArr);
        extractStringTrim(i2, this.pos);
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final Object readNumber(boolean[] zArr) throws ParseException, IOException {
        int i2 = this.pos;
        read();
        skipDigits();
        char c2 = this.f9018c;
        boolean z2 = this.acceptNonQuote;
        if (c2 != '.' && c2 != 'E' && c2 != 'e') {
            skipSpace();
            char c3 = this.f9018c;
            if (c3 < 0 || c3 >= '~' || zArr[c3] || c3 == 26) {
                extractStringTrim(i2, this.pos);
                return parseNumber(this.xs);
            }
            skipNQString(zArr);
            extractStringTrim(i2, this.pos);
            if (z2) {
                return this.xs;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        if (c2 == '.') {
            read();
            skipDigits();
        }
        char c4 = this.f9018c;
        if (c4 != 'E' && c4 != 'e') {
            skipSpace();
            char c5 = this.f9018c;
            if (c5 < 0 || c5 >= '~' || zArr[c5] || c5 == 26) {
                extractStringTrim(i2, this.pos);
                return extractFloat();
            }
            skipNQString(zArr);
            extractStringTrim(i2, this.pos);
            if (z2) {
                return this.xs;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        JSONParserBase.MSB msb = this.sb;
        msb.append('E');
        read();
        char c6 = this.f9018c;
        if (c6 != '+' && c6 != '-' && (c6 < '0' || c6 > '9')) {
            skipNQString(zArr);
            extractStringTrim(i2, this.pos);
            if (!z2) {
                throw new ParseException(this.pos, 1, this.xs);
            }
            if (!this.acceptLeadinZero) {
                checkLeadinZero();
            }
            return this.xs;
        }
        msb.append(c6);
        read();
        skipDigits();
        skipSpace();
        char c7 = this.f9018c;
        if (c7 < 0 || c7 >= '~' || zArr[c7] || c7 == 26) {
            extractStringTrim(i2, this.pos);
            return extractFloat();
        }
        skipNQString(zArr);
        extractStringTrim(i2, this.pos);
        if (z2) {
            return this.xs;
        }
        throw new ParseException(this.pos, 1, this.xs);
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readString() throws ParseException, IOException {
        if (!this.acceptSimpleQuote && this.f9018c == '\'') {
            if (!this.acceptNonQuote) {
                throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
            }
            readNQString(JSONParserBase.stopAll);
            return;
        }
        int iIndexOf = indexOf(this.f9018c, this.pos + 1);
        if (iIndexOf == -1) {
            throw new ParseException(this.len, 3, null);
        }
        extractString(this.pos + 1, iIndexOf);
        if (this.xs.indexOf(92) != -1) {
            this.sb.f9020p = -1;
            readString2();
            return;
        }
        if (!this.ignoreControlChar) {
            int length = this.xs.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = this.xs.charAt(i2);
                if (cCharAt >= 0) {
                    if (cCharAt <= 31) {
                        throw new ParseException(this.pos + i2, 0, Character.valueOf(cCharAt));
                    }
                    if (cCharAt == 127 && this.reject127) {
                        throw new ParseException(this.pos + i2, 0, Character.valueOf(cCharAt));
                    }
                }
            }
        }
        this.pos = iIndexOf;
        read();
    }
}
