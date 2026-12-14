package com.amazon.rabbit.activityhub.objectives;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifetimeCompliments.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/activityhub/objectives/LifetimeCompliments;", "", "transporterId", "", "compliments", "", "Lcom/amazon/rabbit/activityhub/objectives/Compliment;", "requestId", "timestampInEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V", "getTransporterId", "()Ljava/lang/String;", "getCompliments", "()Ljava/util/List;", "getRequestId", "getTimestampInEpochMillis", "()J", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LifetimeCompliments {
    public static final int $stable = 8;
    private final List<Compliment> compliments;
    private final String requestId;
    private final long timestampInEpochMillis;
    private final String transporterId;

    public LifetimeCompliments(String transporterId, List<Compliment> compliments, String requestId, long j2) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        Intrinsics.checkNotNullParameter(compliments, "compliments");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.transporterId = transporterId;
        this.compliments = compliments;
        this.requestId = requestId;
        this.timestampInEpochMillis = j2;
    }

    public final List<Compliment> getCompliments() {
        return this.compliments;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final long getTimestampInEpochMillis() {
        return this.timestampInEpochMillis;
    }

    public final String getTransporterId() {
        return this.transporterId;
    }
}
