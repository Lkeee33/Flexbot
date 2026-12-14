package com.amazon.requestmatchers;

import com.fasterxml.jackson.annotation.JsonIgnore;

/* JADX INFO: loaded from: classes18.dex */
public interface NamedValueMatcher<T> extends ValueMatcher<T> {
    @JsonIgnore
    String getExpected();

    @JsonIgnore
    String getName();
}
