package com.nimbusds.jose.shaded.gson.stream;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.dvic.presentation.certifyrepairs.manualconfirm.ManualConfirmContractKt;
import com.nimbusds.jose.shaded.gson.Strictness;
import com.nimbusds.jose.shaded.gson.internal.JsonReaderInternalAccess;
import com.nimbusds.jose.shaded.gson.internal.TroubleshootingGuide;
import com.nimbusds.jose.shaded.gson.internal.bind.JsonTreeReader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes17.dex */
public class JsonReader implements Closeable {
    static final int BUFFER_SIZE = 1024;
    static final int DEFAULT_NESTING_LIMIT = 255;
    private static final long MIN_INCOMPLETE_INTEGER = -922337203685477580L;
    private static final int NUMBER_CHAR_DECIMAL = 3;
    private static final int NUMBER_CHAR_DIGIT = 2;
    private static final int NUMBER_CHAR_EXP_DIGIT = 7;
    private static final int NUMBER_CHAR_EXP_E = 5;
    private static final int NUMBER_CHAR_EXP_SIGN = 6;
    private static final int NUMBER_CHAR_FRACTION_DIGIT = 4;
    private static final int NUMBER_CHAR_NONE = 0;
    private static final int NUMBER_CHAR_SIGN = 1;
    private static final int PEEKED_BEGIN_ARRAY = 3;
    private static final int PEEKED_BEGIN_OBJECT = 1;
    private static final int PEEKED_BUFFERED = 11;
    private static final int PEEKED_DOUBLE_QUOTED = 9;
    private static final int PEEKED_DOUBLE_QUOTED_NAME = 13;
    private static final int PEEKED_END_ARRAY = 4;
    private static final int PEEKED_END_OBJECT = 2;
    private static final int PEEKED_EOF = 17;
    private static final int PEEKED_FALSE = 6;
    private static final int PEEKED_LONG = 15;
    private static final int PEEKED_NONE = 0;
    private static final int PEEKED_NULL = 7;
    private static final int PEEKED_NUMBER = 16;
    private static final int PEEKED_SINGLE_QUOTED = 8;
    private static final int PEEKED_SINGLE_QUOTED_NAME = 12;
    private static final int PEEKED_TRUE = 5;
    private static final int PEEKED_UNQUOTED = 10;
    private static final int PEEKED_UNQUOTED_NAME = 14;
    public final StringReader in;
    public int[] pathIndices;
    public String[] pathNames;
    public long peekedLong;
    public int peekedNumberLength;
    public String peekedString;
    public int[] stack;
    public Strictness strictness = Strictness.LEGACY_STRICT;
    public final int nestingLimit = 255;
    public final char[] buffer = new char[1024];
    public int pos = 0;
    public int limit = 0;
    public int lineNumber = 0;
    public int lineStart = 0;
    public int peeked = 0;
    public int stackSize = 1;

    static {
        JsonReaderInternalAccess.INSTANCE = new JsonReaderInternalAccess() { // from class: com.nimbusds.jose.shaded.gson.stream.JsonReader.1
            @Override // com.nimbusds.jose.shaded.gson.internal.JsonReaderInternalAccess
            public final void promoteNameToValue(JsonReader jsonReader) throws IOException {
                if (jsonReader instanceof JsonTreeReader) {
                    JsonToken jsonToken = JsonToken.NAME;
                    ((JsonTreeReader) jsonReader).getClass();
                    throw null;
                }
                int iDoPeek = jsonReader.peeked;
                if (iDoPeek == 0) {
                    iDoPeek = jsonReader.doPeek();
                }
                if (iDoPeek == 13) {
                    jsonReader.peeked = 9;
                } else if (iDoPeek == 12) {
                    jsonReader.peeked = 8;
                } else {
                    if (iDoPeek != 14) {
                        throw jsonReader.unexpectedTokenError("a name");
                    }
                    jsonReader.peeked = 10;
                }
            }
        };
    }

    public JsonReader(StringReader stringReader) {
        int[] iArr = new int[32];
        this.stack = iArr;
        iArr[0] = 6;
        this.pathNames = new String[32];
        this.pathIndices = new int[32];
        this.in = stringReader;
    }

