package com.amazon.requestmatchers;

import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;
import com.facebook.infer.annotation.ThreadConfined;
import com.fasterxml.jackson.annotation.JsonCreator;

/* JADX INFO: loaded from: classes18.dex */
public enum RequestMethod implements NamedValueMatcher<RequestMethod> {
    GET("GET"),
    POST("POST"),
    PUT(PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD),
    DELETE("DELETE"),
    PATCH("PATCH"),
    OPTIONS("OPTIONS"),
    HEAD("HEAD"),
    TRACE("TRACE"),
    ANY(ThreadConfined.ANY);

    private final String mHttpMethod;

    RequestMethod(String str) {
        if (str == null) {
            throw new NullPointerException("Http Method name cannot be null");
        }
        this.mHttpMethod = str;
    }

    @JsonCreator
    public static RequestMethod fromString(String str) {
        return valueOf(str);
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public String getExpected() {
        return getName();
    }

    @Override // com.amazon.requestmatchers.NamedValueMatcher
    public String getName() {
        return this.mHttpMethod;
    }

    @Override // com.amazon.requestmatchers.ValueMatcher
    public MatchResult match(RequestMethod requestMethod) {
        return MatchResult.of(equals(ANY) || equals(requestMethod));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mHttpMethod;
    }
}
