package com.amazon.rabbit.android.inappreporting.domain;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.inappreporting.api.IssueContext;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkflowModels.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/inappreporting/domain/SessionOutcome;", "", "sopId", "", "issueType", "schemaVersion", "status", "stepReached", "issueContext", "Lcom/amazon/rabbit/android/inappreporting/api/IssueContext;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/inappreporting/api/IssueContext;)V", "getSopId", "()Ljava/lang/String;", "getIssueType", "getSchemaVersion", "getStatus", "getStepReached", "getIssueContext", "()Lcom/amazon/rabbit/android/inappreporting/api/IssueContext;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidInAppReporting-Impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SessionOutcome {
    private final IssueContext issueContext;
    private final String issueType;
    private final String schemaVersion;
    private final String sopId;
    private final String status;
    private final String stepReached;

    public SessionOutcome(String sopId, String issueType, String schemaVersion, String status, String stepReached, IssueContext issueContext) {
        Intrinsics.checkNotNullParameter(sopId, "sopId");
        Intrinsics.checkNotNullParameter(issueType, "issueType");
        Intrinsics.checkNotNullParameter(schemaVersion, "schemaVersion");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(stepReached, "stepReached");
        Intrinsics.checkNotNullParameter(issueContext, "issueContext");
        this.sopId = sopId;
        this.issueType = issueType;
        this.schemaVersion = schemaVersion;
        this.status = status;
        this.stepReached = stepReached;
        this.issueContext = issueContext;
    }

    public static /* synthetic */ SessionOutcome copy$default(SessionOutcome sessionOutcome, String str, String str2, String str3, String str4, String str5, IssueContext issueContext, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sessionOutcome.sopId;
        }
        if ((i2 & 2) != 0) {
            str2 = sessionOutcome.issueType;
        }
        if ((i2 & 4) != 0) {
            str3 = sessionOutcome.schemaVersion;
        }
        if ((i2 & 8) != 0) {
            str4 = sessionOutcome.status;
        }
        if ((i2 & 16) != 0) {
            str5 = sessionOutcome.stepReached;
        }
        if ((i2 & 32) != 0) {
            issueContext = sessionOutcome.issueContext;
        }
        String str6 = str5;
        IssueContext issueContext2 = issueContext;
        return sessionOutcome.copy(str, str2, str3, str4, str6, issueContext2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSopId() {
        return this.sopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIssueType() {
        return this.issueType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSchemaVersion() {
        return this.schemaVersion;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStepReached() {
        return this.stepReached;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final IssueContext getIssueContext() {
        return this.issueContext;
    }

    public final SessionOutcome copy(String sopId, String issueType, String schemaVersion, String status, String stepReached, IssueContext issueContext) {
        Intrinsics.checkNotNullParameter(sopId, "sopId");
        Intrinsics.checkNotNullParameter(issueType, "issueType");
        Intrinsics.checkNotNullParameter(schemaVersion, "schemaVersion");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(stepReached, "stepReached");
        Intrinsics.checkNotNullParameter(issueContext, "issueContext");
        return new SessionOutcome(sopId, issueType, schemaVersion, status, stepReached, issueContext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionOutcome)) {
            return false;
        }
        SessionOutcome sessionOutcome = (SessionOutcome) other;
        return Intrinsics.areEqual(this.sopId, sessionOutcome.sopId) && Intrinsics.areEqual(this.issueType, sessionOutcome.issueType) && Intrinsics.areEqual(this.schemaVersion, sessionOutcome.schemaVersion) && Intrinsics.areEqual(this.status, sessionOutcome.status) && Intrinsics.areEqual(this.stepReached, sessionOutcome.stepReached) && Intrinsics.areEqual(this.issueContext, sessionOutcome.issueContext);
    }

    public final IssueContext getIssueContext() {
        return this.issueContext;
    }

    public final String getIssueType() {
        return this.issueType;
    }

    public final String getSchemaVersion() {
        return this.schemaVersion;
    }

    public final String getSopId() {
        return this.sopId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStepReached() {
        return this.stepReached;
    }

    public int hashCode() {
        return this.issueContext.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.sopId.hashCode() * 31, 31, this.issueType), 31, this.schemaVersion), 31, this.status), 31, this.stepReached);
    }

    public String toString() {
        String str = this.sopId;
        String str2 = this.issueType;
        String str3 = this.schemaVersion;
        String str4 = this.status;
        String str5 = this.stepReached;
        IssueContext issueContext = this.issueContext;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SessionOutcome(sopId=", str, ", issueType=", str2, ", schemaVersion=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", status=", str4, ", stepReached=");
        sbM.append(str5);
        sbM.append(", issueContext=");
        sbM.append(issueContext);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
