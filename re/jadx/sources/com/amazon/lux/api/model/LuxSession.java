package com.amazon.lux.api.model;

import com.amazon.lux.api.Lux;
import com.amazon.lux.api.LuxPublisher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LuxSession.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B-\b\u0000\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/amazon/lux/api/model/LuxSession;", "", "publisher", "Lcom/amazon/lux/api/LuxPublisher;", "sessionType", "Lcom/amazon/lux/api/model/LuxSessionType;", "sessionId", "", "rootSessionId", "<init>", "(Lcom/amazon/lux/api/LuxPublisher;Lcom/amazon/lux/api/model/LuxSessionType;Ljava/lang/String;Ljava/lang/String;)V", "getPublisher", "()Lcom/amazon/lux/api/LuxPublisher;", "getSessionType", "()Lcom/amazon/lux/api/model/LuxSessionType;", "getSessionId", "()Ljava/lang/String;", "getRootSessionId", "close", "", "LuxAndroidMobileAnalytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LuxSession {
    private final LuxPublisher<?> publisher;
    private final String rootSessionId;
    private final String sessionId;
    private final LuxSessionType sessionType;

    public LuxSession(LuxPublisher<?> publisher, LuxSessionType sessionType, String sessionId, String rootSessionId) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(sessionType, "sessionType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(rootSessionId, "rootSessionId");
        this.publisher = publisher;
        this.sessionType = sessionType;
        this.sessionId = sessionId;
        this.rootSessionId = rootSessionId;
    }

    public final void close() {
        Lux.INSTANCE.closeSession$LuxAndroidMobileAnalytics_release(this.sessionType);
    }

    public final LuxPublisher<?> getPublisher() {
        return this.publisher;
    }

    public final String getRootSessionId() {
        return this.rootSessionId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final LuxSessionType getSessionType() {
        return this.sessionType;
    }
}
