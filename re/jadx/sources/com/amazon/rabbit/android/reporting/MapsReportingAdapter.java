package com.amazon.rabbit.android.reporting;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.error.reporting.api.ReportingService;
import com.amazon.majixplatform.external.MapsErrorReportingDelegate;
import com.amazon.rabbit.android.log.RLog;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsReportingAdapter.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/reporting/MapsReportingAdapter;", "Lcom/amazon/majixplatform/external/MapsErrorReportingDelegate;", "reportingService", "Lcom/amazon/lastmile/error/reporting/api/ReportingService;", "<init>", "(Lcom/amazon/lastmile/error/reporting/api/ReportingService;)V", "reportCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "onSymbolError", "", "message", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MapsReportingAdapter implements MapsErrorReportingDelegate {
    private static final int MAX_REPORTS_PER_PROCESS = 10;
    private static final String TAG = "MapsReportingAdapter";
    private final AtomicInteger reportCount;
    private final ReportingService reportingService;
    public static final int $stable = 8;

    @Inject
    public MapsReportingAdapter(ReportingService reportingService) {
        Intrinsics.checkNotNullParameter(reportingService, "reportingService");
        this.reportingService = reportingService;
        this.reportCount = new AtomicInteger(0);
    }

    @Override // com.amazon.majixplatform.external.MapsErrorReportingDelegate
    public void onSymbolError(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.reportCount.incrementAndGet() > 10) {
            return;
        }
        try {
            this.reportingService.report(new MapLibreSymbolError(message));
        } catch (Throwable th) {
            RLog.w(TAG, "failed to report symbol error", th);
        }
    }
}
