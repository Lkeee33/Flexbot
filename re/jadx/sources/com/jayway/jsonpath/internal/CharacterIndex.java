package com.jayway.jsonpath.internal;

import com.jayway.jsonpath.InvalidPathException;

/* JADX INFO: loaded from: classes16.dex */
public final class CharacterIndex {
    private static final char CLOSE_PARENTHESIS = ')';
    private static final char CLOSE_SQUARE_BRACKET = ']';
    private static final char DOUBLE_QUOTE = '\"';
    private static final char ESCAPE = '\\';
    private static final char MINUS = '-';
    private static final char OPEN_PARENTHESIS = '(';
    private static final char PERIOD = '.';
    private static final char REGEX = '/';
    private static final char SCI_E = 'E';
    private static final char SCI_e = 'e';
    private static final char SINGLE_QUOTE = '\'';
    private static final char SPACE = ' ';
    public final CharSequence charSequence;
    public int endPosition;
    public int position = 0;

    public CharacterIndex(String str) {
        this.charSequence = str;
        this.endPosition = str.length() - 1;
    }

    public final char currentChar() {
        return this.charSequence.charAt(this.position);
    }

    public final boolean currentCharIs(char c2) {
        return this.charSequence.charAt(this.position) == c2;
    }

    public final boolean currentIsTail() {
        return this.position >= this.endPosition;
    }

    public final boolean hasSignificantSubSequence(String str) {
        skipBlanks();
        if (!inBounds((str.length() + this.position) - 1)) {
            return false;
        }
        int i2 = this.position;
        if (!this.charSequence.subSequence(i2, str.length() + i2).equals(str)) {
            return false;
        }
        incrementPosition(str.length());
        return true;
    }

    public final boolean inBounds(int i2) {
        return i2 >= 0 && i2 <= this.endPosition;
    }

    public final void incrementPosition(int i2) {
        this.position += i2;
    }

    public final int indexOfMatchingCloseChar(int i2, char c2, char c3, boolean z2) {
        CharSequence charSequence = this.charSequence;
        if (charSequence.charAt(i2) != c2) {
            throw new InvalidPathException("Expected " + c2 + " but found " + charSequence.charAt(i2));
        }
        int i3 = 1;
        int i4 = i2 + 1;
        while (inBounds(i4)) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt == '\'' || cCharAt == '\"') {
                int iNextIndexOfUnescaped = nextIndexOfUnescaped(cCharAt, i4);
                if (iNextIndexOfUnescaped == -1) {
                    throw new InvalidPathException("Could not find matching close quote for " + cCharAt + " when parsing : " + ((Object) charSequence));
                }
                i4 = iNextIndexOfUnescaped + 1;
            }
            if (z2 && charSequence.charAt(i4) == '/') {
                int iNextIndexOfUnescaped2 = nextIndexOfUnescaped(REGEX, i4);
                if (iNextIndexOfUnescaped2 == -1) {
                    throw new InvalidPathException("Could not find matching close for / when parsing regex in : " + ((Object) charSequence));
                }
                i4 = iNextIndexOfUnescaped2 + 1;
            }
            if (charSequence.charAt(i4) == c2) {
                i3++;
            }
            if (charSequence.charAt(i4) == c3 && (i3 = i3 - 1) == 0) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public final int indexOfNextSignificantChar(char c2, int i2) {
        CharSequence charSequence;
        do {
            i2++;
            boolean zIsOutOfBounds = isOutOfBounds(i2);
            charSequence = this.charSequence;
            if (zIsOutOfBounds) {
                break;
            }
        } while (charSequence.charAt(i2) == ' ');
        if (charSequence.charAt(i2) == c2) {
            return i2;
        }
        return -1;
    }

    public final int indexOfPreviousSignificantChar(int i2) {
        do {
            i2--;
            if (isOutOfBounds(i2)) {
                break;
            }
        } while (this.charSequence.charAt(i2) == ' ');
        if (isOutOfBounds(i2)) {
            return -1;
        }
        return i2;
    }

    public final boolean isOutOfBounds(int i2) {
        return !inBounds(i2);
    }

    public final boolean lastCharIs(char c2) {
        return this.charSequence.charAt(this.endPosition) == c2;
    }

    public final int nextIndexOfUnescaped(char c2, int i2) {
        boolean z2 = false;
        for (int i3 = i2 + 1; !isOutOfBounds(i3); i3++) {
            if (z2) {
                z2 = false;
            } else {
                CharSequence charSequence = this.charSequence;
                if ('\\' == charSequence.charAt(i3)) {
                    z2 = true;
                } else if (c2 == charSequence.charAt(i3)) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public final char nextSignificantChar(int i2) {
        CharSequence charSequence;
        do {
            i2++;
            boolean zIsOutOfBounds = isOutOfBounds(i2);
            charSequence = this.charSequence;
            if (zIsOutOfBounds) {
                break;
            }
        } while (charSequence.charAt(i2) == ' ');
        return !isOutOfBounds(i2) ? charSequence.charAt(i2) : SPACE;
    }

    public final boolean nextSignificantCharIs(char c2, int i2) {
        CharSequence charSequence;
        int i3 = i2 + 1;
        while (true) {
            boolean zIsOutOfBounds = isOutOfBounds(i3);
            charSequence = this.charSequence;
            if (zIsOutOfBounds || charSequence.charAt(i3) != ' ') {
                break;
            }
            i3++;
        }
        return !isOutOfBounds(i3) && charSequence.charAt(i3) == c2;
    }

    public final void readSignificantChar(char c2) {
        skipBlanks();
        if (currentChar() != c2) {
            throw new InvalidPathException(String.format("Expected character: %c", Character.valueOf(c2)));
        }
        incrementPosition(1);
    }

    public final void skipBlanks() {
        while (inBounds(this.position) && this.position < this.endPosition && currentChar() == ' ') {
            incrementPosition(1);
        }
    }

    public final String toString() {
        return this.charSequence.toString();
    }

    public final void trim() {
        skipBlanks();
        while (inBounds(this.position) && this.position < this.endPosition && lastCharIs(SPACE)) {
            this.endPosition--;
        }
    }
}
