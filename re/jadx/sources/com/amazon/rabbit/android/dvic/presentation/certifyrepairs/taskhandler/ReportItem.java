package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.taskhandler;

import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CertifyRepairsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/taskhandler/ReportItem;", "", "issueId", "", "isCertified", "", "<init>", "(Ljava/lang/String;Z)V", "getIssueId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReportItem {
    public static final int $stable = 0;
    private final boolean isCertified;
    private final String issueId;

    public ReportItem(String issueId, boolean z2) {
        Intrinsics.checkNotNullParameter(issueId, "issueId");
        this.issueId = issueId;
        this.isCertified = z2;
    }

    public static /* synthetic */ ReportItem copy$default(ReportItem reportItem, String str, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = reportItem.issueId;
        }
        if ((i2 & 2) != 0) {
            z2 = reportItem.isCertified;
        }
        return reportItem.copy(str, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIssueId() {
        return this.issueId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCertified() {
        return this.isCertified;
    }

    public final ReportItem copy(String issueId, boolean isCertified) {
        Intrinsics.checkNotNullParameter(issueId, "issueId");
        return new ReportItem(issueId, isCertified);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportItem)) {
            return false;
        }
        ReportItem reportItem = (ReportItem) other;
        return Intrinsics.areEqual(this.issueId, reportItem.issueId) && this.isCertified == reportItem.isCertified;
    }

    public final String getIssueId() {
        return this.issueId;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isCertified) + (this.issueId.hashCode() * 31);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public String toString() {
        return FloatFloatMap$$ExternalSyntheticOutline1.m("ReportItem(issueId=", this.issueId, ", isCertified=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isCertified);
    }
}
