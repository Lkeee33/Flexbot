package com.withpersona.sdk2.inquiry.tracking;

import com.withpersona.sdk2.inquiry.tracking.model.CameraInfoEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.GovernmentIdStateEventData;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryConfigData;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryEndReason;
import com.withpersona.sdk2.inquiry.tracking.model.IntegrationEventData;
import com.withpersona.sdk2.inquiry.tracking.model.NfcErrorEventData;
import com.withpersona.sdk2.inquiry.tracking.model.NfcScanEventData;
import com.withpersona.sdk2.inquiry.tracking.model.PermissionTrackingEventData;
import com.withpersona.sdk2.inquiry.tracking.model.PhishingSignalEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureButtonEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfieCaptureStateEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseDetectEventData;
import com.withpersona.sdk2.inquiry.tracking.model.SelfiePoseEventData;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonType;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
public interface TrackingEventsLogger {
    static /* synthetic */ void logBackgroundEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logBackgroundEvent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logBackgroundEvent(str, str2, z2);
    }

    static /* synthetic */ void logCameraInfoEvent$default(TrackingEventsLogger trackingEventsLogger, CameraInfoEventData cameraInfoEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logCameraInfoEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logCameraInfoEvent(cameraInfoEventData, z2);
    }

    static /* synthetic */ void logDebugLogEvent$default(TrackingEventsLogger trackingEventsLogger, String str, Function0 function0, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDebugLogEvent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logDebugLogEvent(str, z2, function0);
    }

    static /* synthetic */ void logForegroundEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logForegroundEvent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logForegroundEvent(str, str2, z2);
    }

    static /* synthetic */ void logGovernmentIdButtonClickEvent$default(TrackingEventsLogger trackingEventsLogger, GovernmentIdButtonEventData governmentIdButtonEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logGovernmentIdButtonClickEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logGovernmentIdButtonClickEvent(governmentIdButtonEventData, z2);
    }

    static /* synthetic */ void logGovernmentIdStateEvent$default(TrackingEventsLogger trackingEventsLogger, GovernmentIdStateEventData governmentIdStateEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logGovernmentIdStateEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logGovernmentIdStateEvent(governmentIdStateEventData, z2);
    }

    static /* synthetic */ void logInquiryEndEvent$default(TrackingEventsLogger trackingEventsLogger, InquiryEndReason inquiryEndReason, long j2, String str, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logInquiryEndEvent");
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        trackingEventsLogger.logInquiryEndEvent(inquiryEndReason, j2, str);
    }

    static /* synthetic */ void logInquiryPageViewEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logInquiryPageViewEvent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logInquiryPageViewEvent(str, str2, z2);
    }

    static /* synthetic */ void logInquiryStartEvent$default(TrackingEventsLogger trackingEventsLogger, InquiryConfigData inquiryConfigData, Long l2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logInquiryStartEvent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logInquiryStartEvent(inquiryConfigData, l2, z2);
    }

    static /* synthetic */ void logIntegrationEvent$default(TrackingEventsLogger trackingEventsLogger, IntegrationEventData integrationEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logIntegrationEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logIntegrationEvent(integrationEventData, z2);
    }

    static /* synthetic */ void logNetworkRequestEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, String str3, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logNetworkRequestEvent");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logNetworkRequestEvent(str, str2, str3, z2);
    }

    static /* synthetic */ void logNetworkResponseEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, Integer num, Long l2, String str3, String str4, String str5, String str6, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logNetworkResponseEvent");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            l2 = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            str4 = null;
        }
        if ((i2 & 64) != 0) {
            str5 = null;
        }
        if ((i2 & 128) != 0) {
            str6 = null;
        }
        if ((i2 & 256) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logNetworkResponseEvent(str, str2, num, l2, str3, str4, str5, str6, z2);
    }

    static /* synthetic */ void logNfcErrorEvent$default(TrackingEventsLogger trackingEventsLogger, NfcErrorEventData nfcErrorEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logNfcErrorEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logNfcErrorEvent(nfcErrorEventData, z2);
    }

    static /* synthetic */ void logNfcScanEvent$default(TrackingEventsLogger trackingEventsLogger, NfcScanEventData nfcScanEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logNfcScanEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logNfcScanEvent(nfcScanEventData, z2);
    }

    static /* synthetic */ void logPermissionEvent$default(TrackingEventsLogger trackingEventsLogger, PermissionTrackingEventData permissionTrackingEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPermissionEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logPermissionEvent(permissionTrackingEventData, z2);
    }

    static /* synthetic */ void logPhishingSignalEvent$default(TrackingEventsLogger trackingEventsLogger, PhishingSignalEventData phishingSignalEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logPhishingSignalEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logPhishingSignalEvent(phishingSignalEventData, z2);
    }

    static /* synthetic */ void logSelfieCaptureButtonClickedEvent$default(TrackingEventsLogger trackingEventsLogger, SelfieCaptureButtonEventData selfieCaptureButtonEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSelfieCaptureButtonClickedEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logSelfieCaptureButtonClickedEvent(selfieCaptureButtonEventData, z2);
    }

    static /* synthetic */ void logSelfieCaptureStateEvent$default(TrackingEventsLogger trackingEventsLogger, SelfieCaptureStateEventData selfieCaptureStateEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSelfieCaptureStateEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logSelfieCaptureStateEvent(selfieCaptureStateEventData, z2);
    }

    static /* synthetic */ void logSelfiePoseCaptureEvent$default(TrackingEventsLogger trackingEventsLogger, SelfiePoseEventData selfiePoseEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSelfiePoseCaptureEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logSelfiePoseCaptureEvent(selfiePoseEventData, z2);
    }

    static /* synthetic */ void logSelfiePoseDetect$default(TrackingEventsLogger trackingEventsLogger, SelfiePoseDetectEventData selfiePoseDetectEventData, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSelfiePoseDetect");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logSelfiePoseDetect(selfiePoseDetectEventData, z2);
    }

    static /* synthetic */ void logUiStepButtonEvent$default(TrackingEventsLogger trackingEventsLogger, UiStepButtonType uiStepButtonType, String str, String str2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logUiStepButtonEvent");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logUiStepButtonEvent(uiStepButtonType, str, str2, z2);
    }

    static /* synthetic */ void logVideoErrorEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, String str3, String str4, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logVideoErrorEvent");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            str4 = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logVideoErrorEvent(str, str2, str3, str4, z2);
    }

    static /* synthetic */ void logVideoStartEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, Integer num, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logVideoStartEvent");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logVideoStartEvent(str, z2, num, str2);
    }

    static /* synthetic */ void logVideoStopEvent$default(TrackingEventsLogger trackingEventsLogger, String str, String str2, String str3, Integer num, Integer num2, Double d2, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logVideoStopEvent");
        }
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            num2 = null;
        }
        if ((i2 & 32) != 0) {
            d2 = null;
        }
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logVideoStopEvent(str, str2, str3, num, num2, d2, z2);
    }

    static /* synthetic */ void logVideoStopRequestEvent$default(TrackingEventsLogger trackingEventsLogger, String str, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logVideoStopRequestEvent");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logVideoStopRequestEvent(str, z2);
    }

    static /* synthetic */ void logWebRtcIceCompleteEvent$default(TrackingEventsLogger trackingEventsLogger, String str, Integer num, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logWebRtcIceCompleteEvent");
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        trackingEventsLogger.logWebRtcIceCompleteEvent(str, num, z2);
    }

    void logBackgroundEvent(String str, String str2, boolean z2);

    void logCameraInfoEvent(CameraInfoEventData cameraInfoEventData, boolean z2);

    void logDebugLogEvent(String str, boolean z2, Function0 function0);

    void logForegroundEvent(String str, String str2, boolean z2);

    void logGovernmentIdButtonClickEvent(GovernmentIdButtonEventData governmentIdButtonEventData, boolean z2);

    void logGovernmentIdStateEvent(GovernmentIdStateEventData governmentIdStateEventData, boolean z2);

    void logInquiryEndEvent(InquiryEndReason inquiryEndReason, long j2, String str);

    void logInquiryPageViewEvent(String str, String str2, boolean z2);

    void logInquiryStartEvent(InquiryConfigData inquiryConfigData, Long l2, boolean z2);

    void logIntegrationEvent(IntegrationEventData integrationEventData, boolean z2);

    void logNetworkRequestEvent(String str, String str2, String str3, boolean z2);

    void logNetworkResponseEvent(String str, String str2, Integer num, Long l2, String str3, String str4, String str5, String str6, boolean z2);

    void logNfcErrorEvent(NfcErrorEventData nfcErrorEventData, boolean z2);

    void logNfcScanEvent(NfcScanEventData nfcScanEventData, boolean z2);

    void logPermissionEvent(PermissionTrackingEventData permissionTrackingEventData, boolean z2);

    void logPhishingSignalEvent(PhishingSignalEventData phishingSignalEventData, boolean z2);

    void logSelfieCaptureButtonClickedEvent(SelfieCaptureButtonEventData selfieCaptureButtonEventData, boolean z2);

    void logSelfieCaptureStateEvent(SelfieCaptureStateEventData selfieCaptureStateEventData, boolean z2);

    @Deprecated
    void logSelfiePoseCaptureEvent(SelfiePoseEventData selfiePoseEventData, boolean z2);

    void logSelfiePoseDetect(SelfiePoseDetectEventData selfiePoseDetectEventData, boolean z2);

    void logUiStepButtonEvent(UiStepButtonType uiStepButtonType, String str, String str2, boolean z2);

    void logVideoErrorEvent(String str, String str2, String str3, String str4, boolean z2);

    void logVideoStartEvent(String str, boolean z2, Integer num, String str2);

    void logVideoStopEvent(String str, String str2, String str3, Integer num, Integer num2, Double d2, boolean z2);

    void logVideoStopRequestEvent(String str, boolean z2);

    void logWebRtcIceCompleteEvent(String str, Integer num, boolean z2);

    void setIsEnabled(boolean z2);

    void setSessionToken(String str);

    void setTrackingEventsUrl(String str);
}
