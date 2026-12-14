package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes18.dex */
public class AnythingPattern extends StringValuePattern {
    public AnythingPattern() {
        this("(always)");
    }

    public AnythingPattern(@JsonProperty("anything") String str) {
        super(str);
    }

    public String getAnything() {
        return "anything";
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return MatchResult.exactMatch();
    }

    @Override // com.amazon.requestmatchers.StringValuePattern
    public String toString() {
        return "anything";
    }
}
