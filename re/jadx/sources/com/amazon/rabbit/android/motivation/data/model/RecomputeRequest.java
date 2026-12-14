package com.amazon.rabbit.android.motivation.data.model;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.data.TransporterMotivationStateMachineProvider;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecomputeRequest.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/motivation/data/model/RecomputeRequest;", "", "screenType", "", "sessionId", TransporterMotivationStateMachineProvider.RECOMPUTE_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenType", "()Ljava/lang/String;", "getSessionId", "getRecomputeId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitTransporterMotivation-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecomputeRequest {
    private final String recomputeId;
    private final String screenType;
    private final String sessionId;

    public RecomputeRequest(String screenType, String sessionId, String recomputeId) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(recomputeId, "recomputeId");
        this.screenType = screenType;
        this.sessionId = sessionId;
        this.recomputeId = recomputeId;
    }

    public static /* synthetic */ RecomputeRequest copy$default(RecomputeRequest recomputeRequest, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recomputeRequest.screenType;
        }
        if ((i2 & 2) != 0) {
            str2 = recomputeRequest.sessionId;
        }
        if ((i2 & 4) != 0) {
            str3 = recomputeRequest.recomputeId;
        }
        return recomputeRequest.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecomputeId() {
        return this.recomputeId;
    }

    public final RecomputeRequest copy(String screenType, String sessionId, String recomputeId) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(recomputeId, "recomputeId");
        return new RecomputeRequest(screenType, sessionId, recomputeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecomputeRequest)) {
            return false;
        }
        RecomputeRequest recomputeRequest = (RecomputeRequest) other;
        return Intrinsics.areEqual(this.screenType, recomputeRequest.screenType) && Intrinsics.areEqual(this.sessionId, recomputeRequest.sessionId) && Intrinsics.areEqual(this.recomputeId, recomputeRequest.recomputeId);
    }

    public final String getRecomputeId() {
        return this.recomputeId;
    }

    public final String getScreenType() {
        return this.screenType;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return this.recomputeId.hashCode() + c$$ExternalSyntheticOutline0.m(this.screenType.hashCode() * 31, 31, this.sessionId);
    }

    public String toString() {
        String str = this.screenType;
        String str2 = this.sessionId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RecomputeRequest(screenType=", str, ", sessionId=", str2, ", recomputeId="), this.recomputeId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
