package com.amazon.rabbit.dvic.kmp.impl.certifyrepairs.manual;

import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.dvic.kmp.contract.CertifyRepairsInput;
import com.amazon.rabbit.dvic.kmp.contract.RecertifyError;
import com.amazon.rabbit.dvic.kmp.contract.ReportItem;
import defpackage.GalleryPresenter$Model$Show$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import software.amazon.app.platform.presenter.BaseModel;
import software.amazon.app.platform.presenter.molecule.MoleculePresenter;

/* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter;", "Lsoftware/amazon/app/platform/presenter/molecule/MoleculePresenter;", "Lcom/amazon/rabbit/dvic/kmp/contract/CertifyRepairsInput;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model;", ExifInterface.TAG_MODEL, "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ManualCertifyRepairsPresenter extends MoleculePresenter<CertifyRepairsInput, Model> {

    /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0002\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model;", "Lsoftware/amazon/app/platform/presenter/BaseModel;", "Show", "Complete", "IssueViewState", "CertificationStatus", "Event", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Complete;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Show;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Model extends BaseModel {

        /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "RepairsMade", "RepairsNotMade", "NotCertified", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public enum CertificationStatus {
            RepairsMade,
            RepairsNotMade,
            NotCertified;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<CertificationStatus> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Complete;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model;", "report", "", "Lcom/amazon/rabbit/dvic/kmp/contract/ReportItem;", "<init>", "(Ljava/util/List;)V", "getReport", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Complete implements Model {
            public static final int $stable = 8;
            private final List<ReportItem> report;

            public Complete(List<ReportItem> report) {
                Intrinsics.checkNotNullParameter(report, "report");
                this.report = report;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Complete copy$default(Complete complete, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = complete.report;
                }
                return complete.copy(list);
            }

            public final List<ReportItem> component1() {
                return this.report;
            }

            public final Complete copy(List<ReportItem> report) {
                Intrinsics.checkNotNullParameter(report, "report");
                return new Complete(report);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Complete) && Intrinsics.areEqual(this.report, ((Complete) other).report);
            }

            public final List<ReportItem> getReport() {
                return this.report;
            }

            public int hashCode() {
                return this.report.hashCode();
            }

            public String toString() {
                return j$a$$ExternalSyntheticOutline1.m("Complete(report=", CrashDetailKeys.CLOSED_PARENTHESIS, this.report);
            }
        }

        /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "", "SubmitCertifications", "CertifyIssue", "DismissModal", "ConfirmModal", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$CertifyIssue;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$ConfirmModal;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$DismissModal;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$SubmitCertifications;", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public interface Event {

            /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
            @StabilityInferred(parameters = 1)
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$CertifyIssue;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "issueId", "", "status", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;)V", "getIssueId", "()Ljava/lang/String;", "getStatus", "()Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class CertifyIssue implements Event {
                public static final int $stable = 0;
                private final String issueId;
                private final CertificationStatus status;

                public CertifyIssue(String issueId, CertificationStatus status) {
                    Intrinsics.checkNotNullParameter(issueId, "issueId");
                    Intrinsics.checkNotNullParameter(status, "status");
                    this.issueId = issueId;
                    this.status = status;
                }

                public static /* synthetic */ CertifyIssue copy$default(CertifyIssue certifyIssue, String str, CertificationStatus certificationStatus, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = certifyIssue.issueId;
                    }
                    if ((i2 & 2) != 0) {
                        certificationStatus = certifyIssue.status;
                    }
                    return certifyIssue.copy(str, certificationStatus);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getIssueId() {
                    return this.issueId;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final CertificationStatus getStatus() {
                    return this.status;
                }

                public final CertifyIssue copy(String issueId, CertificationStatus status) {
                    Intrinsics.checkNotNullParameter(issueId, "issueId");
                    Intrinsics.checkNotNullParameter(status, "status");
                    return new CertifyIssue(issueId, status);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof CertifyIssue)) {
                        return false;
                    }
                    CertifyIssue certifyIssue = (CertifyIssue) other;
                    return Intrinsics.areEqual(this.issueId, certifyIssue.issueId) && this.status == certifyIssue.status;
                }

                public final String getIssueId() {
                    return this.issueId;
                }

                public final CertificationStatus getStatus() {
                    return this.status;
                }

                public int hashCode() {
                    return this.status.hashCode() + (this.issueId.hashCode() * 31);
                }

                public String toString() {
                    return "CertifyIssue(issueId=" + this.issueId + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
                }
            }

            /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
            @StabilityInferred(parameters = 1)
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$ConfirmModal;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class ConfirmModal implements Event {
                public static final int $stable = 0;
                public static final ConfirmModal INSTANCE = new ConfirmModal();

                private ConfirmModal() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof ConfirmModal);
                }

                public int hashCode() {
                    return -474912661;
                }

                public String toString() {
                    return "ConfirmModal";
                }
            }

            /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
            @StabilityInferred(parameters = 1)
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$DismissModal;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class DismissModal implements Event {
                public static final int $stable = 0;
                public static final DismissModal INSTANCE = new DismissModal();

                private DismissModal() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof DismissModal);
                }

                public int hashCode() {
                    return -2139591967;
                }

                public String toString() {
                    return "DismissModal";
                }
            }

            /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
            @StabilityInferred(parameters = 1)
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event$SubmitCertifications;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
            public static final /* data */ class SubmitCertifications implements Event {
                public static final int $stable = 0;
                public static final SubmitCertifications INSTANCE = new SubmitCertifications();

                private SubmitCertifications() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof SubmitCertifications);
                }

                public int hashCode() {
                    return -25570353;
                }

                public String toString() {
                    return "SubmitCertifications";
                }
            }
        }

        /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
        @Immutable
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$IssueViewState;", "", "issueId", "", "locationTitle", "categoryTitle", "checklistDescription", "status", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;)V", "getIssueId", "()Ljava/lang/String;", "getLocationTitle", "getCategoryTitle", "getChecklistDescription", "getStatus", "()Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$CertificationStatus;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class IssueViewState {
            public static final int $stable = 0;
            private final String categoryTitle;
            private final String checklistDescription;
            private final String issueId;
            private final String locationTitle;
            private final CertificationStatus status;

            public IssueViewState(String issueId, String locationTitle, String categoryTitle, String checklistDescription, CertificationStatus status) {
                Intrinsics.checkNotNullParameter(issueId, "issueId");
                Intrinsics.checkNotNullParameter(locationTitle, "locationTitle");
                Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
                Intrinsics.checkNotNullParameter(checklistDescription, "checklistDescription");
                Intrinsics.checkNotNullParameter(status, "status");
                this.issueId = issueId;
                this.locationTitle = locationTitle;
                this.categoryTitle = categoryTitle;
                this.checklistDescription = checklistDescription;
                this.status = status;
            }

            public static /* synthetic */ IssueViewState copy$default(IssueViewState issueViewState, String str, String str2, String str3, String str4, CertificationStatus certificationStatus, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = issueViewState.issueId;
                }
                if ((i2 & 2) != 0) {
                    str2 = issueViewState.locationTitle;
                }
                if ((i2 & 4) != 0) {
                    str3 = issueViewState.categoryTitle;
                }
                if ((i2 & 8) != 0) {
                    str4 = issueViewState.checklistDescription;
                }
                if ((i2 & 16) != 0) {
                    certificationStatus = issueViewState.status;
                }
                CertificationStatus certificationStatus2 = certificationStatus;
                String str5 = str3;
                return issueViewState.copy(str, str2, str5, str4, certificationStatus2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getIssueId() {
                return this.issueId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getLocationTitle() {
                return this.locationTitle;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCategoryTitle() {
                return this.categoryTitle;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getChecklistDescription() {
                return this.checklistDescription;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final CertificationStatus getStatus() {
                return this.status;
            }

            public final IssueViewState copy(String issueId, String locationTitle, String categoryTitle, String checklistDescription, CertificationStatus status) {
                Intrinsics.checkNotNullParameter(issueId, "issueId");
                Intrinsics.checkNotNullParameter(locationTitle, "locationTitle");
                Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
                Intrinsics.checkNotNullParameter(checklistDescription, "checklistDescription");
                Intrinsics.checkNotNullParameter(status, "status");
                return new IssueViewState(issueId, locationTitle, categoryTitle, checklistDescription, status);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IssueViewState)) {
                    return false;
                }
                IssueViewState issueViewState = (IssueViewState) other;
                return Intrinsics.areEqual(this.issueId, issueViewState.issueId) && Intrinsics.areEqual(this.locationTitle, issueViewState.locationTitle) && Intrinsics.areEqual(this.categoryTitle, issueViewState.categoryTitle) && Intrinsics.areEqual(this.checklistDescription, issueViewState.checklistDescription) && this.status == issueViewState.status;
            }

            public final String getCategoryTitle() {
                return this.categoryTitle;
            }

            public final String getChecklistDescription() {
                return this.checklistDescription;
            }

            public final String getIssueId() {
                return this.issueId;
            }

            public final String getLocationTitle() {
                return this.locationTitle;
            }

            public final CertificationStatus getStatus() {
                return this.status;
            }

            public int hashCode() {
                return this.status.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.issueId.hashCode() * 31, 31, this.locationTitle), 31, this.categoryTitle), 31, this.checklistDescription);
            }

            public String toString() {
                String str = this.issueId;
                String str2 = this.locationTitle;
                String str3 = this.categoryTitle;
                String str4 = this.checklistDescription;
                CertificationStatus certificationStatus = this.status;
                StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("IssueViewState(issueId=", str, ", locationTitle=", str2, ", categoryTitle=");
                MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", checklistDescription=", str4, ", status=");
                sbM.append(certificationStatus);
                sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
                return sbM.toString();
            }
        }

        /* JADX INFO: compiled from: ManualCertifyRepairsPresenter.kt */
        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Show;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model;", "issues", "", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$IssueViewState;", "submitEnabled", "", "error", "Lcom/amazon/rabbit/dvic/kmp/contract/RecertifyError;", "showConfirmModal", "onEvent", "Lkotlin/Function1;", "Lcom/amazon/rabbit/dvic/kmp/impl/certifyrepairs/manual/ManualCertifyRepairsPresenter$Model$Event;", "", "<init>", "(Ljava/util/List;ZLcom/amazon/rabbit/dvic/kmp/contract/RecertifyError;ZLkotlin/jvm/functions/Function1;)V", "getIssues", "()Ljava/util/List;", "getSubmitEnabled", "()Z", "getError", "()Lcom/amazon/rabbit/dvic/kmp/contract/RecertifyError;", "getShowConfirmModal", "getOnEvent", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", "", "dvic-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final /* data */ class Show implements Model {
            public static final int $stable = 8;
            private final RecertifyError error;
            private final List<IssueViewState> issues;
            private final Function1<Event, Unit> onEvent;
            private final boolean showConfirmModal;
            private final boolean submitEnabled;

            /* JADX WARN: Multi-variable type inference failed */
            public Show(List<IssueViewState> issues, boolean z2, RecertifyError recertifyError, boolean z3, Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(issues, "issues");
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                this.issues = issues;
                this.submitEnabled = z2;
                this.error = recertifyError;
                this.showConfirmModal = z3;
                this.onEvent = onEvent;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Show copy$default(Show show, List list, boolean z2, RecertifyError recertifyError, boolean z3, Function1 function1, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    list = show.issues;
                }
                if ((i2 & 2) != 0) {
                    z2 = show.submitEnabled;
                }
                if ((i2 & 4) != 0) {
                    recertifyError = show.error;
                }
                if ((i2 & 8) != 0) {
                    z3 = show.showConfirmModal;
                }
                if ((i2 & 16) != 0) {
                    function1 = show.onEvent;
                }
                Function1 function2 = function1;
                RecertifyError recertifyError2 = recertifyError;
                return show.copy(list, z2, recertifyError2, z3, function2);
            }

            public final List<IssueViewState> component1() {
                return this.issues;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getSubmitEnabled() {
                return this.submitEnabled;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final RecertifyError getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getShowConfirmModal() {
                return this.showConfirmModal;
            }

            public final Function1<Event, Unit> component5() {
                return this.onEvent;
            }

            public final Show copy(List<IssueViewState> issues, boolean submitEnabled, RecertifyError error, boolean showConfirmModal, Function1<? super Event, Unit> onEvent) {
                Intrinsics.checkNotNullParameter(issues, "issues");
                Intrinsics.checkNotNullParameter(onEvent, "onEvent");
                return new Show(issues, submitEnabled, error, showConfirmModal, onEvent);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Show)) {
                    return false;
                }
                Show show = (Show) other;
                return Intrinsics.areEqual(this.issues, show.issues) && this.submitEnabled == show.submitEnabled && this.error == show.error && this.showConfirmModal == show.showConfirmModal && Intrinsics.areEqual(this.onEvent, show.onEvent);
            }

            public final RecertifyError getError() {
                return this.error;
            }

            public final List<IssueViewState> getIssues() {
                return this.issues;
            }

            public final Function1<Event, Unit> getOnEvent() {
                return this.onEvent;
            }

            public final boolean getShowConfirmModal() {
                return this.showConfirmModal;
            }

            public final boolean getSubmitEnabled() {
                return this.submitEnabled;
            }

            public int hashCode() {
                int iM = J$$ExternalSyntheticOutline0.m(this.issues.hashCode() * 31, 31, this.submitEnabled);
                RecertifyError recertifyError = this.error;
                return this.onEvent.hashCode() + J$$ExternalSyntheticOutline0.m((iM + (recertifyError == null ? 0 : recertifyError.hashCode())) * 31, 31, this.showConfirmModal);
            }

            public String toString() {
                List<IssueViewState> list = this.issues;
                boolean z2 = this.submitEnabled;
                RecertifyError recertifyError = this.error;
                boolean z3 = this.showConfirmModal;
                Function1<Event, Unit> function1 = this.onEvent;
                StringBuilder sb = new StringBuilder("Show(issues=");
                sb.append(list);
                sb.append(", submitEnabled=");
                sb.append(z2);
                sb.append(", error=");
                sb.append(recertifyError);
                sb.append(", showConfirmModal=");
                sb.append(z3);
                sb.append(", onEvent=");
                return GalleryPresenter$Model$Show$$ExternalSyntheticOutline0.m(sb, function1, CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }
    }

    @Override // software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    /* synthetic */ BaseModel present(CertifyRepairsInput certifyRepairsInput, Composer composer, int i2);
}
