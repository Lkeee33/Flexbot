package com.google.common.base;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public final class JdkPattern extends CommonPattern implements Serializable {
    private static final long serialVersionUID = 0;
    public final Pattern pattern;

    public static final class JdkMatcher extends CommonMatcher {
        public final Matcher matcher;

        public JdkMatcher(Matcher matcher) {
            this.matcher = (Matcher) Preconditions.checkNotNull(matcher);
        }

        @Override // com.google.common.base.CommonMatcher
        public final int end() {
            return this.matcher.end();
        }

        @Override // com.google.common.base.CommonMatcher
        public final boolean find(int i2) {
            return this.matcher.find(i2);
        }

        @Override // com.google.common.base.CommonMatcher
        public final int start() {
            return this.matcher.start();
        }
    }

    public JdkPattern(Pattern pattern) {
        this.pattern = (Pattern) Preconditions.checkNotNull(pattern);
    }

    @Override // com.google.common.base.CommonPattern
    public final int flags() {
        return this.pattern.flags();
    }

    @Override // com.google.common.base.CommonPattern
    public final JdkMatcher matcher(CharSequence charSequence) {
        return new JdkMatcher(this.pattern.matcher(charSequence));
    }

    @Override // com.google.common.base.CommonPattern
    public final String pattern() {
        return this.pattern.pattern();
    }

    public final String toString() {
        return this.pattern.toString();
    }
}
