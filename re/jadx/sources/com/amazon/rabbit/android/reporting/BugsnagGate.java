package com.amazon.rabbit.android.reporting;

import com.amazon.lastmile.error.reporting.api.ErrorType;
import com.amazon.lastmile.error.reporting.api.PerformanceData;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: BugsnagGate.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH&J\b\u0010\u000e\u001a\u00020\u0003H&J\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/reporting/BugsnagGate;", "", "isBugsnagEnabled", "", "isBugsnagPerformanceEnabled", "isNetworkMetricsEnabled", "performanceData", "Lcom/amazon/lastmile/error/reporting/api/PerformanceData;", "errorGrouping", "Lcom/amazon/lastmile/error/reporting/api/ErrorType;", "isBackgroundInitializationDisabled", "getWeblabFeatureFlags", "", "", "isWeblabFeatureFlagsEnabled", "appHangThresholdMillis", "", "()Ljava/lang/Long;", "isThermalStatusEnabled", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BugsnagGate {
    Long appHangThresholdMillis();

    ErrorType errorGrouping();

    Map<String, String> getWeblabFeatureFlags();

    boolean isBackgroundInitializationDisabled();

    boolean isBugsnagEnabled();

    boolean isBugsnagPerformanceEnabled();

    boolean isNetworkMetricsEnabled();

    boolean isThermalStatusEnabled();

    boolean isWeblabFeatureFlagsEnabled();

    PerformanceData performanceData();
}
