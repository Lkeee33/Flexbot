package com.amazon.flex.scheduling.dashboard;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.scheduling.deeplink.SchedulingHandlerRegistrar;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TodayDashboardSnapshot.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardUpNext;", "", SchedulingHandlerRegistrar.ASSIGNMENT_ID_KEY, "", "startTimeMillis", "", "startTimeLabel", "paymentLabel", "durationLabel", "serviceAreaName", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssignmentId", "()Ljava/lang/String;", "getStartTimeMillis", "()J", "getStartTimeLabel", "getPaymentLabel", "getDurationLabel", "getServiceAreaName", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TodayDashboardUpNext {
    public static final int $stable = 0;
    private final String assignmentId;
    private final String durationLabel;
    private final String paymentLabel;
    private final String serviceAreaName;
    private final String startTimeLabel;
    private final long startTimeMillis;

    public TodayDashboardUpNext(String assignmentId, long j2, String startTimeLabel, String str, String durationLabel, String serviceAreaName) {
        Intrinsics.checkNotNullParameter(assignmentId, "assignmentId");
        Intrinsics.checkNotNullParameter(startTimeLabel, "startTimeLabel");
        Intrinsics.checkNotNullParameter(durationLabel, "durationLabel");
        Intrinsics.checkNotNullParameter(serviceAreaName, "serviceAreaName");
        this.assignmentId = assignmentId;
        this.startTimeMillis = j2;
        this.startTimeLabel = startTimeLabel;
        this.paymentLabel = str;
        this.durationLabel = durationLabel;
        this.serviceAreaName = serviceAreaName;
    }

    public static /* synthetic */ TodayDashboardUpNext copy$default(TodayDashboardUpNext todayDashboardUpNext, String str, long j2, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = todayDashboardUpNext.assignmentId;
        }
        if ((i2 & 2) != 0) {
            j2 = todayDashboardUpNext.startTimeMillis;
        }
        if ((i2 & 4) != 0) {
            str2 = todayDashboardUpNext.startTimeLabel;
        }
        if ((i2 & 8) != 0) {
            str3 = todayDashboardUpNext.paymentLabel;
        }
        if ((i2 & 16) != 0) {
            str4 = todayDashboardUpNext.durationLabel;
        }
        if ((i2 & 32) != 0) {
            str5 = todayDashboardUpNext.serviceAreaName;
        }
        return todayDashboardUpNext.copy(str, j2, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssignmentId() {
        return this.assignmentId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartTimeLabel() {
        return this.startTimeLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentLabel() {
        return this.paymentLabel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDurationLabel() {
        return this.durationLabel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServiceAreaName() {
        return this.serviceAreaName;
    }

    public final TodayDashboardUpNext copy(String assignmentId, long startTimeMillis, String startTimeLabel, String paymentLabel, String durationLabel, String serviceAreaName) {
        Intrinsics.checkNotNullParameter(assignmentId, "assignmentId");
        Intrinsics.checkNotNullParameter(startTimeLabel, "startTimeLabel");
        Intrinsics.checkNotNullParameter(durationLabel, "durationLabel");
        Intrinsics.checkNotNullParameter(serviceAreaName, "serviceAreaName");
        return new TodayDashboardUpNext(assignmentId, startTimeMillis, startTimeLabel, paymentLabel, durationLabel, serviceAreaName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodayDashboardUpNext)) {
            return false;
        }
        TodayDashboardUpNext todayDashboardUpNext = (TodayDashboardUpNext) other;
        return Intrinsics.areEqual(this.assignmentId, todayDashboardUpNext.assignmentId) && this.startTimeMillis == todayDashboardUpNext.startTimeMillis && Intrinsics.areEqual(this.startTimeLabel, todayDashboardUpNext.startTimeLabel) && Intrinsics.areEqual(this.paymentLabel, todayDashboardUpNext.paymentLabel) && Intrinsics.areEqual(this.durationLabel, todayDashboardUpNext.durationLabel) && Intrinsics.areEqual(this.serviceAreaName, todayDashboardUpNext.serviceAreaName);
    }

    public final String getAssignmentId() {
        return this.assignmentId;
    }

    public final String getDurationLabel() {
        return this.durationLabel;
    }

    public final String getPaymentLabel() {
        return this.paymentLabel;
    }

    public final String getServiceAreaName() {
        return this.serviceAreaName;
    }

    public final String getStartTimeLabel() {
        return this.startTimeLabel;
    }

    public final long getStartTimeMillis() {
        return this.startTimeMillis;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline1.m(this.assignmentId.hashCode() * 31, 31, this.startTimeMillis), 31, this.startTimeLabel);
        String str = this.paymentLabel;
        return this.serviceAreaName.hashCode() + c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.durationLabel);
    }

    public String toString() {
        String str = this.assignmentId;
        long j2 = this.startTimeMillis;
        String str2 = this.startTimeLabel;
        String str3 = this.paymentLabel;
        String str4 = this.durationLabel;
        String str5 = this.serviceAreaName;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "TodayDashboardUpNext(assignmentId=", str, ", startTimeMillis=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", startTimeLabel=", str2, ", paymentLabel=", str3);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, ", durationLabel=", str4, ", serviceAreaName=", str5);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
