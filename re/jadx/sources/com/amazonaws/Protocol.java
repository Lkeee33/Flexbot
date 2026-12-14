package com.amazonaws;

import com.facebook.common.util.UriUtil;

/* JADX INFO: loaded from: classes18.dex */
public enum Protocol {
    HTTP(UriUtil.HTTP_SCHEME),
    HTTPS("https");

    private final String protocol;

    Protocol(String str) {
        this.protocol = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.protocol;
    }
}
