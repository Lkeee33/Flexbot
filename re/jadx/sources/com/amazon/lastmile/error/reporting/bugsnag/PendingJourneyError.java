package com.amazon.lastmile.error.reporting.bugsnag;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JourneyErrorStateStore.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003Je\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\fHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/amazon/lastmile/error/reporting/bugsnag/PendingJourneyError;", "", "errorType", "", "detail", "sessionId", "screen", "groupId", MetricsConfigurationConstants.SCHEMA_ID, "timestampMillis", "", "identity", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/Map;)V", "getErrorType", "()Ljava/lang/String;", "getDetail", "getSessionId", "getScreen", "getGroupId", "getSchemaId", "getTimestampMillis", "()J", "getIdentity", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PendingJourneyError {
    private final String detail;
    private final String errorType;
    private final String groupId;
    private final Map<String, String> identity;
    private final String schemaId;
    private final String screen;
    private final String sessionId;
    private final long timestampMillis;

    public PendingJourneyError(String errorType, String detail, String sessionId, String screen, String groupId, String schemaId, long j2, Map<String, String> identity) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.errorType = errorType;
        this.detail = detail;
        this.sessionId = sessionId;
        this.screen = screen;
        this.groupId = groupId;
        this.schemaId = schemaId;
        this.timestampMillis = j2;
        this.identity = identity;
    }

    public /* synthetic */ PendingJourneyError(String str, String str2, String str3, String str4, String str5, String str6, long j2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, j2, (i2 & 128) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingJourneyError copy$default(PendingJourneyError pendingJourneyError, String str, String str2, String str3, String str4, String str5, String str6, long j2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = pendingJourneyError.errorType;
        }
        if ((i2 & 2) != 0) {
            str2 = pendingJourneyError.detail;
        }
        if ((i2 & 4) != 0) {
            str3 = pendingJourneyError.sessionId;
        }
        if ((i2 & 8) != 0) {
            str4 = pendingJourneyError.screen;
        }
        if ((i2 & 16) != 0) {
            str5 = pendingJourneyError.groupId;
        }
        if ((i2 & 32) != 0) {
            str6 = pendingJourneyError.schemaId;
        }
        if ((i2 & 64) != 0) {
            j2 = pendingJourneyError.timestampMillis;
        }
        if ((i2 & 128) != 0) {
            map = pendingJourneyError.identity;
        }
        Map map2 = map;
        long j3 = j2;
        String str7 = str5;
        String str8 = str6;
        return pendingJourneyError.copy(str, str2, str3, str4, str7, str8, j3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSchemaId() {
        return this.schemaId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public final Map<String, String> component8() {
        return this.identity;
    }

    public final PendingJourneyError copy(String errorType, String detail, String sessionId, String screen, String groupId, String schemaId, long timestampMillis, Map<String, String> identity) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        Intrinsics.checkNotNullParameter(identity, "identity");
        return new PendingJourneyError(errorType, detail, sessionId, screen, groupId, schemaId, timestampMillis, identity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingJourneyError)) {
            return false;
        }
        PendingJourneyError pendingJourneyError = (PendingJourneyError) other;
        return Intrinsics.areEqual(this.errorType, pendingJourneyError.errorType) && Intrinsics.areEqual(this.detail, pendingJourneyError.detail) && Intrinsics.areEqual(this.sessionId, pendingJourneyError.sessionId) && Intrinsics.areEqual(this.screen, pendingJourneyError.screen) && Intrinsics.areEqual(this.groupId, pendingJourneyError.groupId) && Intrinsics.areEqual(this.schemaId, pendingJourneyError.schemaId) && this.timestampMillis == pendingJourneyError.timestampMillis && Intrinsics.areEqual(this.identity, pendingJourneyError.identity);
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final Map<String, String> getIdentity() {
        return this.identity;
    }

    public final String getSchemaId() {
        return this.schemaId;
    }

    public final String getScreen() {
        return this.screen;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getTimestampMillis() {
        return this.timestampMillis;
    }

    public int hashCode() {
        return this.identity.hashCode() + F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.errorType.hashCode() * 31, 31, this.detail), 31, this.sessionId), 31, this.screen), 31, this.groupId), 31, this.schemaId), 31, this.timestampMillis);
    }

    public String toString() {
        String str = this.errorType;
        String str2 = this.detail;
        String str3 = this.sessionId;
        String str4 = this.screen;
        String str5 = this.groupId;
        String str6 = this.schemaId;
        long j2 = this.timestampMillis;
        Map<String, String> map = this.identity;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PendingJourneyError(errorType=", str, ", detail=", str2, ", sessionId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", screen=", str4, ", groupId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", schemaId=", str6, ", timestampMillis=");
        sbM.append(j2);
        sbM.append(", identity=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
