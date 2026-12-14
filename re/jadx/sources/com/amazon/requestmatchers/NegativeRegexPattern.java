package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes18.dex */
public class NegativeRegexPattern extends AbstractRegexPattern {
    public NegativeRegexPattern(@JsonProperty("doesNotMatch") String str) {
        super(str);
    }

    private MatchResult invert(final MatchResult matchResult) {
        return new MatchResult() { // from class: com.amazon.requestmatchers.NegativeRegexPattern.1
            @Override // com.amazon.requestmatchers.MatchResult
            public double getDistance() {
                return 1.0d - matchResult.getDistance();
            }

            @Override // com.amazon.requestmatchers.MatchResult
            public boolean isExactMatch() {
                return !matchResult.isExactMatch();
            }
        };
    }

    public String getDoesNotMatch() {
        return this.expectedValue;
    }

    @Override // com.amazon.requestmatchers.AbstractRegexPattern, com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return invert(super.match(str));
    }
}
