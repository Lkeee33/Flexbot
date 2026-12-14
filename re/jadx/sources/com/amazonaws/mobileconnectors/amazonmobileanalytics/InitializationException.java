package com.amazonaws.mobileconnectors.amazonmobileanalytics;

import com.amazonaws.AmazonClientException;

/* JADX INFO: loaded from: classes18.dex */
@Deprecated
public class InitializationException extends AmazonClientException {
    private static final long serialVersionUID = 2413377589460950524L;

    public InitializationException(String str) {
        super(str);
    }

    public InitializationException(String str, Throwable th) {
        super(str, th);
    }
}
