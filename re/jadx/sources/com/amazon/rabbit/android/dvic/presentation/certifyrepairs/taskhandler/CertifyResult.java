package com.amazon.rabbit.android.dvic.presentation.certifyrepairs.taskhandler;

import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.dvic.presentation.certifyrepairs.model.IssueItem;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CertifyRepairsTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003J\u001d\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jo\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R%\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/taskhandler/CertifyResult;", "", "taskStatus", "", "noCertifiableIssues", "", "repairCertificationReport", "Ljava/util/ArrayList;", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/taskhandler/ReportItem;", "Lkotlin/collections/ArrayList;", "reusableIssueList", "Lcom/amazon/rabbit/android/dvic/presentation/certifyrepairs/model/IssueItem;", "error", "certificationTimestamp", "<init>", "(Ljava/lang/String;ZLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "getTaskStatus", "()Ljava/lang/String;", "getNoCertifiableIssues", "()Z", "getRepairCertificationReport", "()Ljava/util/ArrayList;", "getReusableIssueList", "getError", "getCertificationTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CertifyResult {
    public static final int $stable = 8;
    private final String certificationTimestamp;
    private final String error;
    private final boolean noCertifiableIssues;
    private final ArrayList<ReportItem> repairCertificationReport;
    private final ArrayList<IssueItem> reusableIssueList;
    private final String taskStatus;

    public CertifyResult(String taskStatus, boolean z2, ArrayList<ReportItem> arrayList, ArrayList<IssueItem> arrayList2, String error, String str) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        Intrinsics.checkNotNullParameter(error, "error");
        this.taskStatus = taskStatus;
        this.noCertifiableIssues = z2;
        this.repairCertificationReport = arrayList;
        this.reusableIssueList = arrayList2;
        this.error = error;
        this.certificationTimestamp = str;
    }

    public /* synthetic */ CertifyResult(String str, boolean z2, ArrayList arrayList, ArrayList arrayList2, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? null : arrayList, (i2 & 8) != 0 ? null : arrayList2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CertifyResult copy$default(CertifyResult certifyResult, String str, boolean z2, ArrayList arrayList, ArrayList arrayList2, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = certifyResult.taskStatus;
        }
        if ((i2 & 2) != 0) {
            z2 = certifyResult.noCertifiableIssues;
        }
        if ((i2 & 4) != 0) {
            arrayList = certifyResult.repairCertificationReport;
        }
        if ((i2 & 8) != 0) {
            arrayList2 = certifyResult.reusableIssueList;
        }
        if ((i2 & 16) != 0) {
            str2 = certifyResult.error;
        }
        if ((i2 & 32) != 0) {
            str3 = certifyResult.certificationTimestamp;
        }
        String str4 = str2;
        String str5 = str3;
        return certifyResult.copy(str, z2, arrayList, arrayList2, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskStatus() {
        return this.taskStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNoCertifiableIssues() {
        return this.noCertifiableIssues;
    }

    public final ArrayList<ReportItem> component3() {
        return this.repairCertificationReport;
    }

    public final ArrayList<IssueItem> component4() {
        return this.reusableIssueList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCertificationTimestamp() {
        return this.certificationTimestamp;
    }

    public final CertifyResult copy(String taskStatus, boolean noCertifiableIssues, ArrayList<ReportItem> repairCertificationReport, ArrayList<IssueItem> reusableIssueList, String error, String certificationTimestamp) {
        Intrinsics.checkNotNullParameter(taskStatus, "taskStatus");
        Intrinsics.checkNotNullParameter(error, "error");
        return new CertifyResult(taskStatus, noCertifiableIssues, repairCertificationReport, reusableIssueList, error, certificationTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertifyResult)) {
            return false;
        }
        CertifyResult certifyResult = (CertifyResult) other;
        return Intrinsics.areEqual(this.taskStatus, certifyResult.taskStatus) && this.noCertifiableIssues == certifyResult.noCertifiableIssues && Intrinsics.areEqual(this.repairCertificationReport, certifyResult.repairCertificationReport) && Intrinsics.areEqual(this.reusableIssueList, certifyResult.reusableIssueList) && Intrinsics.areEqual(this.error, certifyResult.error) && Intrinsics.areEqual(this.certificationTimestamp, certifyResult.certificationTimestamp);
    }

    public final String getCertificationTimestamp() {
        return this.certificationTimestamp;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getNoCertifiableIssues() {
        return this.noCertifiableIssues;
    }

    public final ArrayList<ReportItem> getRepairCertificationReport() {
        return this.repairCertificationReport;
    }

    public final ArrayList<IssueItem> getReusableIssueList() {
        return this.reusableIssueList;
    }

    public final String getTaskStatus() {
        return this.taskStatus;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(this.taskStatus.hashCode() * 31, 31, this.noCertifiableIssues);
        ArrayList<ReportItem> arrayList = this.repairCertificationReport;
        int iHashCode = (iM + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<IssueItem> arrayList2 = this.reusableIssueList;
        int iM2 = c$$ExternalSyntheticOutline0.m((iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31, 31, this.error);
        String str = this.certificationTimestamp;
        return iM2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.taskStatus;
        boolean z2 = this.noCertifiableIssues;
        ArrayList<ReportItem> arrayList = this.repairCertificationReport;
        ArrayList<IssueItem> arrayList2 = this.reusableIssueList;
        String str2 = this.error;
        String str3 = this.certificationTimestamp;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("CertifyResult(taskStatus=", str, ", noCertifiableIssues=", ", repairCertificationReport=", z2);
        sbM.append(arrayList);
        sbM.append(", reusableIssueList=");
        sbM.append(arrayList2);
        sbM.append(", error=");
        return C0742g$$ExternalSyntheticOutline0.m(sbM, str2, ", certificationTimestamp=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
