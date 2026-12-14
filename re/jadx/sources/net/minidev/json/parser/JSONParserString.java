package net.minidev.json.parser;

/* JADX INFO: loaded from: classes20.dex */
public final class JSONParserString extends JSONParserMemory {
    public String in;

    @Override // net.minidev.json.parser.JSONParserMemory
    public final void extractString(int i2, int i3) {
        this.xs = this.in.substring(i2, i3);
    }

    @Override // net.minidev.json.parser.JSONParserMemory
    public final void extractStringTrim(int i2, int i3) {
        while (i2 < i3 - 1 && Character.isWhitespace(this.in.charAt(i2))) {
            i2++;
        }
        while (true) {
            int i4 = i3 - 1;
            if (i4 <= i2 || !Character.isWhitespace(this.in.charAt(i4))) {
                break;
            } else {
                i3--;
            }
        }
        extractString(i2, i3);
    }

    @Override // net.minidev.json.parser.JSONParserMemory
    public final int indexOf(char c2, int i2) {
        return this.in.indexOf(c2, i2);
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void read() {
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 >= this.len) {
            this.f9018c = (char) 26;
        } else {
            this.f9018c = this.in.charAt(i2);
        }
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readNoEnd() throws ParseException {
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 < this.len) {
            this.f9018c = this.in.charAt(i2);
        } else {
            this.f9018c = (char) 26;
            throw new ParseException(this.pos - 1, 3, "EOF");
        }
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readS() {
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 >= this.len) {
            this.f9018c = (char) 26;
        } else {
            this.f9018c = this.in.charAt(i2);
        }
    }
}
