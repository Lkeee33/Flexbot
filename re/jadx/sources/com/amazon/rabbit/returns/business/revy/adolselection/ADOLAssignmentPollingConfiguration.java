package com.amazon.rabbit.returns.business.revy.adolselection;

import androidx.camera.view.PendingValue$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.reusablephotocomponent.capturephoto.takephoto.TakePhotoTaskHandlerContractKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.cms.CCMParameters$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentPollingConfiguration;", "", "pollIntervalMillis", "", "totalBudgetMillis", "<init>", "(JJ)V", "getPollIntervalMillis", "()J", "getTotalBudgetMillis", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ADOLAssignmentPollingConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ADOLAssignmentPollingConfiguration DEFAULT = new ADOLAssignmentPollingConfiguration(5000, 30000);
    public static final long DEFAULT_POLL_INTERVAL_MILLIS = 5000;
    public static final long DEFAULT_TOTAL_BUDGET_MILLIS = 30000;
    private final long pollIntervalMillis;
    private final long totalBudgetMillis;

    /* JADX INFO: compiled from: ADOLAssignmentConfirming.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentPollingConfiguration$Companion;", "", "<init>", "()V", TakePhotoTaskHandlerContractKt.DEFAULT, "Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentPollingConfiguration;", "getDEFAULT", "()Lcom/amazon/rabbit/returns/business/revy/adolselection/ADOLAssignmentPollingConfiguration;", "DEFAULT_POLL_INTERVAL_MILLIS", "", "DEFAULT_TOTAL_BUDGET_MILLIS", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ADOLAssignmentPollingConfiguration getDEFAULT() {
            return ADOLAssignmentPollingConfiguration.DEFAULT;
        }
    }

    public ADOLAssignmentPollingConfiguration(long j2, long j3) {
        this.pollIntervalMillis = j2;
        this.totalBudgetMillis = j3;
    }

    public static /* synthetic */ ADOLAssignmentPollingConfiguration copy$default(ADOLAssignmentPollingConfiguration aDOLAssignmentPollingConfiguration, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = aDOLAssignmentPollingConfiguration.pollIntervalMillis;
        }
        if ((i2 & 2) != 0) {
            j3 = aDOLAssignmentPollingConfiguration.totalBudgetMillis;
        }
        return aDOLAssignmentPollingConfiguration.copy(j2, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPollIntervalMillis() {
        return this.pollIntervalMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTotalBudgetMillis() {
        return this.totalBudgetMillis;
    }

    public final ADOLAssignmentPollingConfiguration copy(long pollIntervalMillis, long totalBudgetMillis) {
        return new ADOLAssignmentPollingConfiguration(pollIntervalMillis, totalBudgetMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ADOLAssignmentPollingConfiguration)) {
            return false;
        }
        ADOLAssignmentPollingConfiguration aDOLAssignmentPollingConfiguration = (ADOLAssignmentPollingConfiguration) other;
        return this.pollIntervalMillis == aDOLAssignmentPollingConfiguration.pollIntervalMillis && this.totalBudgetMillis == aDOLAssignmentPollingConfiguration.totalBudgetMillis;
    }

    public final long getPollIntervalMillis() {
        return this.pollIntervalMillis;
    }

    public final long getTotalBudgetMillis() {
        return this.totalBudgetMillis;
    }

    public int hashCode() {
        return Long.hashCode(this.totalBudgetMillis) + (Long.hashCode(this.pollIntervalMillis) * 31);
    }

    public String toString() {
        return PendingValue$$ExternalSyntheticOutline0.m(this.totalBudgetMillis, CrashDetailKeys.CLOSED_PARENTHESIS, CCMParameters$$ExternalSyntheticOutline0.m(this.pollIntervalMillis, "ADOLAssignmentPollingConfiguration(pollIntervalMillis=", ", totalBudgetMillis="));
    }
}
