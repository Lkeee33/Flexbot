package com.amazon.rabbit.android.log.metrics.mobileanalytics;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;

/* JADX INFO: compiled from: RemoteLoggingActionType.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RemoteLoggingActionType;", "", "<init>", "()V", "CONFIGURATION_CHANGED", "", "UPLOAD_CHANGED", "SERVICE_STATUS_CHANGED", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RemoteLoggingActionType {
    public static final int $stable = 0;
    public static final String CONFIGURATION_CHANGED = "configuration_changed";
    public static final RemoteLoggingActionType INSTANCE = new RemoteLoggingActionType();
    public static final String SERVICE_STATUS_CHANGED = "service_status_changed";
    public static final String UPLOAD_CHANGED = "upload_changed";

    private RemoteLoggingActionType() {
    }
}
