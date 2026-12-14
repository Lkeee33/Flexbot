package com.amazon.rabbit.android.data.gateway;

/* JADX INFO: loaded from: classes3.dex */
public class GatewayException extends Exception {
    private static final long serialVersionUID = 1;
    private Integer errorCode;
    private HTTPHeaders httpHeaders;
    private boolean retriable;
    private String serverErrorString;

    public static class Builder {
        private Throwable cause;
        private Integer errorCode;
        private String message;
        private String serverErrorString = "";
        private boolean retriable = true;
        private HTTPHeaders httpHeaders = new HTTPHeaders();

        public GatewayException build() {
            return new GatewayException(this, 0);
        }

        public Builder withCause(Throwable th) {
            this.cause = th;
            return this;
        }

        public Builder withErrorCode(Integer num) {
            this.errorCode = num;
            return this;
        }

        public Builder withHeaders(HTTPHeaders hTTPHeaders) {
            this.httpHeaders = hTTPHeaders;
            return this;
        }

        public Builder withMessage(String str) {
            this.message = str;
            return this;
        }

        public Builder withRetriable(boolean z2) {
            this.retriable = z2;
            return this;
        }

        public Builder withServerErrorString(String str) {
            this.serverErrorString = str;
            return this;
        }
    }

    public GatewayException() {
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
    }

    private GatewayException(Builder builder) {
        super(builder.message, builder.cause);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
        this.serverErrorString = builder.serverErrorString;
        this.errorCode = builder.errorCode;
        this.retriable = builder.retriable;
        this.httpHeaders = builder.httpHeaders;
    }

    public /* synthetic */ GatewayException(Builder builder, int i2) {
        this(builder);
    }

    public GatewayException(String str) {
        super(str);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
    }

    public GatewayException(String str, Integer num) {
        super(str);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
        this.errorCode = num;
    }

    public GatewayException(String str, Throwable th) {
        super(str, th);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
    }

    public GatewayException(String str, Throwable th, Integer num) {
        super(str, th);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
        this.errorCode = num;
    }

    public GatewayException(Throwable th) {
        super(th);
        this.retriable = true;
        this.serverErrorString = "";
        this.httpHeaders = new HTTPHeaders();
    }

    public Integer errorCode() {
        return this.errorCode;
    }

    public HTTPHeaders getHttpHeaders() {
        return this.httpHeaders;
    }

    public String getServerErrorString() {
        return this.serverErrorString;
    }

    public boolean isRetriable() {
        return this.retriable;
    }
}
