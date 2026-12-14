package com.amazon.rabbit.android.presentation.stops.lockers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: LockersWorkflowTelemetryConstants.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/lockers/LockersWorkflowTelemetryConstants;", "", "<init>", "()V", "TAP_IAM_AT_LOCKER_TO_LOCKERS_VIDEO_TELEMETRY_SPAN", "", "GET_LOCKER_CHECKIN_CODE_TO_QR_SCAN_SCREEN_SPAN", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LockersWorkflowTelemetryConstants {
    public static final int $stable = 0;
    public static final String GET_LOCKER_CHECKIN_CODE_TO_QR_SCAN_SCREEN_SPAN = "locker_checkin_to_qr_screen";
    public static final LockersWorkflowTelemetryConstants INSTANCE = new LockersWorkflowTelemetryConstants();
    public static final String TAP_IAM_AT_LOCKER_TO_LOCKERS_VIDEO_TELEMETRY_SPAN = "swipe_to_finish_skip_scan_button";

    private LockersWorkflowTelemetryConstants() {
    }
}
