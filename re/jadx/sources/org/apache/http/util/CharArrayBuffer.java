package org.apache.http.util;

import androidx.camera.video.Recorder$$ExternalSyntheticLambda17;
import coil3.EventListener$Factory$$ExternalSyntheticLambda0;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.io.Serializable;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes20.dex */
public final class CharArrayBuffer implements CharSequence, Serializable {
    private static final long serialVersionUID = -6208952725094867135L;
    public char[] buffer;
    public int len;

    public CharArrayBuffer(int i2) {
        Args.notNegative(i2, "Buffer capacity");
        this.buffer = new char[i2];
    }

    public final void append(char c2) {
        int i2 = this.len + 1;
        if (i2 > this.buffer.length) {
            expand(i2);
        }
        this.buffer[this.len] = c2;
        this.len = i2;
    }

    public final void append(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i2 = this.len + length;
        if (i2 > this.buffer.length) {
            expand(i2);
        }
        str.getChars(0, length, this.buffer, this.len);
        this.len = i2;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i2) {
        return this.buffer[i2];
    }

    public final void ensureCapacity(int i2) {
        if (i2 <= 0) {
            return;
        }
        int length = this.buffer.length;
        int i3 = this.len;
        if (i2 > length - i3) {
            expand(i3 + i2);
        }
    }

    public final void expand(int i2) {
        char[] cArr = new char[Math.max(this.buffer.length << 1, i2)];
        System.arraycopy(this.buffer, 0, cArr, 0, this.len);
        this.buffer = cArr;
    }

    public final boolean isEmpty() {
        return this.len == 0;
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.len;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(j$a$$ExternalSyntheticOutline1.m(i2, "Negative beginIndex: "));
        }
        if (i3 <= this.len) {
            if (i2 <= i3) {
                return CharBuffer.wrap(this.buffer, i2, i3);
            }
            throw new IndexOutOfBoundsException(EventListener$Factory$$ExternalSyntheticLambda0.m(i2, i3, "beginIndex: ", " > endIndex: "));
        }
        StringBuilder sbM = Recorder$$ExternalSyntheticLambda17.m(i3, "endIndex: ", " > length: ");
        sbM.append(this.len);
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return new String(this.buffer, 0, this.len);
    }
}
