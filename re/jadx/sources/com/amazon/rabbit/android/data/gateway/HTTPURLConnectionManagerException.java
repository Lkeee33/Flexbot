package com.amazon.rabbit.android.data.gateway;

/* JADX INFO: loaded from: classes3.dex */
public class HTTPURLConnectionManagerException extends Exception {
    private static final long serialVersionUID = 1;
    public final String mErrorString;
    public final HTTPHeaders mHeaders;
    public final int mHttpStatus;

    public HTTPURLConnectionManagerException() {
        this.mHttpStatus = -1;
        this.mErrorString = null;
        this.mHeaders = new HTTPHeaders();
    }

    public HTTPURLConnectionManagerException(String str) {
        super(str);
        this.mHttpStatus = -1;
        this.mErrorString = null;
        this.mHeaders = new HTTPHeaders();
    }

    public HTTPURLConnectionManagerException(String str, int i2) {
        super(str);
        this.mHttpStatus = i2;
        this.mErrorString = null;
        this.mHeaders = new HTTPHeaders();
    }

    public HTTPURLConnectionManagerException(String str, int i2, HTTPHeaders hTTPHeaders) {
        super(str);
        this.mHttpStatus = i2;
        this.mErrorString = null;
        this.mHeaders = hTTPHeaders;
    }

    public HTTPURLConnectionManagerException(String str, int i2, HTTPHeaders hTTPHeaders, String str2) {
        super(str);
        this.mHttpStatus = i2;
        this.mErrorString = str2;
        this.mHeaders = hTTPHeaders;
    }

    public HTTPURLConnectionManagerException(String str, int i2, String str2) {
        super(str);
        this.mHttpStatus = i2;
        this.mErrorString = str2;
        this.mHeaders = new HTTPHeaders();
    }

    public HTTPURLConnectionManagerException(String str, HTTPHeaders hTTPHeaders, Exception exc) {
        super(str, exc);
        this.mHttpStatus = -1;
        this.mErrorString = null;
        this.mHeaders = hTTPHeaders;
    }

    public HTTPURLConnectionManagerException(String str, Throwable th) {
        super(str, th);
        this.mHttpStatus = -1;
        this.mErrorString = null;
        this.mHeaders = new HTTPHeaders();
    }

    public HTTPURLConnectionManagerException(Throwable th) {
        super(th);
        this.mHttpStatus = -1;
        this.mErrorString = null;
        this.mHeaders = new HTTPHeaders();
    }
}
