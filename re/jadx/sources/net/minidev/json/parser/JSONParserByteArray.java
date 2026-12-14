package net.minidev.json.parser;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes20.dex */
public final class JSONParserByteArray extends JSONParserMemory {
    public byte[] in;

    @Override // net.minidev.json.parser.JSONParserMemory
    public final void extractString(int i2, int i3) {
        this.xs = new String(this.in, i2, i3 - i2, StandardCharsets.UTF_8);
    }

    @Override // net.minidev.json.parser.JSONParserMemory
    public final void extractStringTrim(int i2, int i3) {
        byte[] bArr = this.in;
        while (i2 < i3 && bArr[i2] <= 32) {
            i2++;
        }
        while (i2 < i3 && bArr[i3 - 1] <= 32) {
            i3--;
        }
        this.xs = new String(this.in, i2, i3 - i2, StandardCharsets.UTF_8);
    }

    @Override // net.minidev.json.parser.JSONParserMemory
    public final int indexOf(char c2, int i2) {
        while (i2 < this.len) {
            if (this.in[i2] == ((byte) c2)) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void read() {
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 >= this.len) {
            this.f9018c = (char) 26;
        } else {
            this.f9018c = (char) this.in[i2];
        }
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readNoEnd() throws ParseException {
        int i2 = this.pos + 1;
        this.pos = i2;
        if (i2 < this.len) {
            this.f9018c = (char) this.in[i2];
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
            this.f9018c = (char) this.in[i2];
        }
    }
}
