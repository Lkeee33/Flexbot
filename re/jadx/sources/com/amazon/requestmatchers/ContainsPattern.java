package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes18.dex */
public class ContainsPattern extends StringValuePattern {
    public ContainsPattern(@JsonProperty("contains") String str) {
        super(str);
    }

    public String getContains() {
        return this.expectedValue;
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return MatchResult.of(str != null && str.contains(this.expectedValue));
    }
}
