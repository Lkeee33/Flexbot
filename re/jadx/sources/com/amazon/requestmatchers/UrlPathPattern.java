package com.amazon.requestmatchers;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Objects;

/* JADX INFO: loaded from: classes18.dex */
public class UrlPathPattern implements NamedValueMatcher<String> {
    protected final StringValuePattern pattern;
    private final boolean regex;

    public UrlPathPattern(StringValuePattern stringValuePattern, boolean z2) {
        this.pattern = stringValuePattern;
        this.regex = z2;
    }

    public static UrlPathPattern fromOneOf(String str, String str2) {
        if (str != null) {
            return new UrlPathPattern(new EqualToPattern(str), false);
        }
        return str2 != null ? new UrlPathPattern(new RegexPattern(str2), true) : new UrlPathPattern(new AnythingPattern(), false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            UrlPathPattern urlPathPattern = (UrlPathPattern) obj;
            if (this.regex == urlPathPattern.regex && Objects.equals(this.pattern, urlPathPattern.pattern)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public String getExpected() {
        return this.pattern.expectedValue;
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public String getName() {
        return this.pattern.getName();
    }

    @JsonValue
    public StringValuePattern getPattern() {
        return this.pattern;
    }

    public int hashCode() {
        return Objects.hash(this.pattern, Boolean.valueOf(this.regex));
    }

    public boolean isRegex() {
        return this.regex;
    }

    public boolean isSpecified() {
        return this.pattern.getClass() != AnythingPattern.class;
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return this.pattern.match(str);
    }

    public String toString() {
        return TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("path and query ", this.pattern.toString());
    }
}
