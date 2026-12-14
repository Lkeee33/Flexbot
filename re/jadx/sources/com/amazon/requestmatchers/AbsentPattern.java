package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes18.dex */
public class AbsentPattern extends StringValuePattern {
    public AbsentPattern(@JsonProperty("absent") String str) {
        super(str);
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(String str) {
        return MatchResult.of(str == null);
    }
}
