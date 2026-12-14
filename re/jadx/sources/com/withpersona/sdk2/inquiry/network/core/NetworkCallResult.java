package com.withpersona.sdk2.inquiry.network.core;

/* JADX INFO: loaded from: classes19.dex */
public abstract class NetworkCallResult<T> {

    public static final class Failure<T> extends NetworkCallResult<T> {
        public final InternalErrorInfo.NetworkErrorInfo networkErrorInfo;

        public Failure(InternalErrorInfo.NetworkErrorInfo networkErrorInfo) {
            super(0);
            this.networkErrorInfo = networkErrorInfo;
        }
    }

    public static final class Success<T> extends NetworkCallResult<T> {
        public final T response;

        public Success(T t2) {
            super(0);
            this.response = t2;
        }
    }

    private NetworkCallResult() {
    }

    public /* synthetic */ NetworkCallResult(int i2) {
        this();
    }
}
