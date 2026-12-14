package com.amazon.requestmatchers;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes18.dex */
public abstract class AbstractRegexPattern extends StringValuePattern {
    protected final Pattern pattern;

    public AbstractRegexPattern(String str) {
        super(str);
        this.pattern = Pattern.compile(str, 32);
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return MatchResult.of(str != null && this.pattern.matcher(str).matches());
    }
}
