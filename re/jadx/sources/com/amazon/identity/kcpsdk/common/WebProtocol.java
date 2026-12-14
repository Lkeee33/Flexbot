package com.amazon.identity.kcpsdk.common;

import com.facebook.common.util.UriUtil;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public enum WebProtocol {
    WebProtocolHttp(UriUtil.HTTP_SCHEME),
    WebProtocolHttps("https");

    private final String mValue;

    WebProtocol(String str) {
        this.mValue = str;
    }

    public String getValue() {
        return this.mValue;
    }
}
