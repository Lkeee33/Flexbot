package com.amazon.rabbit.android.performance;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceMetrics.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/performance/PerformanceMetrics;", "", "<init>", "()V", "PERFORMANCE_TRANSPORTER_SESSION", "", "PERFORMANCE_100_YARDS", "PERFORMANCE_NAVIGATION", "PERFORMANCE_SECURE_DELIVERY", "PERFORMANCE_SECURE_DELIVERY_FULFILLMENT", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PerformanceMetrics {
    public static final int $stable = 0;
    public static final PerformanceMetrics INSTANCE = new PerformanceMetrics();
    public static final String PERFORMANCE_100_YARDS = "Driver100Yards";
    public static final String PERFORMANCE_NAVIGATION = "DriverNavigation";
    public static final String PERFORMANCE_SECURE_DELIVERY = "DriverSecureDelivery";
    public static final String PERFORMANCE_SECURE_DELIVERY_FULFILLMENT = "SecureDeliveryFulfillment";
    public static final String PERFORMANCE_TRANSPORTER_SESSION = "DriverGoingOnDuty";

    private PerformanceMetrics() {
    }
}
