package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes18.dex */
public class RegexPattern extends AbstractRegexPattern {
    public RegexPattern(@JsonProperty("matches") String str) {
        super(str);
    }

    public String getMatches() {
        return this.expectedValue;
    }
}
