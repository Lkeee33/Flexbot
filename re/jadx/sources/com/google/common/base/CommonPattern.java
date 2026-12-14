package com.google.common.base;

/* JADX INFO: loaded from: classes12.dex */
public abstract class CommonPattern {
    public static CommonPattern compile(String str) {
        return Platform.compilePattern(str);
    }

    public static boolean isPcreLike() {
        return Platform.patternCompilerIsPcreLike();
    }

    public abstract int flags();

    public abstract JdkPattern.JdkMatcher matcher(CharSequence charSequence);

    public abstract String pattern();
}
