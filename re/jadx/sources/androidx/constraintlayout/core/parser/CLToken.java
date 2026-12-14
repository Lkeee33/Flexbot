package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes13.dex */
public class CLToken extends CLElement {
    int mIndex;
    char[] mTokenFalse;
    char[] mTokenNull;
    char[] mTokenTrue;
    Type mType;

    public enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public CLToken(char[] cArr) {
        super(cArr);
        this.mIndex = 0;
        this.mType = Type.UNKNOWN;
        this.mTokenTrue = "true".toCharArray();
        this.mTokenFalse = "false".toCharArray();
        this.mTokenNull = "null".toCharArray();
    }

    public static CLElement allocate(char[] cArr) {
        return new CLToken(cArr);
    }

    public boolean getBoolean() throws CLParsingException {
        Type type = this.mType;
        if (type == Type.TRUE) {
            return true;
        }
        if (type == Type.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + content() + ">", this);
    }

    public Type getType() {
        return this.mType;
    }

    public boolean isNull() throws CLParsingException {
        if (this.mType == Type.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + content() + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i2, int i3) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i2);
        sb.append(content());
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        if (!CLParser.sDebug) {
            return content();
        }
        return "<" + content() + ">";
    }

    public boolean validate(char c2, long j2) {
        int iOrdinal = this.mType.ordinal();
        boolean z2 = false;
        if (iOrdinal == 0) {
            char[] cArr = this.mTokenTrue;
            int i2 = this.mIndex;
            if (cArr[i2] == c2) {
                this.mType = Type.TRUE;
            } else if (this.mTokenFalse[i2] == c2) {
                this.mType = Type.FALSE;
            } else if (this.mTokenNull[i2] == c2) {
                this.mType = Type.NULL;
            }
            z2 = true;
        } else if (iOrdinal == 1) {
            char[] cArr2 = this.mTokenTrue;
            int i3 = this.mIndex;
            z2 = cArr2[i3] == c2;
            if (z2 && i3 + 1 == cArr2.length) {
                setEnd(j2);
            }
        } else if (iOrdinal == 2) {
            char[] cArr3 = this.mTokenFalse;
            int i4 = this.mIndex;
            z2 = cArr3[i4] == c2;
            if (z2 && i4 + 1 == cArr3.length) {
                setEnd(j2);
            }
        } else if (iOrdinal == 3) {
            char[] cArr4 = this.mTokenNull;
            int i5 = this.mIndex;
            z2 = cArr4[i5] == c2;
            if (z2 && i5 + 1 == cArr4.length) {
                setEnd(j2);
            }
        }
        this.mIndex++;
        return z2;
    }
}
