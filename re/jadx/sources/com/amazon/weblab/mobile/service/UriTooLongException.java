package com.amazon.weblab.mobile.service;

/* JADX INFO: loaded from: classes18.dex */
class UriTooLongException extends RuntimeException {
    private int uriLength;

    public UriTooLongException(String str, int i2) {
        super(str);
        this.uriLength = i2;
    }

    public int getUriLength() {
        return this.uriLength;
    }
}
