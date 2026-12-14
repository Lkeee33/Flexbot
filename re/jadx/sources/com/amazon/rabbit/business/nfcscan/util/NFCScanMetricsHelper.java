package com.amazon.rabbit.business.nfcscan.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: NFCScanMetricsHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&J\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/business/nfcscan/util/NFCScanMetricsHelper;", "", "recordUserStartedWorkflowEvent", "", "recordPageFinishedEvent", "success", "", "recordTappedUIEvent", "uiName", "", "recordUserPassedCheckInValidation", "nfcURL", "retryCount", "", "recordAPIError", "error", "recordPoorConnectionError", "recordNFCDeviceNotSupportedError", "recordNFCScanPageLoaded", "recordNFDisabledPageLoaded", "recordNFCLateCheckinPageLoaded", "RabbitPickupPrerequisites-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NFCScanMetricsHelper {
    void recordAPIError(String error, String nfcURL, int retryCount);

    void recordNFCDeviceNotSupportedError();

    void recordNFCLateCheckinPageLoaded();

    void recordNFCScanPageLoaded();

    void recordNFDisabledPageLoaded();

    void recordPageFinishedEvent(boolean success);

    void recordPoorConnectionError();

    void recordTappedUIEvent(String uiName);

    void recordUserPassedCheckInValidation(String nfcURL, int retryCount);

    void recordUserStartedWorkflowEvent();
}