    public void beginArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 3) {
            throw unexpectedTokenError("BEGIN_ARRAY");
        }
        push(1);
        this.pathIndices[this.stackSize - 1] = 0;
        this.peeked = 0;
    }

    public void beginObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 1) {
            throw unexpectedTokenError("BEGIN_OBJECT");
        }
        push(3);
        this.peeked = 0;
    }

    public final void checkLenient() throws MalformedJsonException {
        if (this.strictness == Strictness.LENIENT) {
            return;
        }
        syntaxError("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.peeked = 0;
        this.stack[0] = 8;
        this.stackSize = 1;
        this.in.close();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0152  */
    /* JADX WARN: Code duplicated, block: B:112:0x016f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:119:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x018d  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b6 A[PHI: r4 r14
      0x01b6: PHI (r4v10 int) = (r4v9 int), (r4v15 int) binds: [B:122:0x019d, B:129:0x01b0] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r14v6 int) = (r14v5 int), (r14v7 int) binds: [B:122:0x019d, B:129:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:132:0x01be  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221  */
    /* JADX WARN: Code duplicated, block: B:173:0x0223  */
    /* JADX WARN: Code duplicated, block: B:185:0x0244 A[DONT_INVERT, PHI: r13
      0x0244: PHI (r13v24 int) = (r13v23 int), (r13v25 int) binds: [B:171:0x021f, B:177:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:186:0x0246  */
    /* JADX WARN: Code duplicated, block: B:199:0x0263  */
    /* JADX WARN: Code duplicated, block: B:201:0x0266  */
    /* JADX WARN: Code duplicated, block: B:204:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x0274 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0275  */
    /* JADX WARN: Code duplicated, block: B:211:0x027f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0285  */
    /* JADX WARN: Code duplicated, block: B:215:0x028b  */
    /* JADX WARN: Code duplicated, block: B:217:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x0290  */
    /* JADX WARN: Code duplicated, block: B:220:0x0294  */
    /* JADX WARN: Code duplicated, block: B:230:0x02af  */
    /* JADX WARN: Code duplicated, block: B:232:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:273:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0138  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0142  */
    public final int doPeek() throws IOException {
        int iNextNonWhitespace;
        int i2;
        int iNextNonWhitespace2;
        char c2;
        String str;
        String str2;
        int i3;
        int i4;
        int length;
        int i5;
        char c3;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        char c4;
        int i10;
        int i11;
        int[] iArr = this.stack;
        int i12 = this.stackSize - 1;
        int i13 = iArr[i12];
        char[] cArr = this.buffer;
        if (i13 == 1) {
            iArr[i12] = 2;
        } else if (i13 == 2) {
            int iNextNonWhitespace3 = nextNonWhitespace(true);
            if (iNextNonWhitespace3 != 44) {
                if (iNextNonWhitespace3 != 59) {
                    if (iNextNonWhitespace3 == 93) {
                        this.peeked = 4;
                        return 4;
                    }
                    syntaxError("Unterminated array");
                    throw null;
                }
                checkLenient();
            }
        } else {
            if (i13 == 3 || i13 == 5) {
                iArr[i12] = 4;
                if (i13 == 5 && (iNextNonWhitespace = nextNonWhitespace(true)) != 44) {
                    if (iNextNonWhitespace != 59) {
                        if (iNextNonWhitespace == 125) {
                            this.peeked = 2;
                            return 2;
                        }
                        syntaxError("Unterminated object");
                        throw null;
                    }
                    checkLenient();
                }
                int iNextNonWhitespace4 = nextNonWhitespace(true);
                if (iNextNonWhitespace4 == 34) {
                    this.peeked = 13;
                    return 13;
                }
                if (iNextNonWhitespace4 == 39) {
                    checkLenient();
                    this.peeked = 12;
                    return 12;
                }
                if (iNextNonWhitespace4 == 125) {
                    if (i13 != 5) {
                        this.peeked = 2;
                        return 2;
                    }
                    syntaxError("Expected name");
                    throw null;
                }
                checkLenient();
                this.pos--;
                if (isLiteral((char) iNextNonWhitespace4)) {
                    this.peeked = 14;
                    return 14;
                }
                syntaxError("Expected name");
                throw null;
            }
            if (i13 != 4) {
                if (i13 == 6) {
                    if (this.strictness == Strictness.LENIENT) {
                        nextNonWhitespace(true);
                        int i14 = this.pos;
                        this.pos = i14 - 1;
                        if (i14 + 4 <= this.limit || fillBuffer(5)) {
                            int i15 = this.pos;
                            if (cArr[i15] == ')' && cArr[i15 + 1] == ']' && cArr[i15 + 2] == '}' && cArr[i15 + 3] == '\'' && cArr[i15 + 4] == '\n') {
                                this.pos = i15 + 5;
                            }
                        }
                    }
                    this.stack[this.stackSize - 1] = 7;
                } else if (i13 == 7) {
                    i2 = 0;
                    if (nextNonWhitespace(false) == -1) {
                        this.peeked = 17;
                        return 17;
                    }
                    checkLenient();
                    this.pos--;
                } else {
                    i2 = 0;
                    if (i13 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iNextNonWhitespace2 = nextNonWhitespace(true);
                if (iNextNonWhitespace2 != 34) {
                    this.peeked = 9;
                    return 9;
                }
                if (iNextNonWhitespace2 != 39) {
                    checkLenient();
                    this.peeked = 8;
                    return 8;
                }
                if (iNextNonWhitespace2 != 44 && iNextNonWhitespace2 != 59) {
                    if (iNextNonWhitespace2 != 91) {
                        this.peeked = 3;
                        return 3;
                    }
                    if (iNextNonWhitespace2 != 93) {
                        if (iNextNonWhitespace2 != 123) {
                            this.peeked = 1;
                            return 1;
                        }
                        int i16 = this.pos - 1;
                        this.pos = i16;
                        c2 = cArr[i16];
                        if (c2 != 't' || c2 == 'T') {
                            str = "true";
                            str2 = ManualConfirmContractKt.CERTIFIED_BY_USER_TRUE;
                            i3 = 5;
                        } else {
                            if (c2 != 'f' && c2 != 'F') {
                                if (c2 != 'n' && c2 != 'N') {
                                    i3 = i2;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i3 = 7;
                                if (i3 != 0) {
                                    return i3;
                                }
                                int i17 = this.pos;
                                i6 = this.limit;
                                i7 = i2;
                                i8 = i7;
                                int i18 = i8;
                                i9 = i17;
                                z2 = true;
                                long j2 = 0;
                                while (true) {
                                    if (i9 + i8 != i6) {
                                        c4 = cArr[i9 + i8];
                                        if (c4 != '+') {
                                            if (c4 != 'E' || c4 == 'e') {
                                                if (i7 != 2 || i7 == 4) {
                                                    i7 = 5;
                                                    i8++;
                                                }
                                            } else if (c4 == '-') {
                                                if (i7 == 0) {
                                                    i7 = 1;
                                                    i18 = 1;
                                                } else {
                                                    if (i7 != 5) {
                                                    }
                                                    i7 = 6;
                                                }
                                                i8++;
                                            } else if (c4 != '.') {
                                                if (c4 >= '0' && c4 <= '9') {
                                                    if (i7 == 1 || i7 == 0) {
                                                        j2 = -(c4 - '0');
                                                        i7 = 2;
                                                    } else if (i7 == 2) {
                                                        if (j2 != 0) {
                                                            long j3 = (10 * j2) - ((long) (c4 - '0'));
                                                            z2 &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                                                            j2 = j3;
                                                        }
                                                    } else if (i7 == 3) {
                                                        i7 = 4;
                                                    } else if (i7 == 5 || i7 == 6) {
                                                        i7 = 7;
                                                    }
                                                    i8++;
                                                } else if (!isLiteral(c4)) {
                                                    i11 = 2;
                                                    if (i7 != 2) {
                                                        if (i7 != i11 || i7 == 4 || i7 == 7) {
                                                            this.peekedNumberLength = i8;
                                                            i10 = 16;
                                                            this.peeked = 16;
                                                        }
                                                    } else if (z2 || ((j2 == Long.MIN_VALUE && i18 == 0) || (j2 == 0 && i18 != 0))) {
                                                        i11 = 2;
                                                        if (i7 != i11) {
                                                        }
                                                        this.peekedNumberLength = i8;
                                                        i10 = 16;
                                                        this.peeked = 16;
                                                    } else {
                                                        if (i18 == 0) {
                                                            j2 = -j2;
                                                        }
                                                        this.peekedLong = j2;
                                                        this.pos += i8;
                                                        i10 = 15;
                                                        this.peeked = 15;
                                                    }
                                                }
                                            } else if (i7 == 2) {
                                                i7 = 3;
                                                i8++;
                                            }
                                            if (i10 != 0) {
                                                return i10;
                                            }
                                            if (isLiteral(cArr[this.pos])) {
                                                syntaxError("Expected value");
                                                throw null;
                                            }
                                            checkLenient();
                                            this.peeked = 10;
                                            return 10;
                                        }
                                        if (i7 != 5) {
                                        }
                                        i7 = 6;
                                        i8++;
                                    } else if (i8 != cArr.length) {
                                        if (fillBuffer(i8 + 1)) {
                                            i9 = this.pos;
                                            i6 = this.limit;
                                            c4 = cArr[i9 + i8];
                                            if (c4 != '+') {
                                                if (c4 != 'E') {
                                                    if (i7 != 2) {
                                                    }
                                                    i7 = 5;
                                                    i8++;
                                                } else {
                                                    if (i7 != 2) {
                                                    }
                                                    i7 = 5;
                                                    i8++;
                                                }
                                                if (i10 != 0) {
                                                    return i10;
                                                }
                                                if (isLiteral(cArr[this.pos])) {
                                                    syntaxError("Expected value");
                                                    throw null;
                                                }
                                                checkLenient();
                                                this.peeked = 10;
                                                return 10;
                                            }
                                            if (i7 != 5) {
                                            }
                                            i7 = 6;
                                            i8++;
                                        }
                                        i11 = 2;
                                        if (i7 != 2) {
                                            if (i7 != i11) {
                                            }
                                            this.peekedNumberLength = i8;
                                            i10 = 16;
                                            this.peeked = 16;
                                        } else {
                                            if (z2) {
                                            }
                                            i11 = 2;
                                            if (i7 != i11) {
                                            }
                                            this.peekedNumberLength = i8;
                                            i10 = 16;
                                            this.peeked = 16;
                                        }
                                        if (i10 != 0) {
                                            return i10;
                                        }
                                        if (isLiteral(cArr[this.pos])) {
                                            syntaxError("Expected value");
                                            throw null;
                                        }
                                        checkLenient();
                                        this.peeked = 10;
                                        return 10;
                                    }
                                    i10 = 0;
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (isLiteral(cArr[this.pos])) {
                                        syntaxError("Expected value");
                                        throw null;
                                    }
                                    checkLenient();
                                    this.peeked = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = ManualConfirmContractKt.CERTIFIED_BY_USER_FALSE;
                            i3 = 6;
                        }
                        if (this.strictness != Strictness.STRICT) {
                            i4 = 1;
                        } else {
                            i4 = i2;
                        }
                        length = str.length();
                        i5 = i2;
                        while (true) {
                            if (i5 >= length) {
                                if ((this.pos + length < this.limit && !fillBuffer(length + 1)) || !isLiteral(cArr[this.pos + length])) {
                                    this.pos += length;
                                    this.peeked = i3;
                                    break;
                                }
                                break;
                            }
                            if ((this.pos + i5 >= this.limit || fillBuffer(i5 + 1)) && ((c3 = cArr[this.pos + i5]) == str.charAt(i5) || (i4 != 0 && c3 == str2.charAt(i5)))) {
                            }
                            i3 = i2;
                            break;
                        }
                        if (i3 != 0) {
                            return i3;
                        }
                        int i19 = this.pos;
                        i6 = this.limit;
                        i7 = i2;
                        i8 = i7;
                        int i110 = i8;
                        i9 = i19;
                        z2 = true;
                        long j4 = 0;
                        while (true) {
                            if (i9 + i8 != i6) {
                                c4 = cArr[i9 + i8];
                                if (c4 != '+') {
                                    if (c4 != 'E') {
                                        if (i7 != 2) {
                                        }
                                        i7 = 5;
                                        i8++;
                                    } else {
                                        if (i7 != 2) {
                                        }
                                        i7 = 5;
                                        i8++;
                                    }
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (isLiteral(cArr[this.pos])) {
                                        syntaxError("Expected value");
                                        throw null;
                                    }
                                    checkLenient();
                                    this.peeked = 10;
                                    return 10;
                                }
                                if (i7 != 5) {
                                }
                                i7 = 6;
                                i8++;
                            } else if (i8 != cArr.length) {
                                if (fillBuffer(i8 + 1)) {
                                    i9 = this.pos;
                                    i6 = this.limit;
                                    c4 = cArr[i9 + i8];
                                    if (c4 != '+') {
                                        if (c4 != 'E') {
                                            if (i7 != 2) {
                                            }
                                            i7 = 5;
                                            i8++;
                                        } else {
                                            if (i7 != 2) {
                                            }
                                            i7 = 5;
                                            i8++;
                                        }
                                        if (i10 != 0) {
                                            return i10;
                                        }
                                        if (isLiteral(cArr[this.pos])) {
                                            syntaxError("Expected value");
                                            throw null;
                                        }
                                        checkLenient();
                                        this.peeked = 10;
                                        return 10;
                                    }
                                    if (i7 != 5) {
                                    }
                                    i7 = 6;
                                    i8++;
                                }
                                i11 = 2;
                                if (i7 != 2) {
                                    if (i7 != i11) {
                                    }
                                    this.peekedNumberLength = i8;
                                    i10 = 16;
                                    this.peeked = 16;
                                } else {
                                    if (z2) {
                                    }
                                    i11 = 2;
                                    if (i7 != i11) {
                                    }
                                    this.peekedNumberLength = i8;
                                    i10 = 16;
                                    this.peeked = 16;
                                }
                                if (i10 != 0) {
                                    return i10;
                                }
                                if (isLiteral(cArr[this.pos])) {
                                    syntaxError("Expected value");
                                    throw null;
                                }
                                checkLenient();
                                this.peeked = 10;
                                return 10;
                            }
                            i10 = 0;
                            if (i10 != 0) {
                                return i10;
                            }
                            if (isLiteral(cArr[this.pos])) {
                                syntaxError("Expected value");
                                throw null;
                            }
                            checkLenient();
                            this.peeked = 10;
                            return 10;
                        }
                    }
                    if (i13 == 1) {
                        this.peeked = 4;
                        return 4;
                    }
                }
                if (i13 == 1 && i13 != 2) {
                    syntaxError("Unexpected value");
                    throw null;
                }
                checkLenient();
                this.pos--;
                this.peeked = 7;
                return 7;
            }
            iArr[i12] = 5;
            int iNextNonWhitespace5 = nextNonWhitespace(true);
            if (iNextNonWhitespace5 != 58) {
                if (iNextNonWhitespace5 != 61) {
                    syntaxError("Expected ':'");
                    throw null;
                }
                checkLenient();
                if (this.pos < this.limit || fillBuffer(1)) {
                    int i20 = this.pos;
                    if (cArr[i20] == '>') {
                        this.pos = i20 + 1;
                    }
                }
            }
        }
        i2 = 0;
        iNextNonWhitespace2 = nextNonWhitespace(true);
        if (iNextNonWhitespace2 != 34) {
            this.peeked = 9;
            return 9;
        }
        if (iNextNonWhitespace2 != 39) {
            checkLenient();
            this.peeked = 8;
            return 8;
        }
        if (iNextNonWhitespace2 != 44) {
            if (iNextNonWhitespace2 != 91) {
                this.peeked = 3;
                return 3;
            }
            if (iNextNonWhitespace2 != 93) {
                if (iNextNonWhitespace2 != 123) {
                    this.peeked = 1;
                    return 1;
                }
                int i111 = this.pos - 1;
                this.pos = i111;
                c2 = cArr[i111];
                if (c2 != 't') {
                    str = "true";
                    str2 = ManualConfirmContractKt.CERTIFIED_BY_USER_TRUE;
                    i3 = 5;
                    if (this.strictness != Strictness.STRICT) {
                        i4 = 1;
                    } else {
                        i4 = i2;
                    }
                    length = str.length();
                    i5 = i2;
                    while (true) {
                        if (i5 >= length) {
                            if (this.pos + length < this.limit) {
                            }
                            this.pos += length;
                            this.peeked = i3;
                            break;
                        }
                        i5 = this.pos + i5 >= this.limit ? i5 + 1 : i5 + 1;
                    }
                    if (i3 != 0) {
                        return i3;
                    }
                    int i112 = this.pos;
                    i6 = this.limit;
                    i7 = i2;
                    i8 = i7;
                    int i113 = i8;
                    i9 = i112;
                    z2 = true;
                    long j5 = 0;
                    while (true) {
                        if (i9 + i8 != i6) {
                            c4 = cArr[i9 + i8];
                            if (c4 != '+') {
                                if (c4 != 'E') {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                } else {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                }
                                if (i10 != 0) {
                                    return i10;
                                }
                                if (isLiteral(cArr[this.pos])) {
                                    syntaxError("Expected value");
                                    throw null;
                                }
                                checkLenient();
                                this.peeked = 10;
                                return 10;
                            }
                            if (i7 != 5) {
                            }
                            i7 = 6;
                            i8++;
                        } else if (i8 != cArr.length) {
                            if (fillBuffer(i8 + 1)) {
                                i9 = this.pos;
                                i6 = this.limit;
                                c4 = cArr[i9 + i8];
                                if (c4 != '+') {
                                    if (c4 != 'E') {
                                        if (i7 != 2) {
                                        }
                                        i7 = 5;
                                        i8++;
                                    } else {
                                        if (i7 != 2) {
                                        }
                                        i7 = 5;
                                        i8++;
                                    }
                                    if (i10 != 0) {
                                        return i10;
                                    }
                                    if (isLiteral(cArr[this.pos])) {
                                        syntaxError("Expected value");
                                        throw null;
                                    }
                                    checkLenient();
                                    this.peeked = 10;
                                    return 10;
                                }
                                if (i7 != 5) {
                                }
                                i7 = 6;
                                i8++;
                            }
                            i11 = 2;
                            if (i7 != 2) {
                                if (i7 != i11) {
                                }
                                this.peekedNumberLength = i8;
                                i10 = 16;
                                this.peeked = 16;
                            } else {
                                if (z2) {
                                }
                                i11 = 2;
                                if (i7 != i11) {
                                }
                                this.peekedNumberLength = i8;
                                i10 = 16;
                                this.peeked = 16;
                            }
                            if (i10 != 0) {
                                return i10;
                            }
                            if (isLiteral(cArr[this.pos])) {
                                syntaxError("Expected value");
                                throw null;
                            }
                            checkLenient();
                            this.peeked = 10;
                            return 10;
                        }
                        i10 = 0;
                        if (i10 != 0) {
                            return i10;
                        }
                        if (isLiteral(cArr[this.pos])) {
                            syntaxError("Expected value");
                            throw null;
                        }
                        checkLenient();
                        this.peeked = 10;
                        return 10;
                    }
                }
                str = "true";
                str2 = ManualConfirmContractKt.CERTIFIED_BY_USER_TRUE;
                i3 = 5;
                if (this.strictness != Strictness.STRICT) {
                    i4 = 1;
                } else {
                    i4 = i2;
                }
                length = str.length();
                i5 = i2;
                while (true) {
                    if (i5 >= length) {
                        if (this.pos + length < this.limit) {
                        }
                        this.pos += length;
                        this.peeked = i3;
                        break;
                    }
                    if (this.pos + i5 >= this.limit) {
                    }
                }
                if (i3 != 0) {
                    return i3;
                }
                int i114 = this.pos;
                i6 = this.limit;
                i7 = i2;
                i8 = i7;
                int i115 = i8;
                i9 = i114;
                z2 = true;
                long j6 = 0;
                while (true) {
                    if (i9 + i8 != i6) {
                        c4 = cArr[i9 + i8];
                        if (c4 != '+') {
                            if (c4 != 'E') {
                                if (i7 != 2) {
                                }
                                i7 = 5;
                                i8++;
                            } else {
                                if (i7 != 2) {
                                }
                                i7 = 5;
                                i8++;
                            }
                            if (i10 != 0) {
                                return i10;
                            }
                            if (isLiteral(cArr[this.pos])) {
                                syntaxError("Expected value");
                                throw null;
                            }
                            checkLenient();
                            this.peeked = 10;
                            return 10;
                        }
                        if (i7 != 5) {
                        }
                        i7 = 6;
                        i8++;
                    } else if (i8 != cArr.length) {
                        if (fillBuffer(i8 + 1)) {
                            i9 = this.pos;
                            i6 = this.limit;
                            c4 = cArr[i9 + i8];
                            if (c4 != '+') {
                                if (c4 != 'E') {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                } else {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                }
                                if (i10 != 0) {
                                    return i10;
                                }
                                if (isLiteral(cArr[this.pos])) {
                                    syntaxError("Expected value");
                                    throw null;
                                }
                                checkLenient();
                                this.peeked = 10;
                                return 10;
                            }
                            if (i7 != 5) {
                            }
                            i7 = 6;
                            i8++;
                        }
                        i11 = 2;
                        if (i7 != 2) {
                            if (i7 != i11) {
                            }
                            this.peekedNumberLength = i8;
                            i10 = 16;
                            this.peeked = 16;
                        } else {
                            if (z2) {
                            }
                            i11 = 2;
                            if (i7 != i11) {
                            }
                            this.peekedNumberLength = i8;
                            i10 = 16;
                            this.peeked = 16;
                        }
                        if (i10 != 0) {
                            return i10;
                        }
                        if (isLiteral(cArr[this.pos])) {
                            syntaxError("Expected value");
                            throw null;
                        }
                        checkLenient();
                        this.peeked = 10;
                        return 10;
                    }
                    i10 = 0;
                    if (i10 != 0) {
                        return i10;
                    }
                    if (isLiteral(cArr[this.pos])) {
                        syntaxError("Expected value");
                        throw null;
                    }
                    checkLenient();
                    this.peeked = 10;
                    return 10;
                }
                i3 = i2;
                if (i3 != 0) {
                    return i3;
                }
                int i116 = this.pos;
                i6 = this.limit;
                i7 = i2;
                i8 = i7;
                int i117 = i8;
                i9 = i116;
                z2 = true;
                long j7 = 0;
                while (true) {
                    if (i9 + i8 != i6) {
                        c4 = cArr[i9 + i8];
                        if (c4 != '+') {
                            if (c4 != 'E') {
                                if (i7 != 2) {
                                }
                                i7 = 5;
                                i8++;
                            } else {
                                if (i7 != 2) {
                                }
                                i7 = 5;
                                i8++;
                            }
                            if (i10 != 0) {
                                return i10;
                            }
                            if (isLiteral(cArr[this.pos])) {
                                syntaxError("Expected value");
                                throw null;
                            }
                            checkLenient();
                            this.peeked = 10;
                            return 10;
                        }
                        if (i7 != 5) {
                        }
                        i7 = 6;
                        i8++;
                    } else if (i8 != cArr.length) {
                        if (fillBuffer(i8 + 1)) {
                            i9 = this.pos;
                            i6 = this.limit;
                            c4 = cArr[i9 + i8];
                            if (c4 != '+') {
                                if (c4 != 'E') {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                } else {
                                    if (i7 != 2) {
                                    }
                                    i7 = 5;
                                    i8++;
                                }
                                if (i10 != 0) {
                                    return i10;
                                }
                                if (isLiteral(cArr[this.pos])) {
                                    syntaxError("Expected value");
                                    throw null;
                                }
                                checkLenient();
                                this.peeked = 10;
                                return 10;
                            }
                            if (i7 != 5) {
                            }
                            i7 = 6;
                            i8++;
                        }
                        i11 = 2;
                        if (i7 != 2) {
                            if (i7 != i11) {
                            }
                            this.peekedNumberLength = i8;
                            i10 = 16;
                            this.peeked = 16;
                        } else {
                            if (z2) {
                            }
                            i11 = 2;
                            if (i7 != i11) {
                            }
                            this.peekedNumberLength = i8;
                            i10 = 16;
                            this.peeked = 16;
                        }
                        if (i10 != 0) {
                            return i10;
                        }
                        if (isLiteral(cArr[this.pos])) {
                            syntaxError("Expected value");
                            throw null;
                        }
                        checkLenient();
                        this.peeked = 10;
                        return 10;
                    }
                    i10 = 0;
                    if (i10 != 0) {
                        return i10;
                    }
                    if (isLiteral(cArr[this.pos])) {
                        syntaxError("Expected value");
                        throw null;
                    }
                    checkLenient();
                    this.peeked = 10;
                    return 10;
                }
            }
            if (i13 == 1) {
                this.peeked = 4;
                return 4;
            }
        }
        if (i13 == 1) {
        }
        checkLenient();
        this.pos--;
        this.peeked = 7;
        return 7;
    }

    public void endArray() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 4) {
            throw unexpectedTokenError("END_ARRAY");
        }
        int i2 = this.stackSize;
        this.stackSize = i2 - 1;
        int[] iArr = this.pathIndices;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.peeked = 0;
    }

    public void endObject() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 2) {
            throw unexpectedTokenError("END_OBJECT");
        }
        int i2 = this.stackSize;
        int i3 = i2 - 1;
        this.stackSize = i3;
        this.pathNames[i3] = null;
        int[] iArr = this.pathIndices;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.peeked = 0;
    }

    public final boolean fillBuffer(int i2) throws IOException {
        int i3;
        int i4;
        int i5 = this.lineStart;
        int i6 = this.pos;
        this.lineStart = i5 - i6;
        int i7 = this.limit;
        char[] cArr = this.buffer;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.limit = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            int i9 = this.limit;
            int i10 = this.in.read(cArr, i9, cArr.length - i9);
            if (i10 == -1) {
                return false;
            }
            i3 = this.limit + i10;
            this.limit = i3;
            if (this.lineNumber == 0 && (i4 = this.lineStart) == 0 && i3 > 0 && cArr[0] == 65279) {
                this.pos++;
                this.lineStart = i4 + 1;
                i2++;
            }
        } while (i3 < i2);
        return true;
    }

    public String getPath() {
        return getPath$1(false);
    }

    public final String getPath$1(boolean z2) {
        StringBuilder sb = new StringBuilder("$");
        int i2 = 0;
        while (true) {
            int i3 = this.stackSize;
            if (i2 >= i3) {
                return sb.toString();
            }
            int i4 = this.stack[i2];
            switch (i4) {
                case 1:
                case 2:
                    int i5 = this.pathIndices[i2];
                    if (z2 && i5 > 0 && i2 == i3 - 1) {
                        i5--;
                    }
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(i5);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.pathNames[i2];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(j$a$$ExternalSyntheticOutline1.m(i4, "Unknown scope value: "));
            }
            i2++;
        }
    }

    public String getPreviousPath() {
        return getPath$1(true);
    }

    public boolean hasNext() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        return (iDoPeek == 2 || iDoPeek == 4 || iDoPeek == 17) ? false : true;
    }

    public final boolean isLiteral(char c2) throws IOException {
        if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
            return false;
        }
        if (c2 != '#') {
            if (c2 == ',') {
                return false;
            }
            if (c2 != '/' && c2 != '=') {
                if (c2 == '{' || c2 == '}' || c2 == ':') {
                    return false;
                }
                if (c2 != ';') {
                    switch (c2) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        checkLenient();
        return false;
    }

    final String locationString$1() {
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m(" at line ", this.lineNumber + 1, " column ", (this.pos - this.lineStart) + 1, " path ");
        sbM.append(getPath());
        return sbM.toString();
    }

    public boolean nextBoolean() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 5) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iDoPeek != 6) {
            throw unexpectedTokenError("a boolean");
        }
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i3 = this.stackSize - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public double nextDouble() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else if (iDoPeek == 8 || iDoPeek == 9) {
            this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
        } else if (iDoPeek == 10) {
            this.peekedString = nextUnquotedValue();
        } else if (iDoPeek != 11) {
            throw unexpectedTokenError("a double");
        }
        this.peeked = 11;
        double d2 = Double.parseDouble(this.peekedString);
        if (this.strictness != Strictness.LENIENT && (Double.isNaN(d2) || Double.isInfinite(d2))) {
            syntaxError("JSON forbids NaN and infinities: " + d2);
            throw null;
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr2 = this.pathIndices;
        int i3 = this.stackSize - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return d2;
    }

    public int nextInt() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            long j2 = this.peekedLong;
            int i2 = (int) j2;
            if (j2 != i2) {
                throw new NumberFormatException("Expected an int but was " + this.peekedLong + locationString$1());
            }
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i3 = this.stackSize - 1;
            iArr[i3] = iArr[i3] + 1;
            return i2;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != 9 && iDoPeek != 10) {
                throw unexpectedTokenError("an int");
            }
            if (iDoPeek == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                int i4 = Integer.parseInt(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i5 = this.stackSize - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double d2 = Double.parseDouble(this.peekedString);
        int i6 = (int) d2;
        if (i6 != d2) {
            throw new NumberFormatException("Expected an int but was " + this.peekedString + locationString$1());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i7 = this.stackSize - 1;
        iArr3[i7] = iArr3[i7] + 1;
        return i6;
    }

    public long nextLong() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 15) {
            this.peeked = 0;
            int[] iArr = this.pathIndices;
            int i2 = this.stackSize - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.peekedLong;
        }
        if (iDoPeek == 16) {
            this.peekedString = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        } else {
            if (iDoPeek != 8 && iDoPeek != 9 && iDoPeek != 10) {
                throw unexpectedTokenError("a long");
            }
            if (iDoPeek == 10) {
                this.peekedString = nextUnquotedValue();
            } else {
                this.peekedString = nextQuotedValue(iDoPeek == 8 ? '\'' : '\"');
            }
            try {
                long j2 = Long.parseLong(this.peekedString);
                this.peeked = 0;
                int[] iArr2 = this.pathIndices;
                int i3 = this.stackSize - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return j2;
            } catch (NumberFormatException unused) {
            }
        }
        this.peeked = 11;
        double d2 = Double.parseDouble(this.peekedString);
        long j3 = (long) d2;
        if (j3 != d2) {
            throw new NumberFormatException("Expected a long but was " + this.peekedString + locationString$1());
        }
        this.peekedString = null;
        this.peeked = 0;
        int[] iArr3 = this.pathIndices;
        int i4 = this.stackSize - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j3;
    }

    public String nextName() throws IOException {
        String strNextQuotedValue;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 14) {
            strNextQuotedValue = nextUnquotedValue();
        } else if (iDoPeek == 12) {
            strNextQuotedValue = nextQuotedValue('\'');
        } else {
            if (iDoPeek != 13) {
                throw unexpectedTokenError("a name");
            }
            strNextQuotedValue = nextQuotedValue('\"');
        }
        this.peeked = 0;
        this.pathNames[this.stackSize - 1] = strNextQuotedValue;
        return strNextQuotedValue;
    }

    public final int nextNonWhitespace(boolean z2) throws IOException {
        int i2 = this.pos;
        int i3 = this.limit;
        while (true) {
            if (i2 == i3) {
                this.pos = i2;
                if (!fillBuffer(1)) {
                    if (!z2) {
                        return -1;
                    }
                    throw new EOFException("End of input" + locationString$1());
                }
                i2 = this.pos;
                i3 = this.limit;
            }
            int i4 = i2 + 1;
            char[] cArr = this.buffer;
            char c2 = cArr[i2];
            if (c2 == '\n') {
                this.lineNumber++;
                this.lineStart = i4;
            } else if (c2 != ' ' && c2 != '\r' && c2 != '\t') {
                if (c2 == '/') {
                    this.pos = i4;
                    if (i4 == i3) {
                        this.pos = i2;
                        boolean zFillBuffer = fillBuffer(2);
                        this.pos++;
                        if (!zFillBuffer) {
                        }
                        return c2;
                    }
                    checkLenient();
                    int i5 = this.pos;
                    char c3 = cArr[i5];
                    if (c3 == '*') {
                        this.pos = i5 + 1;
                        while (true) {
                            if (this.pos + 2 > this.limit && !fillBuffer(2)) {
                                syntaxError("Unterminated comment");
                                throw null;
                            }
                            int i6 = this.pos;
                            if (cArr[i6] != '\n') {
                                int i7 = 0;
                                while (true) {
                                    if (i7 >= 2) {
                                        i2 = this.pos + 2;
                                        i3 = this.limit;
                                        break;
                                    }
                                    if (cArr[this.pos + i7] != "*/".charAt(i7)) {
                                        break;
                                    }
                                    i7++;
                                }
                            } else {
                                this.lineNumber++;
                                this.lineStart = i6 + 1;
                            }
                            this.pos++;
                        }
                    } else {
                        if (c3 != '/') {
                            return c2;
                        }
                        this.pos = i5 + 1;
                        skipToEndOfLine();
                        i2 = this.pos;
                        i3 = this.limit;
                    }
                } else {
                    if (c2 != '#') {
                        this.pos = i4;
                        return c2;
                    }
                    this.pos = i4;
                    checkLenient();
                    skipToEndOfLine();
                    i2 = this.pos;
                    i3 = this.limit;
                }
            }
            i2 = i4;
        }
    }

    public void nextNull() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek != 7) {
            throw unexpectedTokenError("null");
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final String nextQuotedValue(char c2) throws IOException {
        int i2;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i3 = this.pos;
            int i4 = this.limit;
            while (true) {
                int i5 = i4;
                i2 = i3;
                while (true) {
                    cArr = this.buffer;
                    if (i3 < i5) {
                        int i6 = i3 + 1;
                        char c3 = cArr[i3];
                        if (this.strictness == Strictness.STRICT && c3 < ' ') {
                            syntaxError("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                            throw null;
                        }
                        if (c3 == c2) {
                            this.pos = i6;
                            int i7 = (i6 - i2) - 1;
                            if (sb == null) {
                                return new String(cArr, i2, i7);
                            }
                            sb.append(cArr, i2, i7);
                            return sb.toString();
                        }
                        if (c3 == '\\') {
                            this.pos = i6;
                            int i8 = i6 - i2;
                            int i9 = i8 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i8 * 2, 16));
                            }
                            sb.append(cArr, i2, i9);
                            sb.append(readEscapeCharacter());
                            i3 = this.pos;
                            i4 = this.limit;
                        } else {
                            if (c3 == '\n') {
                                this.lineNumber++;
                                this.lineStart = i6;
                            }
                            i3 = i6;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i3 - i2) * 2, 16));
            }
            sb.append(cArr, i2, i3 - i2);
            this.pos = i3;
        } while (fillBuffer(1));
        syntaxError("Unterminated string");
        throw null;
    }

    public String nextString() throws IOException {
        String str;
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        if (iDoPeek == 10) {
            str = nextUnquotedValue();
        } else if (iDoPeek == 8) {
            str = nextQuotedValue('\'');
        } else if (iDoPeek == 9) {
            str = nextQuotedValue('\"');
        } else if (iDoPeek == 11) {
            str = this.peekedString;
            this.peekedString = null;
        } else if (iDoPeek == 15) {
            str = Long.toString(this.peekedLong);
        } else {
            if (iDoPeek != 16) {
                throw unexpectedTokenError("a string");
            }
            str = new String(this.buffer, this.pos, this.peekedNumberLength);
            this.pos += this.peekedNumberLength;
        }
        this.peeked = 0;
        int[] iArr = this.pathIndices;
        int i2 = this.stackSize - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String nextUnquotedValue() throws IOException {
        String string;
        StringBuilder sb = null;
        int i2 = 0;
        while (true) {
            int i3 = 0;
            while (true) {
                int i4 = this.pos;
                int i5 = i4 + i3;
                int i6 = this.limit;
                char[] cArr = this.buffer;
                if (i5 < i6) {
                    char c2 = cArr[i4 + i3];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i3++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    i2 = i3;
                } else if (i3 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i3, 16));
                    }
                    sb.append(cArr, this.pos, i3);
                    this.pos += i3;
                    if (!fillBuffer(1)) {
                    }
                } else if (!fillBuffer(i3 + 1)) {
                    i2 = i3;
                }
                if (sb == null) {
                    string = new String(cArr, this.pos, i2);
                } else {
                    sb.append(cArr, this.pos, i2);
                    string = sb.toString();
                }
                this.pos += i2;
                return string;
            }
        }
    }

    public JsonToken peek() throws IOException {
        int iDoPeek = this.peeked;
        if (iDoPeek == 0) {
            iDoPeek = doPeek();
        }
        switch (iDoPeek) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case 17:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    public final void push(int i2) throws MalformedJsonException {
        int i3 = this.stackSize;
        int i4 = i3 - 1;
        int i5 = this.nestingLimit;
        if (i4 >= i5) {
            StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i5, "Nesting limit ", " reached");
            sbM.append(locationString$1());
            throw new MalformedJsonException(sbM.toString());
        }
        int[] iArr = this.stack;
        if (i3 == iArr.length) {
            int i6 = i3 * 2;
            this.stack = Arrays.copyOf(iArr, i6);
            this.pathIndices = Arrays.copyOf(this.pathIndices, i6);
            this.pathNames = (String[]) Arrays.copyOf(this.pathNames, i6);
        }
        int[] iArr2 = this.stack;
        int i7 = this.stackSize;
        this.stackSize = i7 + 1;
        iArr2[i7] = i2;
    }

    public final char readEscapeCharacter() throws IOException {
        int i2;
        if (this.pos == this.limit && !fillBuffer(1)) {
            syntaxError("Unterminated escape sequence");
            throw null;
        }
        int i3 = this.pos;
        int i4 = i3 + 1;
        this.pos = i4;
        char[] cArr = this.buffer;
        char c2 = cArr[i3];
        if (c2 != '\n') {
            if (c2 != '\"') {
                if (c2 != '\'') {
                    if (c2 != '/' && c2 != '\\') {
                        if (c2 == 'b') {
                            return '\b';
                        }
                        if (c2 == 'f') {
                            return '\f';
                        }
                        if (c2 == 'n') {
                            return '\n';
                        }
                        if (c2 == 'r') {
                            return '\r';
                        }
                        if (c2 == 't') {
                            return '\t';
                        }
                        if (c2 != 'u') {
                            syntaxError("Invalid escape sequence");
                            throw null;
                        }
                        if (i3 + 5 > this.limit && !fillBuffer(4)) {
                            syntaxError("Unterminated escape sequence");
                            throw null;
                        }
                        int i5 = this.pos;
                        int i6 = i5 + 4;
                        int i7 = 0;
                        while (i5 < i6) {
                            char c3 = cArr[i5];
                            int i8 = i7 << 4;
                            if (c3 >= '0' && c3 <= '9') {
                                i2 = c3 - '0';
                            } else if (c3 >= 'a' && c3 <= 'f') {
                                i2 = c3 - 'W';
                            } else {
                                if (c3 < 'A' || c3 > 'F') {
                                    syntaxError("Malformed Unicode escape \\u".concat(new String(cArr, this.pos, 4)));
                                    throw null;
                                }
                                i2 = c3 - '7';
                            }
                            i7 = i2 + i8;
                            i5++;
                        }
                        this.pos += 4;
                        return (char) i7;
                    }
                }
            }
            return c2;
        }
        if (this.strictness == Strictness.STRICT) {
            syntaxError("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.lineNumber++;
        this.lineStart = i4;
        if (this.strictness == Strictness.STRICT) {
            syntaxError("Invalid escaped character \"'\" in strict mode");
            throw null;
        }
        return c2;
    }

    public final void setStrictness(Strictness strictness) {
        Objects.requireNonNull(strictness);
        this.strictness = strictness;
    }

    public final void skipQuotedValue(char c2) throws IOException {
        do {
            int i2 = this.pos;
            int i3 = this.limit;
            while (i2 < i3) {
                int i4 = i2 + 1;
                char c3 = this.buffer[i2];
                if (c3 == c2) {
                    this.pos = i4;
                    return;
                }
                if (c3 == '\\') {
                    this.pos = i4;
                    readEscapeCharacter();
                    i2 = this.pos;
                    i3 = this.limit;
                } else {
                    if (c3 == '\n') {
                        this.lineNumber++;
                        this.lineStart = i4;
                    }
                    i2 = i4;
                }
            }
            this.pos = i2;
        } while (fillBuffer(1));
        syntaxError("Unterminated string");
        throw null;
    }

    public final void skipToEndOfLine() throws IOException {
        char c2;
        do {
            if (this.pos >= this.limit && !fillBuffer(1)) {
                return;
            }
            int i2 = this.pos;
            int i3 = i2 + 1;
            this.pos = i3;
            c2 = this.buffer[i2];
            if (c2 == '\n') {
                this.lineNumber++;
                this.lineStart = i3;
                return;
            }
        } while (c2 != '\r');
    }

    public final void skipUnquotedValue() throws IOException {
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.pos;
                if (i3 + i2 < this.limit) {
                    char c2 = this.buffer[i3 + i2];
                    if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
                        if (c2 != '#') {
                            if (c2 != ',') {
                                if (c2 != '/' && c2 != '=') {
                                    if (c2 != '{' && c2 != '}' && c2 != ':') {
                                        if (c2 != ';') {
                                            switch (c2) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        checkLenient();
                    }
                    this.pos += i2;
                    return;
                }
                this.pos = i3 + i2;
            }
        } while (fillBuffer(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void skipValue() throws IOException {
        int i2 = 0;
        do {
            int iDoPeek = this.peeked;
            if (iDoPeek == 0) {
                iDoPeek = doPeek();
            }
            switch (iDoPeek) {
                case 1:
                    push(3);
                    i2++;
                    this.peeked = 0;
                    break;
                case 2:
                    if (i2 == 0) {
                        this.pathNames[this.stackSize - 1] = null;
                    }
                    this.stackSize--;
                    i2--;
                    this.peeked = 0;
                    break;
                case 3:
                    push(1);
                    i2++;
                    this.peeked = 0;
                    break;
                case 4:
                    this.stackSize--;
                    i2--;
                    this.peeked = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.peeked = 0;
                    break;
                case 8:
                    skipQuotedValue('\'');
                    this.peeked = 0;
                    break;
                case 9:
                    skipQuotedValue('\"');
                    this.peeked = 0;
                    break;
                case 10:
                    skipUnquotedValue();
                    this.peeked = 0;
                    break;
                case 12:
                    skipQuotedValue('\'');
                    if (i2 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 13:
                    skipQuotedValue('\"');
                    if (i2 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 14:
                    skipUnquotedValue();
                    if (i2 == 0) {
                        this.pathNames[this.stackSize - 1] = "<skipped>";
                    }
                    this.peeked = 0;
                    break;
                case 16:
                    this.pos += this.peekedNumberLength;
                    this.peeked = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i2 > 0);
        int[] iArr = this.pathIndices;
        int i3 = this.stackSize - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    public final void syntaxError(String str) throws MalformedJsonException {
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str);
        sbM.append(locationString$1());
        sbM.append("\nSee ");
        sbM.append(TroubleshootingGuide.createUrl("malformed-json"));
        throw new MalformedJsonException(sbM.toString());
    }

    public String toString() {
        return getClass().getSimpleName() + locationString$1();
    }

    public final IllegalStateException unexpectedTokenError(String str) throws IOException {
        String str2 = peek() == JsonToken.NULL ? "adapter-not-null-safe" : "unexpected-json-structure";
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Expected ", str, " but was ");
        sbM.append(peek());
        sbM.append(locationString$1());
        sbM.append("\nSee ");
        sbM.append(TroubleshootingGuide.createUrl(str2));
        return new IllegalStateException(sbM.toString());
    }
}
