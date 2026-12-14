package org.apache.commons.lang;

import java.io.Serializable;
import org.apache.commons.lang.text.StrBuilder;

/* JADX INFO: loaded from: classes20.dex */
public final class CharRange implements Serializable {
    private static final long serialVersionUID = 8270183163158333422L;
    public final char end;
    public transient String iToString;
    public final boolean negated;
    public final char start;

    public CharRange(char c2, char c3, boolean z2) {
        if (c2 > c3) {
            c3 = c2;
            c2 = c3;
        }
        this.start = c2;
        this.end = c3;
        this.negated = z2;
    }

    public static CharRange is(char c2) {
        return new CharRange(c2, c2, false);
    }

    public static CharRange isIn(char c2, char c3) {
        return new CharRange(c2, c3, false);
    }

    public static CharRange isNot(char c2) {
        return new CharRange(c2, c2, true);
    }

    public static CharRange isNotIn(char c2, char c3) {
        return new CharRange(c2, c3, true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CharRange)) {
            return false;
        }
        CharRange charRange = (CharRange) obj;
        return this.start == charRange.start && this.end == charRange.end && this.negated == charRange.negated;
    }

    public final int hashCode() {
        return (this.end * 7) + this.start + 'S' + (this.negated ? 1 : 0);
    }

    public final String toString() {
        if (this.iToString == null) {
            StrBuilder strBuilder = new StrBuilder(4);
            if (this.negated) {
                strBuilder.append('^');
            }
            char c2 = this.start;
            strBuilder.append(c2);
            char c3 = this.end;
            if (c2 != c3) {
                strBuilder.append('-');
                strBuilder.append(c3);
            }
            this.iToString = strBuilder.toString();
        }
        return this.iToString;
    }
}
