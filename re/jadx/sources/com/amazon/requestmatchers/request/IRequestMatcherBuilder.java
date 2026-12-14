package com.amazon.requestmatchers.request;

import com.amazon.requestmatchers.RequestMethod;
import com.amazon.requestmatchers.StringValuePattern;

/* JADX INFO: loaded from: classes18.dex */
public interface IRequestMatcherBuilder {
    IRequestMatcher build();

    IRequestMatcherBuilder resetBodyMatchers();

    IRequestMatcherBuilder withBodyMatcher(StringValuePattern stringValuePattern);

    IRequestMatcherBuilder withPath(String str);

    IRequestMatcherBuilder withPathRegex(String str);

    IRequestMatcherBuilder withRequestMatcher(IRequestMatcher iRequestMatcher);

    IRequestMatcherBuilder withRequestMethod(RequestMethod requestMethod);
}
