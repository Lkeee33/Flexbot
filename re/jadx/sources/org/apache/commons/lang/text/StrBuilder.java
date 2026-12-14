package org.apache.commons.lang.text;

/* JADX INFO: loaded from: classes20.dex */
public class StrBuilder implements Cloneable {
    static final int CAPACITY = 32;
    private static final long serialVersionUID = 7628716375283629643L;
    public char[] buffer;
    public int size;

    public StrBuilder() {
        this(32);
    }

    public StrBuilder(int i2) {
        this.buffer = new char[i2 <= 0 ? 32 : i2];
    }

    public StrBuilder(String str) {
        if (str == null) {
            this.buffer = new char[32];
        } else {
            this.buffer = new char[str.length() + 32];
            append(str);
        }
    }

    public final void append(char c2) {
        ensureCapacity(this.size + 1);
        char[] cArr = this.buffer;
        int i2 = this.size;
        this.size = i2 + 1;
        cArr[i2] = c2;
    }

    public final void append(Object obj) {
        if (obj == null) {
            return;
        }
        append(obj.toString());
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

    public final Object clone() throws CloneNotSupportedException {
        StrBuilder strBuilder = (StrBuilder) super.clone();
        char[] cArr = new char[this.buffer.length];
        strBuilder.buffer = cArr;
        char[] cArr2 = this.buffer;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        return strBuilder;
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
            if (i2 == strBuilder.size) {
                char[] cArr = this.buffer;
                char[] cArr2 = strBuilder.buffer;
                for (int i3 = i2 - 1; i3 >= 0; i3--) {
                    if (cArr[i3] == cArr2[i3]) {
                    }
                }
            }
            return false;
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

    public final String toString() {
        return new String(this.buffer, 0, this.size);
    }
}
