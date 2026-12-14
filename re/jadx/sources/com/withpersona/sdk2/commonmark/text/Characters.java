package com.withpersona.sdk2.commonmark.text;

/* JADX INFO: loaded from: classes19.dex */
public class Characters {
    public static int find(char c2, CharSequence charSequence, int i2) {
        int length = charSequence.length();
        while (i2 < length) {
            if (charSequence.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static int findLineBreak(CharSequence charSequence, int i2) {
        int length = charSequence.length();
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == '\n' || cCharAt == '\r') {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static boolean hasNonSpace(CharSequence charSequence) {
        int length = charSequence.length();
        return skip(' ', charSequence, 0, length) != length;
    }

    public static boolean isBlank(CharSequence charSequence) {
        return skipSpaceTab(charSequence, 0, charSequence.length()) == charSequence.length();
    }

    public static boolean isLetter(CharSequence charSequence, int i2) {
        return Character.isLetter(Character.codePointAt(charSequence, i2));
    }

    public static boolean isPunctuationCodePoint(int i2) {
        switch (Character.getType(i2)) {
            default:
                if (i2 != 36 && i2 != 43 && i2 != 94 && i2 != 96 && i2 != 124 && i2 != 126) {
                    switch (i2) {
                        case 60:
                        case 61:
                        case 62:
                            break;
                        default:
                            return false;
                    }
                }
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
                return true;
        }
    }

    public static boolean isSpaceOrTab(CharSequence charSequence, int i2) {
        if (i2 >= charSequence.length()) {
            return false;
        }
        char cCharAt = charSequence.charAt(i2);
        return cCharAt == '\t' || cCharAt == ' ';
    }

    public static boolean isWhitespaceCodePoint(int i2) {
        return i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 32 || Character.getType(i2) == 12;
    }

    public static int skip(char c2, CharSequence charSequence, int i2, int i3) {
        while (i2 < i3) {
            if (charSequence.charAt(i2) != c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int skipBackwards(char c2, CharSequence charSequence, int i2, int i3) {
        while (i2 >= i3) {
            if (charSequence.charAt(i2) != c2) {
                return i2;
            }
            i2--;
        }
        return i3 - 1;
    }

    public static int skipSpaceTab(CharSequence charSequence, int i2, int i3) {
        while (i2 < i3) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int skipSpaceTabBackwards(CharSequence charSequence, int i2, int i3) {
        while (i2 >= i3) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt != '\t' && cCharAt != ' ') {
                return i2;
            }
            i2--;
        }
        return i3 - 1;
    }
}
