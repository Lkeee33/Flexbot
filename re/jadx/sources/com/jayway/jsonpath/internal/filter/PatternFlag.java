package com.jayway.jsonpath.internal.filter;

import io.ktor.util.date.GMTDateParser;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes16.dex */
public enum PatternFlag {
    UNIX_LINES(1, GMTDateParser.DAY_OF_MONTH),
    CASE_INSENSITIVE(2, 'i'),
    COMMENTS(4, 'x'),
    MULTILINE(8, GMTDateParser.MINUTES),
    DOTALL(32, GMTDateParser.SECONDS),
    UNICODE_CASE(64, AbstractJsonLexerKt.UNICODE_ESC),
    UNICODE_CHARACTER_CLASS(256, Matrix.MATRIX_TYPE_RANDOM_UT);

    private final int code;
    private final char flag;

    PatternFlag(int i2, char c2) {
        this.code = i2;
        this.flag = c2;
    }

    private static int getCodeByFlag(char c2) {
        for (PatternFlag patternFlag : values()) {
            if (patternFlag.flag == c2) {
                return patternFlag.code;
            }
        }
        return 0;
    }

    public static int parseFlags(char[] cArr) {
        int codeByFlag = 0;
        for (char c2 : cArr) {
            codeByFlag |= getCodeByFlag(c2);
        }
        return codeByFlag;
    }

    public static String parseFlags(int i2) {
        StringBuilder sb = new StringBuilder();
        for (PatternFlag patternFlag : values()) {
            int i3 = patternFlag.code;
            if ((i3 & i2) == i3) {
                sb.append(patternFlag.flag);
            }
        }
        return sb.toString();
    }
}
