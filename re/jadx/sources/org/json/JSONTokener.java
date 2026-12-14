package org.json;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes21.dex */
public class JSONTokener {
    private long character;
    private long characterPreviousLine;
    private boolean eof;
    private long index;
    private long line;
    private char previous;
    private final Reader reader;
    private boolean usePrevious;

    public JSONTokener(InputStream inputStream) {
        this(new InputStreamReader(inputStream, Charset.forName("UTF-8")));
    }

    public JSONTokener(Reader reader) {
        this.reader = reader.markSupported() ? reader : new BufferedReader(reader);
        this.eof = false;
        this.usePrevious = false;
        this.previous = (char) 0;
        this.index = 0L;
        this.character = 1L;
        this.characterPreviousLine = 0L;
        this.line = 1L;
    }

    public JSONTokener(String str) {
        this(new StringReader(str));
    }

    private void decrementIndexes() {
        this.index--;
        char c2 = this.previous;
        if (c2 == '\r' || c2 == '\n') {
            this.line--;
            this.character = this.characterPreviousLine;
        } else {
            long j2 = this.character;
            if (j2 > 0) {
                this.character = j2 - 1;
            }
        }
    }

    public static int dehexchar(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'A' && c2 <= 'F') {
            return c2 - '7';
        }
        if (c2 < 'a' || c2 > 'f') {
            return -1;
        }
        return c2 - 'W';
    }

    private void incrementIndexes(int i2) {
        if (i2 > 0) {
            this.index++;
            if (i2 == 13) {
                this.line++;
                this.characterPreviousLine = this.character;
                this.character = 0L;
            } else {
                if (i2 != 10) {
                    this.character++;
                    return;
                }
                if (this.previous != '\r') {
                    this.line++;
                    this.characterPreviousLine = this.character;
                }
                this.character = 0L;
            }
        }
    }

    public void back() throws JSONException {
        if (this.usePrevious || this.index <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        decrementIndexes();
        this.usePrevious = true;
        this.eof = false;
    }

    public void close() throws IOException {
        Reader reader = this.reader;
        if (reader != null) {
            reader.close();
        }
    }

    public boolean end() {
        return this.eof && !this.usePrevious;
    }

    public char getPrevious() {
        return this.previous;
    }

    public boolean more() throws JSONException {
        if (this.usePrevious) {
            return true;
        }
        try {
            this.reader.mark(1);
            try {
                if (this.reader.read() <= 0) {
                    this.eof = true;
                    return false;
                }
                this.reader.reset();
                return true;
            } catch (IOException e2) {
                throw new JSONException("Unable to read the next character from the stream", e2);
            }
        } catch (IOException e3) {
            throw new JSONException("Unable to preserve stream position", e3);
        }
    }

    public char next() throws JSONException {
        int i2;
        if (this.usePrevious) {
            this.usePrevious = false;
            i2 = this.previous;
        } else {
            try {
                i2 = this.reader.read();
            } catch (IOException e2) {
                throw new JSONException(e2);
            }
        }
        if (i2 <= 0) {
            this.eof = true;
            return (char) 0;
        }
        incrementIndexes(i2);
        char c2 = (char) i2;
        this.previous = c2;
        return c2;
    }

    public char next(char c2) throws JSONException {
        char next = next();
        if (next == c2) {
            return next;
        }
        if (next <= 0) {
            throw syntaxError("Expected '" + c2 + "' and instead saw ''");
        }
        throw syntaxError("Expected '" + c2 + "' and instead saw '" + next + "'");
    }

    public String next(int i2) throws JSONException {
        if (i2 == 0) {
            return "";
        }
        char[] cArr = new char[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            cArr[i3] = next();
            if (end()) {
                throw syntaxError("Substring bounds error");
            }
        }
        return new String(cArr);
    }

    public char nextClean() throws JSONException {
        char next;
        do {
            next = next();
            if (next == 0) {
                break;
            }
        } while (next <= ' ');
        return next;
    }

    public Object nextSimpleValue(char c2) {
        if (c2 == '\"' || c2 == '\'') {
            return nextString(c2);
        }
        StringBuilder sb = new StringBuilder();
        while (c2 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c2) < 0) {
            sb.append(c2);
            c2 = next();
        }
        if (!this.eof) {
            back();
        }
        String strTrim = sb.toString().trim();
        if ("".equals(strTrim)) {
            throw syntaxError("Missing value");
        }
        return JSONObject.stringToValue(strTrim);
    }

    public String nextString(char c2) throws JSONException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            char next = next();
            if (next == 0 || next == '\n' || next == '\r') {
                break;
            }
            if (next == '\\') {
                char next2 = next();
                if (next2 == '\"' || next2 == '\'' || next2 == '/' || next2 == '\\') {
                    sb.append(next2);
                } else if (next2 == 'b') {
                    sb.append('\b');
                } else if (next2 == 'f') {
                    sb.append('\f');
                } else if (next2 == 'n') {
                    sb.append('\n');
                } else if (next2 == 'r') {
                    sb.append('\r');
                } else if (next2 == 't') {
                    sb.append('\t');
                } else {
                    if (next2 != 'u') {
                        throw syntaxError("Illegal escape.");
                    }
                    try {
                        sb.append((char) Integer.parseInt(next(4), 16));
                    } catch (NumberFormatException e2) {
                        throw syntaxError("Illegal escape.", e2);
                    }
                }
            } else {
                if (next == c2) {
                    return sb.toString();
                }
                sb.append(next);
            }
        }
        throw syntaxError("Unterminated string");
    }

    public String nextTo(char c2) throws JSONException {
        char next;
        StringBuilder sb = new StringBuilder();
        while (true) {
            next = next();
            if (next == c2 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            sb.append(next);
        }
        if (next != 0) {
            back();
        }
        return sb.toString().trim();
    }

    public String nextTo(String str) throws JSONException {
        char next;
        StringBuilder sb = new StringBuilder();
        while (true) {
            next = next();
            if (str.indexOf(next) >= 0 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            sb.append(next);
        }
        if (next != 0) {
            back();
        }
        return sb.toString().trim();
    }

    public Object nextValue() throws JSONException {
        char cNextClean = nextClean();
        if (cNextClean == '[') {
            back();
            try {
                return new JSONArray(this);
            } catch (StackOverflowError e2) {
                throw new JSONException("JSON Array or Object depth too large to process.", e2);
            }
        }
        if (cNextClean != '{') {
            return nextSimpleValue(cNextClean);
        }
        back();
        try {
            return new JSONObject(this);
        } catch (StackOverflowError e3) {
            throw new JSONException("JSON Array or Object depth too large to process.", e3);
        }
    }

    public char skipTo(char c2) throws JSONException {
        char next;
        try {
            long j2 = this.index;
            long j3 = this.character;
            long j4 = this.line;
            this.reader.mark(1000000);
            do {
                next = next();
                if (next == 0) {
                    this.reader.reset();
                    this.index = j2;
                    this.character = j3;
                    this.line = j4;
                    return (char) 0;
                }
            } while (next != c2);
            this.reader.mark(1);
            back();
            return next;
        } catch (IOException e2) {
            throw new JSONException(e2);
        }
    }

    public JSONException syntaxError(String str) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(toString());
        return new JSONException(sbM.toString());
    }

    public JSONException syntaxError(String str, Throwable th) {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(toString());
        return new JSONException(sbM.toString(), th);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(" at ");
        sb.append(this.index);
        sb.append(" [character ");
        sb.append(this.character);
        sb.append(" line ");
        return PendingValue$$ExternalSyntheticOutline0.m(this.line, "]", sb);
    }
}
