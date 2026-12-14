package org.apache.commons.lang3.text;

import java.io.IOException;
import java.io.Serializable;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes20.dex */
@Deprecated
public class StrBuilder implements CharSequence, Appendable, Serializable {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    public char[] buffer = new char[32];
    public int size;

    @Override // java.lang.Appendable
    public final Appendable append(char c2) throws IOException {
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        int i2 = this.size;
        this.size = i2 + 1;
        cArr[i2] = c2;
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence != null) {
            if (charSequence instanceof StrBuilder) {
                StrBuilder strBuilder = (StrBuilder) charSequence;
                int i2 = strBuilder.size;
                if (i2 > 0) {
                    int i3 = this.size;
                    ensureCapacity(i3 + i2);
                    System.arraycopy(strBuilder.buffer, 0, this.buffer, i3, i2);
                    this.size += i2;
                    return this;
                }
            } else if (charSequence instanceof StringBuilder) {
                StringBuilder sb = (StringBuilder) charSequence;
                int length = sb.length();
                if (length > 0) {
                    int i4 = this.size;
                    ensureCapacity(i4 + length);
                    sb.getChars(0, length, this.buffer, i4);
                    this.size += length;
                    return this;
                }
            } else {
                if (!(charSequence instanceof StringBuffer)) {
                    if (!(charSequence instanceof CharBuffer)) {
                        append(charSequence.toString());
                        return this;
                    }
                    CharBuffer charBuffer = (CharBuffer) charSequence;
                    if (!charBuffer.hasArray()) {
                        append(charBuffer.toString());
                        return this;
                    }
                    int iRemaining = charBuffer.remaining();
                    int i5 = this.size;
                    ensureCapacity(i5 + iRemaining);
                    System.arraycopy(charBuffer.array(), charBuffer.position() + charBuffer.arrayOffset(), this.buffer, i5, iRemaining);
                    this.size += iRemaining;
                    return this;
                }
                StringBuffer stringBuffer = (StringBuffer) charSequence;
                int length2 = stringBuffer.length();
                if (length2 > 0) {
                    int i6 = this.size;
                    ensureCapacity(i6 + length2);
                    stringBuffer.getChars(0, length2, this.buffer, i6);
                    this.size += length2;
                }
            }
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) throws IOException {
        String string;
        int i4;
        if (charSequence != null && (string = charSequence.toString()) != null) {
            if (i2 < 0 || i2 > string.length()) {
                throw new StringIndexOutOfBoundsException("startIndex must be valid");
            }
            if (i3 < 0 || (i4 = i2 + i3) > string.length()) {
                throw new StringIndexOutOfBoundsException("length must be valid");
            }
            if (i3 > 0) {
                int i5 = this.size;
                ensureCapacity(i5 + i3);
                string.getChars(i2, i4, this.buffer, i5);
                this.size += i3;
            }
        }
        return this;
    }

    public final void append(String str) {
        int length;
        if (str != null && (length = str.length()) > 0) {
            int i2 = this.size;
            ensureCapacity(i2 + length);
            str.getChars(0, length, this.buffer, i2);
            this.size += length;
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        if (i2 < 0 || i2 >= this.size) {
            throw new StringIndexOutOfBoundsException(i2);
        }
        return this.buffer[i2];
    }

    public final void ensureCapacity(int i2) {
        char[] cArr = this.buffer;
        if (i2 > cArr.length) {
            char[] cArr2 = new char[i2 * 2];
            this.buffer = cArr2;
            System.arraycopy(cArr, 0, cArr2, 0, this.size);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StrBuilder)) {
            return false;
        }
        StrBuilder strBuilder = (StrBuilder) obj;
        if (this != strBuilder) {
            int i2 = this.size;
            if (i2 != strBuilder.size) {
                return false;
            }
            char[] cArr = this.buffer;
            char[] cArr2 = strBuilder.buffer;
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                if (cArr[i3] != cArr2[i3]) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        char[] cArr = this.buffer;
        int i2 = 0;
        for (int i3 = this.size - 1; i3 >= 0; i3--) {
            i2 = (i2 * 31) + cArr[i3];
        }
        return i2;
    }

    public final boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.size;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            throw new StringIndexOutOfBoundsException(i2);
        }
        int i4 = this.size;
        if (i3 > i4) {
            throw new StringIndexOutOfBoundsException(i3);
        }
        if (i2 > i3) {
            throw new StringIndexOutOfBoundsException(i3 - i2);
        }
        if (i2 < 0) {
            throw new StringIndexOutOfBoundsException(i2);
        }
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 <= i3) {
            return new String(this.buffer, i2, i3 - i2);
        }
        throw new StringIndexOutOfBoundsException("end < start");
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return new String(this.buffer, 0, this.size);
    }
}
