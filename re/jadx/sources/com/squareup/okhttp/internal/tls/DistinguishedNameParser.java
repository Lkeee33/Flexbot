package com.squareup.okhttp.internal.tls;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes19.dex */
public final class DistinguishedNameParser {
    public int beg;
    public char[] chars;
    public int cur;
    public final String dn;
    public int end;
    public final int length;
    public int pos;

    public DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.dn = name;
        this.length = name.length();
    }

    public final int getByte(int i2) {
        int i3;
        int i4;
        int i5 = i2 + 1;
        int i6 = this.length;
        String str = this.dn;
        if (i5 >= i6) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.chars;
        char c2 = cArr[i2];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i3 = c2 - '7';
        }
        char c3 = cArr[i5];
        if (c3 >= '0' && c3 <= '9') {
            i4 = c3 - '0';
        } else if (c3 >= 'a' && c3 <= 'f') {
            i4 = c3 - 'W';
        } else {
            if (c3 < 'A' || c3 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i4 = c3 - '7';
        }
        return (i3 << 4) + i4;
    }

    public final char getEscaped() {
        int i2;
        int i3;
        int i4 = this.pos + 1;
        this.pos = i4;
        int i5 = this.length;
        if (i4 == i5) {
            throw new IllegalStateException("Unexpected end of DN: " + this.dn);
        }
        char c2 = this.chars[i4];
        if (c2 != ' ' && c2 != '%' && c2 != '\\' && c2 != '_' && c2 != '\"' && c2 != '#') {
            switch (c2) {
                default:
                    switch (c2) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int i6 = getByte(i4);
                            this.pos++;
                            if (i6 < 128) {
                                return (char) i6;
                            }
                            if (i6 < 192 || i6 > 247) {
                                return '?';
                            }
                            if (i6 <= 223) {
                                i2 = i6 & 31;
                                i3 = 1;
                            } else if (i6 <= 239) {
                                i2 = i6 & 15;
                                i3 = 2;
                            } else {
                                i2 = i6 & 7;
                                i3 = 3;
                            }
                            for (int i7 = 0; i7 < i3; i7++) {
                                int i8 = this.pos;
                                int i9 = i8 + 1;
                                this.pos = i9;
                                if (i9 == i5 || this.chars[i9] != '\\') {
                                    return '?';
                                }
                                int i10 = i8 + 2;
                                this.pos = i10;
                                int i11 = getByte(i10);
                                this.pos++;
                                if ((i11 & 192) != 128) {
                                    return '?';
                                }
                                i2 = (i2 << 6) + (i11 & 63);
                            }
                            return (char) i2;
                    }
                case '*':
                case '+':
                case ',':
                    return c2;
            }
        }
        return c2;
    }

    public final String nextAT() {
        int i2;
        int i3;
        int i4;
        char c2;
        int i5;
        char c3;
        char c4;
        while (true) {
            i2 = this.pos;
            i3 = this.length;
            if (i2 >= i3 || this.chars[i2] != ' ') {
                break;
            }
            this.pos = i2 + 1;
        }
        if (i2 == i3) {
            return null;
        }
        this.beg = i2;
        this.pos = i2 + 1;
        while (true) {
            i4 = this.pos;
            if (i4 >= i3 || (c4 = this.chars[i4]) == '=' || c4 == ' ') {
                break;
            }
            this.pos = i4 + 1;
        }
        String str = this.dn;
        if (i4 >= i3) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.end = i4;
        if (this.chars[i4] == ' ') {
            while (true) {
                i5 = this.pos;
                if (i5 >= i3 || (c3 = this.chars[i5]) == '=' || c3 != ' ') {
                    break;
                }
                this.pos = i5 + 1;
            }
            if (this.chars[i5] != '=' || i5 == i3) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.pos++;
        while (true) {
            int i6 = this.pos;
            if (i6 >= i3 || this.chars[i6] != ' ') {
                break;
            }
            this.pos = i6 + 1;
        }
        int i7 = this.end;
        int i8 = this.beg;
        if (i7 - i8 > 4) {
            char[] cArr = this.chars;
            if (cArr[i8 + 3] == '.' && (((c2 = cArr[i8]) == 'O' || c2 == 'o') && ((cArr[i8 + 1] == 'I' || cArr[i8 + 1] == 'i') && (cArr[i8 + 2] == 'D' || cArr[i8 + 2] == 'd')))) {
                this.beg = i8 + 4;
            }
        }
        char[] cArr2 = this.chars;
        int i9 = this.beg;
        return new String(cArr2, i9, i7 - i9);
    }
}
