package com.amazon.lastmile.error.reporting;

import com.amazon.lastmile.error.reporting.api.ReportingGate;
import com.amazon.lastmile.error.reporting.api.ReportingService;
import com.amazon.lastmile.error.reporting.bugsnag.BugsnagReportingService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeReportingService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/lastmile/error/reporting/CompositeReportingService;", "Lcom/amazon/lastmile/error/reporting/api/ReportingService;", "reportingGate", "Lcom/amazon/lastmile/error/reporting/api/ReportingGate;", "bugsnagReportingService", "Lcom/amazon/lastmile/error/reporting/bugsnag/BugsnagReportingService;", "<init>", "(Lcom/amazon/lastmile/error/reporting/api/ReportingGate;Lcom/amazon/lastmile/error/reporting/bugsnag/BugsnagReportingService;)V", "initialize", "", "report", "error", "", "impl_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CompositeReportingService implements ReportingService {
    private final BugsnagReportingService bugsnagReportingService;
    private final ReportingGate reportingGate;

    public CompositeReportingService(ReportingGate reportingGate, BugsnagReportingService bugsnagReportingService) {
        Intrinsics.checkNotNullParameter(reportingGate, "reportingGate");
        Intrinsics.checkNotNullParameter(bugsnagReportingService, "bugsnagReportingService");
        this.reportingGate = reportingGate;
        this.bugsnagReportingService = bugsnagReportingService;
    }

    @Override // com.amazon.lastmile.error.reporting.api.ReportingService
    public void initialize() {
        if (this.reportingGate.isBugsnagEnabled()) {
            this.bugsnagReportingService.initialize();
        }
        this.reportingGate.isCrashManagerEnabled();
    }

    @Override // com.amazon.lastmile.error.reporting.api.ReportingService
    public void report(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.reportingGate.isBugsnagEnabled()) {
            this.bugsnagReportingService.report(error);
        }
        this.reportingGate.isCrashManagerEnabled();
    }
}
