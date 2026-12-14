package com.amazon.rabbit.android.reporting;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.error.reporting.api.ReportingGate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReportingGateImpl.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/reporting/ReportingGateImpl;", "Lcom/amazon/lastmile/error/reporting/api/ReportingGate;", "bugsnagGate", "Lcom/amazon/rabbit/android/reporting/BugsnagGate;", "<init>", "(Lcom/amazon/rabbit/android/reporting/BugsnagGate;)V", "isBugsnagEnabled", "", "isCrashManagerEnabled", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReportingGateImpl implements ReportingGate {
    public static final int $stable = 8;
    private final BugsnagGate bugsnagGate;

    public ReportingGateImpl(BugsnagGate bugsnagGate) {
        Intrinsics.checkNotNullParameter(bugsnagGate, "bugsnagGate");
        this.bugsnagGate = bugsnagGate;
    }

    @Override // com.amazon.lastmile.error.reporting.api.ReportingGate
    public boolean isBugsnagEnabled() {
        return this.bugsnagGate.isBugsnagEnabled();
    }

    @Override // com.amazon.lastmile.error.reporting.api.ReportingGate
    public boolean isCrashManagerEnabled() {
        return true;
    }
}
