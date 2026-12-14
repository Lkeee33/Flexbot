package net.minidev.json.parser;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes20.dex */
public class JSONParserReader extends JSONParserStream {
    public Reader in;

    @Override // net.minidev.json.parser.JSONParserBase
    public final void read() throws IOException {
        int i2 = this.in.read();
        this.f9018c = i2 == -1 ? (char) 26 : (char) i2;
        this.pos++;
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readNoEnd() throws ParseException, IOException {
        int i2 = this.in.read();
        if (i2 == -1) {
            throw new ParseException(this.pos - 1, 3, "EOF");
        }
        this.f9018c = (char) i2;
    }

    @Override // net.minidev.json.parser.JSONParserBase
    public final void readS() throws IOException {
        this.sb.append(this.f9018c);
        int i2 = this.in.read();
        if (i2 == -1) {
            this.f9018c = (char) 26;
        } else {
            this.f9018c = (char) i2;
            this.pos++;
        }
    }
}
