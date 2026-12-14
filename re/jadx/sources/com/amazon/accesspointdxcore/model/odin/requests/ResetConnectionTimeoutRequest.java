package com.amazon.accesspointdxcore.model.odin.requests;

/* JADX INFO: loaded from: classes22.dex */
public class ResetConnectionTimeoutRequest implements OdinRequest {
    private Integer idleTimeout;
    private Integer notifyBeforeTimeout;

    public ResetConnectionTimeoutRequest(Integer num, Integer num2) {
        if (num == null) {
            throw new NullPointerException("idleTimeout is marked non-null but is null");
        }
        if (num2 == null) {
            throw new NullPointerException("notifyBeforeTimeout is marked non-null but is null");
        }
        this.idleTimeout = num;
        this.notifyBeforeTimeout = num2;
    }

    public Integer getIdleTimeout() {
        return this.idleTimeout;
    }

    public Integer getNotifyBeforeTimeout() {
        return this.notifyBeforeTimeout;
    }
}
