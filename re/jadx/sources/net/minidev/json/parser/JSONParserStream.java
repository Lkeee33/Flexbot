package net.minidev.json.parser;

import java.io.IOException;

/* JADX INFO: loaded from: classes20.dex */
public abstract class JSONParserStream extends JSONParserBase {
    @Override // net.minidev.json.parser.JSONParserBase
    public final void readNQString(boolean[] zArr) throws IOException {
        JSONParserBase.MSB msb = this.sb;
        msb.f9020p = -1;
        skipNQString(zArr);
        this.xs = msb.toString().trim();
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final Object readNumber(boolean[] zArr) throws ParseException, IOException {
        JSONParserBase.MSB msb = this.sb;
        msb.f9020p = -1;
        msb.append(this.f9018c);
        read();
        skipDigits();
        char c2 = this.f9018c;
        boolean z2 = this.acceptNonQuote;
        if (c2 != '.' && c2 != 'E' && c2 != 'e') {
            skipSpace();
            char c3 = this.f9018c;
            if (c3 < 0 || c3 >= '~' || zArr[c3] || c3 == 26) {
                String strTrim = msb.toString().trim();
                this.xs = strTrim;
                return parseNumber(strTrim);
            }
            skipNQString(zArr);
            String strTrim2 = msb.toString().trim();
            this.xs = strTrim2;
            if (z2) {
                return strTrim2;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        if (c2 == '.') {
            msb.append(c2);
            read();
            skipDigits();
        }
        char c4 = this.f9018c;
        if (c4 != 'E' && c4 != 'e') {
            skipSpace();
            char c5 = this.f9018c;
            if (c5 < 0 || c5 >= '~' || zArr[c5] || c5 == 26) {
                this.xs = msb.toString().trim();
                return extractFloat();
            }
            skipNQString(zArr);
            String strTrim3 = msb.toString().trim();
            this.xs = strTrim3;
            if (z2) {
                return strTrim3;
            }
            throw new ParseException(this.pos, 1, this.xs);
        }
        msb.append('E');
        read();
        char c6 = this.f9018c;
        if (c6 != '+' && c6 != '-' && (c6 < '0' || c6 > '9')) {
            skipNQString(zArr);
            this.xs = msb.toString().trim();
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
            this.xs = msb.toString().trim();
            return extractFloat();
        }
        skipNQString(zArr);
        String strTrim4 = msb.toString().trim();
        this.xs = strTrim4;
        if (z2) {
            return strTrim4;
        }
        throw new ParseException(this.pos, 1, this.xs);
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readString() throws ParseException, IOException {
        if (this.acceptSimpleQuote || this.f9018c != '\'') {
            this.sb.f9020p = -1;
            readString2();
        } else {
            if (!this.acceptNonQuote) {
                throw new ParseException(this.pos, 0, Character.valueOf(this.f9018c));
            }
            readNQString(JSONParserBase.stopAll);
        }
    }
}
