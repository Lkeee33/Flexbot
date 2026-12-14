package com.withpersona.sdk2.inquiry.network.core;

/* JADX INFO: loaded from: classes19.dex */
public final class InternalErrorException extends RuntimeException {
    public final InternalErrorInfo errorInfo;

    public InternalErrorException(InternalErrorInfo.NetworkErrorInfo networkErrorInfo) {
        this.errorInfo = networkErrorInfo;
    }
}
