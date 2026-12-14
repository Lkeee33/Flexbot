package net.minidev.json;

import java.io.IOException;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: loaded from: classes20.dex */
public class JStylerObj {
    public static final Escape4Web ESCAPE4Web;
    public static final EscapeLT ESCAPE_LT;
    public static final MPAgressive MP_AGGRESIVE;
    public static final MPSimple MP_SIMPLE;
    public static final MPTrue MP_TRUE;

    public static class Escape4Web implements StringProtector {
        private Escape4Web() {
        }

        public /* synthetic */ Escape4Web(int i2) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.StringProtector
        public final void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt == '/') {
                        appendable.append("\\/");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt(cCharAt & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Error");
            }
        }
    }

    public static class EscapeLT implements StringProtector {
        private EscapeLT() {
        }

        public /* synthetic */ EscapeLT(int i2) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.StringProtector
        public final void escape(String str, Appendable appendable) {
            try {
                int length = str.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = str.charAt(i2);
                    if (cCharAt == '\f') {
                        appendable.append("\\f");
                    } else if (cCharAt == '\r') {
                        appendable.append("\\r");
                    } else if (cCharAt == '\"') {
                        appendable.append("\\\"");
                    } else if (cCharAt != '\\') {
                        switch (cCharAt) {
                            case '\b':
                                appendable.append("\\b");
                                break;
                            case '\t':
                                appendable.append("\\t");
                                break;
                            case '\n':
                                appendable.append("\\n");
                                break;
                            default:
                                if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                    appendable.append(cCharAt);
                                } else {
                                    appendable.append("\\u");
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                    appendable.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                    appendable.append("0123456789ABCDEF".charAt(cCharAt & 15));
                                }
                                break;
                        }
                    } else {
                        appendable.append("\\\\");
                    }
                }
            } catch (IOException unused) {
                throw new RuntimeException("Impossible Exception");
            }
        }
    }

    public static class MPAgressive implements MustProtect {
        private MPAgressive() {
        }

        public /* synthetic */ MPAgressive(int i2) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.MustProtect
        public final boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if (JStylerObj.isSpecial(cCharAt) || JStylerObj.isUnicode(cCharAt)) {
                return true;
            }
            for (int i2 = 1; i2 < length; i2++) {
                char cCharAt2 = str.charAt(i2);
                if (JStylerObj.isSpecialClose(cCharAt2) || JStylerObj.isUnicode(cCharAt2)) {
                    return true;
                }
            }
            if (JStylerObj.isKeyword(str)) {
                return true;
            }
            char cCharAt3 = str.charAt(0);
            if ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '-') {
                int i3 = 1;
                while (i3 < length) {
                    cCharAt3 = str.charAt(i3);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i3++;
                }
                if (i3 == length) {
                    return true;
                }
                if (cCharAt3 == '.') {
                    i3++;
                }
                while (i3 < length) {
                    cCharAt3 = str.charAt(i3);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i3++;
                }
                if (i3 == length) {
                    return true;
                }
                if (cCharAt3 == 'E' || cCharAt3 == 'e') {
                    int i4 = i3 + 1;
                    if (i4 == length) {
                        return false;
                    }
                    char cCharAt4 = str.charAt(i4);
                    if (cCharAt4 == '+' || cCharAt4 == '-') {
                        i3 += 2;
                        str.charAt(i3);
                    } else {
                        i3 = i4;
                    }
                }
                if (i3 == length) {
                    return false;
                }
                while (i3 < length) {
                    char cCharAt5 = str.charAt(i3);
                    if (cCharAt5 < '0' || cCharAt5 > '9') {
                        break;
                    }
                    i3++;
                }
                if (i3 == length) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class MPSimple implements MustProtect {
        private MPSimple() {
        }

        public /* synthetic */ MPSimple(int i2) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.MustProtect
        public final boolean mustBeProtect(String str) {
            if (str == null) {
                return false;
            }
            int length = str.length();
            if (length == 0 || str.trim() != str) {
                return true;
            }
            char cCharAt = str.charAt(0);
            if ((cCharAt >= '0' && cCharAt <= '9') || cCharAt == '-') {
                return true;
            }
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt2 = str.charAt(i2);
                if (JStylerObj.isSpace(cCharAt2) || JStylerObj.isSpecial(cCharAt2) || JStylerObj.isSpecialChar(cCharAt2) || JStylerObj.isUnicode(cCharAt2)) {
                    return true;
                }
            }
            return JStylerObj.isKeyword(str);
        }
    }

    public static class MPTrue implements MustProtect {
        private MPTrue() {
        }

        public /* synthetic */ MPTrue(int i2) {
            this();
        }

        @Override // net.minidev.json.JStylerObj.MustProtect
        public final boolean mustBeProtect(String str) {
            return true;
        }
    }

    public interface MustProtect {
        boolean mustBeProtect(String str);
    }

    public interface StringProtector {
        void escape(String str, Appendable appendable);
    }

    static {
        int i2 = 0;
        MP_SIMPLE = new MPSimple(i2);
        MP_TRUE = new MPTrue(i2);
        MP_AGGRESIVE = new MPAgressive(i2);
        ESCAPE_LT = new EscapeLT(i2);
        ESCAPE4Web = new Escape4Web(i2);
    }

    public static boolean isKeyword(String str) {
        if (str.length() < 3) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'n') {
            return str.equals("null");
        }
        if (cCharAt == 't') {
            return str.equals("true");
        }
        if (cCharAt == 'f') {
            return str.equals("false");
        }
        if (cCharAt == 'N') {
            return str.equals(OrdinateFormat.REP_NAN);
        }
        return false;
    }

    public static boolean isSpace(char c2) {
        return c2 == '\r' || c2 == '\n' || c2 == '\t' || c2 == ' ';
    }

    public static boolean isSpecial(char c2) {
        return c2 == '{' || c2 == '[' || c2 == ',' || c2 == '}' || c2 == ']' || c2 == ':' || c2 == '\'' || c2 == '\"';
    }

    public static boolean isSpecialChar(char c2) {
        return c2 == '\b' || c2 == '\f' || c2 == '\n';
    }

    public static boolean isSpecialClose(char c2) {
        return c2 == '}' || c2 == ']' || c2 == ',' || c2 == ':';
    }

    public static boolean isSpecialOpen(char c2) {
        return c2 == '{' || c2 == '[' || c2 == ',' || c2 == ':';
    }

    public static boolean isUnicode(char c2) {
        if (c2 >= 0 && c2 <= 31) {
            return true;
        }
        if (c2 < 127 || c2 > 159) {
            return c2 >= 8192 && c2 <= 8447;
        }
        return true;
    }
}
