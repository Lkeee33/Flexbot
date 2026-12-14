package com.amazon.rabbit.android.data.gateway;

import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class HTTPResponse<R, E> {
    private final HTTPHeaders mHeaders;
    private final int mStatusCode;

    public static class ErrorResponse<R, E> extends HTTPResponse<R, E> {
        private final E mError;

        public ErrorResponse(int i2, HTTPHeaders hTTPHeaders, E e2) {
            super(i2, hTTPHeaders, 0);
            this.mError = e2;
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public E getError() {
            return this.mError;
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public R getResponse() {
            throw new NoSuchElementException();
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public boolean isSuccess() {
            return false;
        }
    }

    public static class SuccessResponse<R, E> extends HTTPResponse<R, E> {
        private final R mResponse;

        public SuccessResponse(int i2, HTTPHeaders hTTPHeaders, R r2) {
            super(i2, hTTPHeaders, 0);
            this.mResponse = r2;
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public E getError() {
            throw new NoSuchElementException();
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public R getResponse() {
            return this.mResponse;
        }

        @Override // com.amazon.rabbit.android.data.gateway.HTTPResponse
        public boolean isSuccess() {
            return true;
        }
    }

    private HTTPResponse(int i2, HTTPHeaders hTTPHeaders) {
        this.mStatusCode = i2;
        this.mHeaders = hTTPHeaders;
    }

    public /* synthetic */ HTTPResponse(int i2, HTTPHeaders hTTPHeaders, int i3) {
        this(i2, hTTPHeaders);
    }

    public static <R, E> HTTPResponse<R, E> forError(int i2, HTTPHeaders hTTPHeaders, E e2) {
        Preconditions.checkArgument(i2 / 100 >= 4, "Error with a success code:" + i2);
        return new ErrorResponse(i2, hTTPHeaders, e2);
    }

    public static <R, E> HTTPResponse<R, E> forError(int i2, E e2) {
        return forError(i2, new HTTPHeaders(), e2);
    }

    public static <R, E> HTTPResponse<R, E> forSuccess(int i2, HTTPHeaders hTTPHeaders, R r2) {
        Preconditions.checkArgument(i2 / 100 == 2, "Success with an error code: " + i2);
        return new SuccessResponse(i2, hTTPHeaders, r2);
    }

    public static <R, E> HTTPResponse<R, E> forSuccess(int i2, R r2) {
        return forSuccess(i2, new HTTPHeaders(), r2);
    }

    public abstract E getError();

    public HTTPHeaders getHeaders() {
        return this.mHeaders;
    }

    public abstract R getResponse();

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public abstract boolean isSuccess();
}
