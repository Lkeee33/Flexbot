package com.amazon.rabbit.android.data.gateway;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeprioritizedThrottlingException.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\tR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/DeprioritizedThrottlingException;", "Lcom/amazon/rabbit/android/data/gateway/HTTPURLConnectionManagerException;", "message", "", "httpStatus", "", "<init>", "(Ljava/lang/String;I)V", "requestId", "(Ljava/lang/String;ILjava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "Companion", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeprioritizedThrottlingException extends HTTPURLConnectionManagerException {
    public static final String DEPRIORITIZED_THROTTLE_EXCEPTION = "DeprioritizedThrottleException";
    private final String requestId;

    public DeprioritizedThrottlingException(String str, int i2) {
        super(str, i2);
        this.requestId = null;
    }

    public DeprioritizedThrottlingException(String str, int i2, String str2) {
        super(str, i2);
        this.requestId = str2;
    }

    public final String getRequestId() {
        return this.requestId;
    }
}
