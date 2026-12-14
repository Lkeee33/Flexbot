package com.jayway.jsonpath.internal;

import androidx.camera.video.Recorder$RecordingRecord$$ExternalSyntheticOutline0;
import com.jayway.jsonpath.JsonPathException;
import java.io.Closeable;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes16.dex */
public final class Utils {
    private Utils() {
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static String concat(CharSequence... charSequenceArr) {
        if (charSequenceArr.length == 0) {
            return "";
        }
        if (charSequenceArr.length == 1) {
            return charSequenceArr[0].toString();
        }
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < charSequenceArr.length; i4++) {
            int length = charSequenceArr[i4].length();
            i3 += length;
            if (i2 != -2 && length > 0) {
                i2 = i2 == -1 ? i4 : -2;
            }
        }
        if (i3 == 0) {
            return "";
        }
        if (i2 > 0) {
            return charSequenceArr[i2].toString();
        }
        StringBuilder sb = new StringBuilder(i3);
        for (CharSequence charSequence : charSequenceArr) {
            sb.append(charSequence);
        }
        return sb.toString();
    }

    public static String escape(String str, boolean z2) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringWriter stringWriter = new StringWriter(length * 2);
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt > 4095) {
                stringWriter.write("\\u" + hex(cCharAt));
            } else if (cCharAt > 255) {
                stringWriter.write("\\u0" + hex(cCharAt));
            } else if (cCharAt > 127) {
                stringWriter.write("\\u00" + hex(cCharAt));
            } else if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        stringWriter.write(92);
                        stringWriter.write(98);
                        break;
                    case '\t':
                        stringWriter.write(92);
                        stringWriter.write(116);
                        break;
                    case '\n':
                        stringWriter.write(92);
                        stringWriter.write(110);
                        break;
                    case 11:
                    default:
                        if (cCharAt > 15) {
                            stringWriter.write("\\u00" + hex(cCharAt));
                        } else {
                            stringWriter.write("\\u000" + hex(cCharAt));
                        }
                        break;
                    case '\f':
                        stringWriter.write(92);
                        stringWriter.write(102);
                        break;
                    case '\r':
                        stringWriter.write(92);
                        stringWriter.write(114);
                        break;
                }
            } else if (cCharAt == '\"') {
                stringWriter.write(92);
                stringWriter.write(34);
            } else if (cCharAt == '\'') {
                if (z2) {
                    stringWriter.write(92);
                }
                stringWriter.write(39);
            } else if (cCharAt == '/') {
                stringWriter.write(92);
                stringWriter.write(47);
            } else if (cCharAt != '\\') {
                stringWriter.write(cCharAt);
            } else {
                stringWriter.write(92);
                stringWriter.write(92);
            }
        }
        return stringWriter.toString();
    }

    public static String hex(char c2) {
        return Integer.toHexString(c2).toUpperCase();
    }

    public static int indexOf(CharSequence charSequence, CharSequence charSequence2, int i2) {
        return charSequence.toString().indexOf(charSequence2.toString(), i2);
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static void isTrue(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static String join(String str, Iterable<?> iterable) {
        return join(str, "", iterable);
    }

    public static String join(String str, String str2, Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sbM = Recorder$RecordingRecord$$ExternalSyntheticOutline0.m(str2);
        sbM.append(it.next());
        sbM.append(str2);
        while (it.hasNext()) {
            sbM.append(str);
            sbM.append(str2);
            sbM.append(it.next());
            sbM.append(str2);
        }
        return sbM.toString();
    }

    public static <T extends CharSequence> T notEmpty(T t2, String str, Object... objArr) {
        if (t2 == null || t2.length() == 0) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
        return t2;
    }

    public static <T> T notNull(T t2, String str, Object... objArr) {
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static void onlyOneIsTrue(String str, boolean... zArr) {
        if (!onlyOneIsTrueNonThrow(zArr)) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean onlyOneIsTrueNonThrow(boolean... zArr) {
        int i2 = 0;
        for (boolean z2 : zArr) {
            if (z2 && (i2 = i2 + 1) > 1) {
                return false;
            }
        }
        return 1 == i2;
    }

    public static String toString(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static String unescape(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringWriter stringWriter = new StringWriter(length);
        StringBuilder sb = new StringBuilder(4);
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (z3) {
                sb.append(cCharAt);
                if (sb.length() == 4) {
                    try {
                        stringWriter.write((char) Integer.parseInt(sb.toString(), 16));
                        sb.setLength(0);
                        z2 = false;
                        z3 = false;
                    } catch (NumberFormatException e2) {
                        throw new JsonPathException("Unable to parse unicode value: " + ((Object) sb), e2);
                    }
                } else {
                    continue;
                }
            } else if (z2) {
                if (cCharAt == '\"') {
                    stringWriter.write(34);
                } else if (cCharAt == '\'') {
                    stringWriter.write(39);
                } else if (cCharAt == '\\') {
                    stringWriter.write(92);
                } else if (cCharAt == 'b') {
                    stringWriter.write(8);
                } else if (cCharAt == 'f') {
                    stringWriter.write(12);
                } else if (cCharAt == 'n') {
                    stringWriter.write(10);
                } else if (cCharAt == 'r') {
                    stringWriter.write(13);
                } else if (cCharAt == 't') {
                    stringWriter.write(9);
                } else if (cCharAt != 'u') {
                    stringWriter.write(cCharAt);
                } else {
                    z2 = false;
                    z3 = true;
                }
                z2 = false;
            } else if (cCharAt == '\\') {
                z2 = true;
            } else {
                stringWriter.write(cCharAt);
            }
        }
        if (z2) {
            stringWriter.write(92);
        }
        return stringWriter.toString();
    }
}
