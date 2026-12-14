package com.amazon.rabbitjj.reporting;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'JJ_SESSION_START_FAILED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: JJMetricHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0003\b¥\u0001\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001¨\u0006ª\u0001"}, d2 = {"Lcom/amazon/rabbitjj/reporting/JJMetricEvents;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "publishWhenTrainingGated", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getEventName", "()Ljava/lang/String;", "getPublishWhenTrainingGated", "()Z", "UnsupportedDelivery", "SubstopResponseIgnored", "JJ_TEAR_DOWN", "JJ_BT_CONNECTED", "JJ_SESSION_ACTIVE", "JJ_BT_DISCONNECTED", "COMMS_SERVICE_NOT_AVAILABLE", "JJ_SESSION_START_FAILED", "JJ_BT_PAIR_ATTEMPT", "JJ_BT_PAIR_FAILED", "JJ_BT_PAIR_SUCCESS", "JJ_BT_PAIR_NOT_START", "RABBIT_STOP_START", "JJ_BT_ADAPTER_ON", "JJ_BT_ADAPTER_OFF", "JJ_BROADCASTING_START", "JJ_BT_DISCOVERABLE", "JJ_REMOVE_BOND_SUCCESS", "JJ_REMOVE_BOND_FAILED", "JJ_UI_PAGE_ENTERED", "JJ_UI_STATE_CHANGED", "JJ_TROUBLESHOOT_PANEL_OPENED", "JJ_TROUBLESHOOT_BUTTON_CLICKED", "JJ_DEVICE_ACCESS_NOT_ALLOWED", "JJ_WHATS_NEW_SHOWN", "JJ_WHATS_NEW_PAGE_VIEWED", "JJ_WHATS_NEW_DISMISSED", "JJ_WHATS_NEW_CONFIG_RESOLVED", "JJ_WHATS_NEW_CONFIG_NO_CONTENT", "JJ_WHATS_NEW_CONFIG_FETCH_FAILED", "JJ_WHATS_NEW_PREFETCH_LATENCY", "RABBIT_SUBSTOP_COMPLETE_BY_JJ", "RABBIT_STOP_COMPLETE_BY_JJ", "RABBIT_STOPS_STATUS", "RABBIT_CHANGE_STOP_ABORT_JJ", "RABBIT_UNABLE_TO_DELIVER_ABORT_JJ", "VEHICLE_GNSS_VALID", "VEHICLE_GNSS_INVALID", "VEHICLE_GNSS_ARRIVAL_SUMMARY", "DSN_RECEIVED", "RAUS_POINT_ONE_TOKEN_FETCH_ATTEMPT", "RAUS_POINT_ONE_TOKEN_FETCH_SUCCESS", "RAUS_POINT_ONE_TOKEN_FETCH_FAILED", "POINT_ONE_API_KEY_FETCH_ATTEMPT", "POINT_ONE_API_KEY_FETCH_SUCCESS", "POINT_ONE_API_KEY_FETCH_FAILED", "POLARIS_INIT_AUTH_ATTEMPT", "POLARIS_INIT_AUTH_SUCCESS", "POLARIS_INIT_AUTH_FAILED", "POLARIS_CONNECTION_ATTEMPT", "POLARIS_CONNECTION_SUCCESS", "POLARIS_CONNECTION_FAILED", "POLARIS_CONNECTION_LOST", "POLARIS_WORK_ERROR", "POLARIS_RTCM_BATCH_RECEIVED", "POLARIS_SEND_LOCATION_FAILED", "LOCATION_NOT_AVAILABLE", "POLARIS_WORK_START", "POLARIS_WORK_END", "POLARIS_LOCATION_UPDATE_START", "POLARIS_LOCATION_UPDATE_END", "POLARIS_DISCONNECT", "OTA_APK_DOWNLOAD_FAILED", "OTA_APK_DOWNLOAD_STARTED", "OTA_APK_DOWNLOAD_SUCCESS", "OTA_APK_TRANSFER_COMPLETE_WITH_DURATION", "OTA_APK_TRANSFER_DATA_NULL", "OTA_APK_TRANSFER_FAILED", "OTA_APK_TRANSFER_STARTED", "OTA_APK_TRANSFER_DUPLICATE_FILE_SKIPPED", "OTA_APK_DUPLICATE_TRANSFER_SKIPPED", "OTA_APK_TRANSFER_RESUMED", "OTA_CHUNK_TRANSFER_CANCELLED", "OTA_CHUNK_TRANSFER_COMPLETE_WITH_DURATION", "OTA_CHUNK_TRANSFER_EXCEPTION", "OTA_CHUNK_TRANSFER_FAILED", "OTA_CHUNK_TRANSFER_STARTED", "OTA_CONFIG_FETCH_FAILED", "OTA_CONFIG_FETCH_REQUEST_CONTENT", "OTA_CONFIG_FETCH_REQUEST_RECEIVED_FROM_JJ", "OTA_CONFIG_FETCH_DUPLICATE_REQUEST_RECEIVED_FROM_JJ", "OTA_CONFIG_FETCH_REQUEST_RECEIVED_NULL", "OTA_CONFIG_FETCH_STARTED", "OTA_CONFIG_FETCH_SUCCESS", "OTA_CONFIG_PROCESSING_STARTED", "OTA_CONFIG_READ", "OTA_DIRECTORY_CREATION_FAILED", "OTA_FILE_CLEANUP_FAILED", "OTA_FILE_DELETION_FAILED_AFTER_UPDATE", "OTA_NOT_REQUIRED", "PENDING_QUEUE_NEAR_CAPACITY", "PENDING_QUEUE_OVERFLOW", "PENDING_QUEUE_LOAD_FAILURE", "MapSnapshotCapture", "MapSnapshotCaptureSuccess", "MapSnapshotCaptureFailed", "SNAPSHOT_SEND_SUCCESS", "SNAPSHOT_SEND_FAILED", "NEXT_STOP_SEND_SUCCESS", "NEXT_STOP_SEND_FAILED", "NEXT_STOP_PARSE_FAILED", "IM_ALREADY_HERE_STOP_MISMATCH", "IM_ALREADY_HERE_STOP_NOT_AVAILABLE", "NEXT_STOP_ACTION_UNHANDLED", "SYSTEM_HEALTH", "UNKNOWN_EVENT", "BUNNY_DISCONNECTED", "BUNNY_CONNECTED", "BUNNY_NAVIGATION_STATE", "VEHICLE_INFO_SENT", "JJ_GEOFENCE_NON_CIRCULAR", "JJ_GEOFENCE_UNAVAILABLE", "JJ_GEOFENCE_ENFORCED", "JJ_NAV_HINTS_UNAVAILABLE", "JJ_NAV_HINTS_SENT", "JJ_HWC_LOOKUP_FAILED", "JJ_USER_SELECTED_UNABLE_TO_TAKE_PHOTO", "SD_ELIGIBILITY_COMPUTED", "SD_POD_UPLOAD", "PHONE_CALL_REQUEST_RECEIVED", "PHONE_CALL_INITIATED", "PHONE_CALL_FAILED", "PHONE_CALL_UNSUPPORTED_TYPE", "OUTGOING_MESSAGE_DROPPED", "LOCATION_FUSION_ATTACHED", "LOCATION_FUSION_DETACHED", "LOCATION_FUSION_STOP_SUMMARY", "LOCATION_FUSION_SUBSTOP_SUMMARY", "LOCATION_SOURCE_DROPPED", "JJ_LOCATION_SOURCE_ENABLED", "JJ_LOCATION_SOURCE_DISABLED", "BUNNY_LOCATION_SOURCE_ENABLED", "BUNNY_LOCATION_SOURCE_DISABLED", "REMOTE_CONFIG_FETCH_SUCCESS", "REMOTE_CONFIG_FETCH_FAILED", "REMOTE_CONFIG_DECODE_FAILED", "REMOTE_CONFIG_SYNC_THROTTLED", "DEVICE_ELIGIBILITY_CONFIG_APPLIED", "DEVICE_ELIGIBILITY_CONFIG_FETCH_FAILED", "DEVICE_ELIGIBILITY_FETCH_THREW", "PAQMAN_GET_ALL_USER_QUALIFICATIONS", "PAQMAN_GET_ALL_USER_QUALIFICATIONS_4XX", "PAQMAN_GET_ALL_USER_QUALIFICATIONS_5XX", "TRAINING_QUALIFICATION_FETCH", "TRAINING_QUALIFICATION_CHECK_FAILED", "MAX_SUPPORTED_SUBSTOPS_CONFIG_APPLIED", "MAX_SUPPORTED_SUBSTOPS_CONFIG_FETCH_FAILED", "MAX_SUPPORTED_SUBSTOPS_FETCH_THREW", "UNSUPPORTED_INSTRUCTIONS_CONFIG_APPLIED", "UNSUPPORTED_INSTRUCTIONS_CONFIG_FETCH_FAILED", "UNSUPPORTED_INSTRUCTIONS_FETCH_THREW", "UNSUPPORTED_DELIVERY_SUBSTOP_LIMIT", "SIGNATURE_SUBSTOP_STARTED", "HANDOFF_INTENT_RECEIVED", "SUBSTOP_STATE_PUSHED", "SUBSTOP_STATE_PUSH_SKIPPED", "SUBSTOP_STATE_QUERY_ANSWERED", "SUBSTOP_STATE_QUERY_FAILED", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JJMetricEvents {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JJMetricEvents[] $VALUES;
    public static final JJMetricEvents DSN_RECEIVED;
    public static final JJMetricEvents JJ_BROADCASTING_START;
    public static final JJMetricEvents JJ_DEVICE_ACCESS_NOT_ALLOWED;
    public static final JJMetricEvents JJ_GEOFENCE_UNAVAILABLE;
    public static final JJMetricEvents JJ_SESSION_START_FAILED;
    public static final JJMetricEvents LOCATION_FUSION_SUBSTOP_SUMMARY;
    public static final JJMetricEvents MAX_SUPPORTED_SUBSTOPS_FETCH_THREW;
    public static final JJMetricEvents MapSnapshotCaptureFailed;
    public static final JJMetricEvents NEXT_STOP_ACTION_UNHANDLED;
    public static final JJMetricEvents OTA_APK_DOWNLOAD_STARTED;
    public static final JJMetricEvents OTA_APK_TRANSFER_RESUMED;
    public static final JJMetricEvents OTA_CONFIG_FETCH_REQUEST_RECEIVED_FROM_JJ;
    public static final JJMetricEvents OTA_FILE_CLEANUP_FAILED;
    public static final JJMetricEvents PHONE_CALL_REQUEST_RECEIVED;
    public static final JJMetricEvents POLARIS_INIT_AUTH_SUCCESS;
    public static final JJMetricEvents POLARIS_SEND_LOCATION_FAILED;
    public static final JJMetricEvents RABBIT_SUBSTOP_COMPLETE_BY_JJ;
    public static final JJMetricEvents REMOTE_CONFIG_DECODE_FAILED;
    public static final JJMetricEvents SUBSTOP_STATE_PUSH_SKIPPED;
    private final String eventName;
    private final boolean publishWhenTrainingGated;
    public static final JJMetricEvents UnsupportedDelivery = new JJMetricEvents("UnsupportedDelivery", 0, "UnsupportedDelivery", false, 2, null);
    public static final JJMetricEvents SubstopResponseIgnored = new JJMetricEvents("SubstopResponseIgnored", 1, "SubstopResponseIgnored", false, 2, null);
    public static final JJMetricEvents JJ_TEAR_DOWN = new JJMetricEvents("JJ_TEAR_DOWN", 2, "JJ_TEAR_DOWN", false, 2, null);
    public static final JJMetricEvents JJ_BT_CONNECTED = new JJMetricEvents("JJ_BT_CONNECTED", 3, "JJBTConnected", false, 2, null);
    public static final JJMetricEvents JJ_SESSION_ACTIVE = new JJMetricEvents("JJ_SESSION_ACTIVE", 4, "JJSessionActive", false, 2, null);
    public static final JJMetricEvents JJ_BT_DISCONNECTED = new JJMetricEvents("JJ_BT_DISCONNECTED", 5, "JJBTDisconnected", false, 2, null);
    public static final JJMetricEvents COMMS_SERVICE_NOT_AVAILABLE = new JJMetricEvents("COMMS_SERVICE_NOT_AVAILABLE", 6, "CommsServiceNotAvailable", false, 2, null);
    public static final JJMetricEvents JJ_BT_PAIR_ATTEMPT = new JJMetricEvents("JJ_BT_PAIR_ATTEMPT", 8, "JJBTPairAttempt", false, 2, null);
    public static final JJMetricEvents JJ_BT_PAIR_FAILED = new JJMetricEvents("JJ_BT_PAIR_FAILED", 9, "JJBTPairFail", false, 2, null);
    public static final JJMetricEvents JJ_BT_PAIR_SUCCESS = new JJMetricEvents("JJ_BT_PAIR_SUCCESS", 10, "JJBTPairSuccess", false, 2, null);

    @Deprecated
    public static final JJMetricEvents JJ_BT_PAIR_NOT_START = new JJMetricEvents("JJ_BT_PAIR_NOT_START", 11, "JJBTPairNotStart", false, 2, null);
    public static final JJMetricEvents RABBIT_STOP_START = new JJMetricEvents("RABBIT_STOP_START", 12, "RabbitStopStart", false, 2, null);
    public static final JJMetricEvents JJ_BT_ADAPTER_ON = new JJMetricEvents("JJ_BT_ADAPTER_ON", 13, "JJBTAdapterOn", false, 2, null);
    public static final JJMetricEvents JJ_BT_ADAPTER_OFF = new JJMetricEvents("JJ_BT_ADAPTER_OFF", 14, "JJBTAdapterOff", false, 2, null);
    public static final JJMetricEvents JJ_BT_DISCOVERABLE = new JJMetricEvents("JJ_BT_DISCOVERABLE", 16, "JJBTDiscoverable", false, 2, null);
    public static final JJMetricEvents JJ_REMOVE_BOND_SUCCESS = new JJMetricEvents("JJ_REMOVE_BOND_SUCCESS", 17, "JJRemoveBondSuccess", false, 2, null);
    public static final JJMetricEvents JJ_REMOVE_BOND_FAILED = new JJMetricEvents("JJ_REMOVE_BOND_FAILED", 18, "JJRemoveBondFailed", false, 2, null);
    public static final JJMetricEvents JJ_UI_PAGE_ENTERED = new JJMetricEvents("JJ_UI_PAGE_ENTERED", 19, "JJUIPageEntered", false, 2, null);
    public static final JJMetricEvents JJ_UI_STATE_CHANGED = new JJMetricEvents("JJ_UI_STATE_CHANGED", 20, "JJUIStateChanged", false, 2, null);
    public static final JJMetricEvents JJ_TROUBLESHOOT_PANEL_OPENED = new JJMetricEvents("JJ_TROUBLESHOOT_PANEL_OPENED", 21, "JJTroubleshootPanelOpened", false, 2, null);
    public static final JJMetricEvents JJ_TROUBLESHOOT_BUTTON_CLICKED = new JJMetricEvents("JJ_TROUBLESHOOT_BUTTON_CLICKED", 22, "JJTroubleshootButtonClicked", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_SHOWN = new JJMetricEvents("JJ_WHATS_NEW_SHOWN", 24, "JJWhatsNewShown", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_PAGE_VIEWED = new JJMetricEvents("JJ_WHATS_NEW_PAGE_VIEWED", 25, "JJWhatsNewPageViewed", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_DISMISSED = new JJMetricEvents("JJ_WHATS_NEW_DISMISSED", 26, "JJWhatsNewDismissed", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_CONFIG_RESOLVED = new JJMetricEvents("JJ_WHATS_NEW_CONFIG_RESOLVED", 27, "JJWhatsNewConfigResolved", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_CONFIG_NO_CONTENT = new JJMetricEvents("JJ_WHATS_NEW_CONFIG_NO_CONTENT", 28, "JJWhatsNewConfigNoContent", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_CONFIG_FETCH_FAILED = new JJMetricEvents("JJ_WHATS_NEW_CONFIG_FETCH_FAILED", 29, "JJWhatsNewConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents JJ_WHATS_NEW_PREFETCH_LATENCY = new JJMetricEvents("JJ_WHATS_NEW_PREFETCH_LATENCY", 30, "JJWhatsNewPrefetchLatency", false, 2, null);
    public static final JJMetricEvents RABBIT_STOP_COMPLETE_BY_JJ = new JJMetricEvents("RABBIT_STOP_COMPLETE_BY_JJ", 32, "RabbitStopCompleteByJJ", false, 2, null);
    public static final JJMetricEvents RABBIT_STOPS_STATUS = new JJMetricEvents("RABBIT_STOPS_STATUS", 33, "RabbitStopsStatus", false, 2, null);
    public static final JJMetricEvents RABBIT_CHANGE_STOP_ABORT_JJ = new JJMetricEvents("RABBIT_CHANGE_STOP_ABORT_JJ", 34, "RabbitChangeStopAbortJJ", false, 2, null);
    public static final JJMetricEvents RABBIT_UNABLE_TO_DELIVER_ABORT_JJ = new JJMetricEvents("RABBIT_UNABLE_TO_DELIVER_ABORT_JJ", 35, "RabbitUnableToDeliverAbortJJ", false, 2, null);
    public static final JJMetricEvents VEHICLE_GNSS_VALID = new JJMetricEvents("VEHICLE_GNSS_VALID", 36, "VehicleGnssValid", false, 2, null);
    public static final JJMetricEvents VEHICLE_GNSS_INVALID = new JJMetricEvents("VEHICLE_GNSS_INVALID", 37, "VehicleGnssInvalid", false, 2, null);
    public static final JJMetricEvents VEHICLE_GNSS_ARRIVAL_SUMMARY = new JJMetricEvents("VEHICLE_GNSS_ARRIVAL_SUMMARY", 38, "VehicleGnssArrivalSummary", false, 2, null);
    public static final JJMetricEvents RAUS_POINT_ONE_TOKEN_FETCH_ATTEMPT = new JJMetricEvents("RAUS_POINT_ONE_TOKEN_FETCH_ATTEMPT", 40, "RausPointOneTokenFetchAttempt", false, 2, null);
    public static final JJMetricEvents RAUS_POINT_ONE_TOKEN_FETCH_SUCCESS = new JJMetricEvents("RAUS_POINT_ONE_TOKEN_FETCH_SUCCESS", 41, "RausPointOneTokenFetchSuccess", false, 2, null);
    public static final JJMetricEvents RAUS_POINT_ONE_TOKEN_FETCH_FAILED = new JJMetricEvents("RAUS_POINT_ONE_TOKEN_FETCH_FAILED", 42, "RausPointOneTokenFetchFailed", false, 2, null);
    public static final JJMetricEvents POINT_ONE_API_KEY_FETCH_ATTEMPT = new JJMetricEvents("POINT_ONE_API_KEY_FETCH_ATTEMPT", 43, "PointOneApiKeyFetchAttempt", false, 2, null);
    public static final JJMetricEvents POINT_ONE_API_KEY_FETCH_SUCCESS = new JJMetricEvents("POINT_ONE_API_KEY_FETCH_SUCCESS", 44, "PointOneApiKeyFetchSuccess", false, 2, null);
    public static final JJMetricEvents POINT_ONE_API_KEY_FETCH_FAILED = new JJMetricEvents("POINT_ONE_API_KEY_FETCH_FAILED", 45, "PointOneApiKeyFetchFailed", false, 2, null);
    public static final JJMetricEvents POLARIS_INIT_AUTH_ATTEMPT = new JJMetricEvents("POLARIS_INIT_AUTH_ATTEMPT", 46, "PolarisInitAndAuthAttempt", false, 2, null);
    public static final JJMetricEvents POLARIS_INIT_AUTH_FAILED = new JJMetricEvents("POLARIS_INIT_AUTH_FAILED", 48, "PolarisInitAndAuthFailed", false, 2, null);
    public static final JJMetricEvents POLARIS_CONNECTION_ATTEMPT = new JJMetricEvents("POLARIS_CONNECTION_ATTEMPT", 49, "PolarisConnectionAttempt", false, 2, null);
    public static final JJMetricEvents POLARIS_CONNECTION_SUCCESS = new JJMetricEvents("POLARIS_CONNECTION_SUCCESS", 50, "PolarisConnectionSuccess", false, 2, null);
    public static final JJMetricEvents POLARIS_CONNECTION_FAILED = new JJMetricEvents("POLARIS_CONNECTION_FAILED", 51, "PolarisConnectionFailed", false, 2, null);
    public static final JJMetricEvents POLARIS_CONNECTION_LOST = new JJMetricEvents("POLARIS_CONNECTION_LOST", 52, "PolarisConnectionLost", false, 2, null);
    public static final JJMetricEvents POLARIS_WORK_ERROR = new JJMetricEvents("POLARIS_WORK_ERROR", 53, "PolarisWorkError", false, 2, null);
    public static final JJMetricEvents POLARIS_RTCM_BATCH_RECEIVED = new JJMetricEvents("POLARIS_RTCM_BATCH_RECEIVED", 54, "PolarisRtcmBatchReceived", false, 2, null);
    public static final JJMetricEvents LOCATION_NOT_AVAILABLE = new JJMetricEvents("LOCATION_NOT_AVAILABLE", 56, "LocationNotAvailable", false, 2, null);
    public static final JJMetricEvents POLARIS_WORK_START = new JJMetricEvents("POLARIS_WORK_START", 57, "PolarisWorkStart", false, 2, null);
    public static final JJMetricEvents POLARIS_WORK_END = new JJMetricEvents("POLARIS_WORK_END", 58, "PolarisWorkEnd", false, 2, null);
    public static final JJMetricEvents POLARIS_LOCATION_UPDATE_START = new JJMetricEvents("POLARIS_LOCATION_UPDATE_START", 59, "PolarisLocationUpdateStart", false, 2, null);
    public static final JJMetricEvents POLARIS_LOCATION_UPDATE_END = new JJMetricEvents("POLARIS_LOCATION_UPDATE_END", 60, "PolarisLocationUpdateEnd", false, 2, null);
    public static final JJMetricEvents POLARIS_DISCONNECT = new JJMetricEvents("POLARIS_DISCONNECT", 61, "PolarisDisconnect", false, 2, null);
    public static final JJMetricEvents OTA_APK_DOWNLOAD_FAILED = new JJMetricEvents("OTA_APK_DOWNLOAD_FAILED", 62, "OtaApkDownloadFailed", false, 2, null);
    public static final JJMetricEvents OTA_APK_DOWNLOAD_SUCCESS = new JJMetricEvents("OTA_APK_DOWNLOAD_SUCCESS", 64, "OtaApkDownloadSuccess", false, 2, null);
    public static final JJMetricEvents OTA_APK_TRANSFER_COMPLETE_WITH_DURATION = new JJMetricEvents("OTA_APK_TRANSFER_COMPLETE_WITH_DURATION", 65, "OtaApkTransferCompleteWithDuration", false, 2, null);
    public static final JJMetricEvents OTA_APK_TRANSFER_DATA_NULL = new JJMetricEvents("OTA_APK_TRANSFER_DATA_NULL", 66, "OtaApkTransferDataNull", false, 2, null);
    public static final JJMetricEvents OTA_APK_TRANSFER_FAILED = new JJMetricEvents("OTA_APK_TRANSFER_FAILED", 67, "OtaApkTransferFailed", false, 2, null);
    public static final JJMetricEvents OTA_APK_TRANSFER_STARTED = new JJMetricEvents("OTA_APK_TRANSFER_STARTED", 68, "OtaApkTransferStarted", false, 2, null);
    public static final JJMetricEvents OTA_APK_TRANSFER_DUPLICATE_FILE_SKIPPED = new JJMetricEvents("OTA_APK_TRANSFER_DUPLICATE_FILE_SKIPPED", 69, "OtaApkTransferDuplicateFileSkipped", false, 2, null);
    public static final JJMetricEvents OTA_APK_DUPLICATE_TRANSFER_SKIPPED = new JJMetricEvents("OTA_APK_DUPLICATE_TRANSFER_SKIPPED", 70, "OtaApkDuplicateTransferSkipped", false, 2, null);
    public static final JJMetricEvents OTA_CHUNK_TRANSFER_CANCELLED = new JJMetricEvents("OTA_CHUNK_TRANSFER_CANCELLED", 72, "OtaChunkTransferCancelled", false, 2, null);
    public static final JJMetricEvents OTA_CHUNK_TRANSFER_COMPLETE_WITH_DURATION = new JJMetricEvents("OTA_CHUNK_TRANSFER_COMPLETE_WITH_DURATION", 73, "OtaChunkTransferCompleteWithDuration", false, 2, null);
    public static final JJMetricEvents OTA_CHUNK_TRANSFER_EXCEPTION = new JJMetricEvents("OTA_CHUNK_TRANSFER_EXCEPTION", 74, "OtaChunkTransferException", false, 2, null);
    public static final JJMetricEvents OTA_CHUNK_TRANSFER_FAILED = new JJMetricEvents("OTA_CHUNK_TRANSFER_FAILED", 75, "OtaChunkTransferFailed", false, 2, null);
    public static final JJMetricEvents OTA_CHUNK_TRANSFER_STARTED = new JJMetricEvents("OTA_CHUNK_TRANSFER_STARTED", 76, "OtaChunkTransferStarted", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_FAILED = new JJMetricEvents("OTA_CONFIG_FETCH_FAILED", 77, "OtaConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_REQUEST_CONTENT = new JJMetricEvents("OTA_CONFIG_FETCH_REQUEST_CONTENT", 78, "OtaConfigFetchRequestContent", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_DUPLICATE_REQUEST_RECEIVED_FROM_JJ = new JJMetricEvents("OTA_CONFIG_FETCH_DUPLICATE_REQUEST_RECEIVED_FROM_JJ", 80, "OtaConfigFetchDuplicateRequestReceivedFromJJ", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_REQUEST_RECEIVED_NULL = new JJMetricEvents("OTA_CONFIG_FETCH_REQUEST_RECEIVED_NULL", 81, "OtaConfigFetchRequestReceivedNull", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_STARTED = new JJMetricEvents("OTA_CONFIG_FETCH_STARTED", 82, "OtaConfigFetchStarted", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_FETCH_SUCCESS = new JJMetricEvents("OTA_CONFIG_FETCH_SUCCESS", 83, "OtaConfigFetchSuccess", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_PROCESSING_STARTED = new JJMetricEvents("OTA_CONFIG_PROCESSING_STARTED", 84, "OtaConfigProcessingStarted", false, 2, null);
    public static final JJMetricEvents OTA_CONFIG_READ = new JJMetricEvents("OTA_CONFIG_READ", 85, "OtaConfigRead", false, 2, null);
    public static final JJMetricEvents OTA_DIRECTORY_CREATION_FAILED = new JJMetricEvents("OTA_DIRECTORY_CREATION_FAILED", 86, "OtaDirectoryCreationFailed", false, 2, null);
    public static final JJMetricEvents OTA_FILE_DELETION_FAILED_AFTER_UPDATE = new JJMetricEvents("OTA_FILE_DELETION_FAILED_AFTER_UPDATE", 88, "otaFileDeletionFailedAfterUpdate", false, 2, null);
    public static final JJMetricEvents OTA_NOT_REQUIRED = new JJMetricEvents("OTA_NOT_REQUIRED", 89, "OtaNotRequired", false, 2, null);
    public static final JJMetricEvents PENDING_QUEUE_NEAR_CAPACITY = new JJMetricEvents("PENDING_QUEUE_NEAR_CAPACITY", 90, "PendingQueueNearCapacity", false, 2, null);
    public static final JJMetricEvents PENDING_QUEUE_OVERFLOW = new JJMetricEvents("PENDING_QUEUE_OVERFLOW", 91, "PendingQueueOverflow", false, 2, null);
    public static final JJMetricEvents PENDING_QUEUE_LOAD_FAILURE = new JJMetricEvents("PENDING_QUEUE_LOAD_FAILURE", 92, "PendingQueueLoadFailure", false, 2, null);
    public static final JJMetricEvents MapSnapshotCapture = new JJMetricEvents("MapSnapshotCapture", 93, "MapSnapshotCapture", false, 2, null);
    public static final JJMetricEvents MapSnapshotCaptureSuccess = new JJMetricEvents("MapSnapshotCaptureSuccess", 94, "MapSnapshotCaptureSuccess", false, 2, null);
    public static final JJMetricEvents SNAPSHOT_SEND_SUCCESS = new JJMetricEvents("SNAPSHOT_SEND_SUCCESS", 96, "SnapshotSendSuccess", false, 2, null);
    public static final JJMetricEvents SNAPSHOT_SEND_FAILED = new JJMetricEvents("SNAPSHOT_SEND_FAILED", 97, "SnapshotSendFailed", false, 2, null);
    public static final JJMetricEvents NEXT_STOP_SEND_SUCCESS = new JJMetricEvents("NEXT_STOP_SEND_SUCCESS", 98, "NextStopSendSuccess", false, 2, null);
    public static final JJMetricEvents NEXT_STOP_SEND_FAILED = new JJMetricEvents("NEXT_STOP_SEND_FAILED", 99, "NextStopSendFailed", false, 2, null);
    public static final JJMetricEvents NEXT_STOP_PARSE_FAILED = new JJMetricEvents("NEXT_STOP_PARSE_FAILED", 100, "NextStopParseFailed", false, 2, null);
    public static final JJMetricEvents IM_ALREADY_HERE_STOP_MISMATCH = new JJMetricEvents("IM_ALREADY_HERE_STOP_MISMATCH", 101, "ImAlreadyHereStopMismatch", false, 2, null);
    public static final JJMetricEvents IM_ALREADY_HERE_STOP_NOT_AVAILABLE = new JJMetricEvents("IM_ALREADY_HERE_STOP_NOT_AVAILABLE", 102, "ImAlreadyHereStopNotAvailable", false, 2, null);
    public static final JJMetricEvents SYSTEM_HEALTH = new JJMetricEvents("SYSTEM_HEALTH", 104, "SystemHealth", false, 2, null);
    public static final JJMetricEvents UNKNOWN_EVENT = new JJMetricEvents("UNKNOWN_EVENT", 105, "UnknownEvent", false, 2, null);
    public static final JJMetricEvents BUNNY_DISCONNECTED = new JJMetricEvents("BUNNY_DISCONNECTED", 106, "BunnyDisconnected", false, 2, null);
    public static final JJMetricEvents BUNNY_CONNECTED = new JJMetricEvents("BUNNY_CONNECTED", 107, "BunnyConnected", false, 2, null);
    public static final JJMetricEvents BUNNY_NAVIGATION_STATE = new JJMetricEvents("BUNNY_NAVIGATION_STATE", 108, "BunnyNavigationState", false, 2, null);
    public static final JJMetricEvents VEHICLE_INFO_SENT = new JJMetricEvents("VEHICLE_INFO_SENT", 109, "VehicleInfoSent", false, 2, null);
    public static final JJMetricEvents JJ_GEOFENCE_NON_CIRCULAR = new JJMetricEvents("JJ_GEOFENCE_NON_CIRCULAR", 110, "JJGeofenceNonCircular", false, 2, null);
    public static final JJMetricEvents JJ_GEOFENCE_ENFORCED = new JJMetricEvents("JJ_GEOFENCE_ENFORCED", 112, "JJGeofenceEnforced", false, 2, null);
    public static final JJMetricEvents JJ_NAV_HINTS_UNAVAILABLE = new JJMetricEvents("JJ_NAV_HINTS_UNAVAILABLE", 113, "JJNavHintsUnavailable", false, 2, null);
    public static final JJMetricEvents JJ_NAV_HINTS_SENT = new JJMetricEvents("JJ_NAV_HINTS_SENT", 114, "JJNavHintsSent", false, 2, null);
    public static final JJMetricEvents JJ_HWC_LOOKUP_FAILED = new JJMetricEvents("JJ_HWC_LOOKUP_FAILED", 115, "JJHwcLookupFailed", false, 2, null);
    public static final JJMetricEvents JJ_USER_SELECTED_UNABLE_TO_TAKE_PHOTO = new JJMetricEvents("JJ_USER_SELECTED_UNABLE_TO_TAKE_PHOTO", 116, "JJUserSelectedUnableToTakePhoto", false, 2, null);
    public static final JJMetricEvents SD_ELIGIBILITY_COMPUTED = new JJMetricEvents("SD_ELIGIBILITY_COMPUTED", 117, "SDEligibilityComputed", false, 2, null);
    public static final JJMetricEvents SD_POD_UPLOAD = new JJMetricEvents("SD_POD_UPLOAD", 118, "SDPodUpload", false, 2, null);
    public static final JJMetricEvents PHONE_CALL_INITIATED = new JJMetricEvents("PHONE_CALL_INITIATED", 120, "PhoneCallInitiated", false, 2, null);
    public static final JJMetricEvents PHONE_CALL_FAILED = new JJMetricEvents("PHONE_CALL_FAILED", 121, "PhoneCallFailed", false, 2, null);
    public static final JJMetricEvents PHONE_CALL_UNSUPPORTED_TYPE = new JJMetricEvents("PHONE_CALL_UNSUPPORTED_TYPE", 122, "PhoneCallUnsupportedType", false, 2, null);
    public static final JJMetricEvents OUTGOING_MESSAGE_DROPPED = new JJMetricEvents("OUTGOING_MESSAGE_DROPPED", 123, "OutgoingMessageDropped", false, 2, null);
    public static final JJMetricEvents LOCATION_FUSION_ATTACHED = new JJMetricEvents("LOCATION_FUSION_ATTACHED", 124, "LocationFusionAttached", false, 2, null);
    public static final JJMetricEvents LOCATION_FUSION_DETACHED = new JJMetricEvents("LOCATION_FUSION_DETACHED", 125, "LocationFusionDetached", false, 2, null);
    public static final JJMetricEvents LOCATION_FUSION_STOP_SUMMARY = new JJMetricEvents("LOCATION_FUSION_STOP_SUMMARY", 126, "LocationFusionStopSummary", false, 2, null);
    public static final JJMetricEvents LOCATION_SOURCE_DROPPED = new JJMetricEvents("LOCATION_SOURCE_DROPPED", 128, "LocationSourceDropped", false, 2, null);
    public static final JJMetricEvents JJ_LOCATION_SOURCE_ENABLED = new JJMetricEvents("JJ_LOCATION_SOURCE_ENABLED", 129, "JJLocationSourceEnabled", false, 2, null);
    public static final JJMetricEvents JJ_LOCATION_SOURCE_DISABLED = new JJMetricEvents("JJ_LOCATION_SOURCE_DISABLED", 130, "JJLocationSourceDisabled", false, 2, null);
    public static final JJMetricEvents BUNNY_LOCATION_SOURCE_ENABLED = new JJMetricEvents("BUNNY_LOCATION_SOURCE_ENABLED", 131, "BunnyLocationSourceEnabled", false, 2, null);
    public static final JJMetricEvents BUNNY_LOCATION_SOURCE_DISABLED = new JJMetricEvents("BUNNY_LOCATION_SOURCE_DISABLED", 132, "BunnyLocationSourceDisabled", false, 2, null);
    public static final JJMetricEvents REMOTE_CONFIG_FETCH_SUCCESS = new JJMetricEvents("REMOTE_CONFIG_FETCH_SUCCESS", 133, "RemoteConfigFetchSuccess", false, 2, null);
    public static final JJMetricEvents REMOTE_CONFIG_FETCH_FAILED = new JJMetricEvents("REMOTE_CONFIG_FETCH_FAILED", 134, "RemoteConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents REMOTE_CONFIG_SYNC_THROTTLED = new JJMetricEvents("REMOTE_CONFIG_SYNC_THROTTLED", 136, "RemoteConfigSyncThrottled", false, 2, null);
    public static final JJMetricEvents DEVICE_ELIGIBILITY_CONFIG_APPLIED = new JJMetricEvents("DEVICE_ELIGIBILITY_CONFIG_APPLIED", 137, "DeviceEligibilityConfigApplied", false, 2, null);
    public static final JJMetricEvents DEVICE_ELIGIBILITY_CONFIG_FETCH_FAILED = new JJMetricEvents("DEVICE_ELIGIBILITY_CONFIG_FETCH_FAILED", 138, "DeviceEligibilityConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents DEVICE_ELIGIBILITY_FETCH_THREW = new JJMetricEvents("DEVICE_ELIGIBILITY_FETCH_THREW", 139, "DeviceEligibilityFetchThrew", false, 2, null);
    public static final JJMetricEvents PAQMAN_GET_ALL_USER_QUALIFICATIONS = new JJMetricEvents("PAQMAN_GET_ALL_USER_QUALIFICATIONS", 140, "PaqmanGetAllUserQualifications", true);
    public static final JJMetricEvents PAQMAN_GET_ALL_USER_QUALIFICATIONS_4XX = new JJMetricEvents("PAQMAN_GET_ALL_USER_QUALIFICATIONS_4XX", 141, "PaqmanGetAllUserQualifications4xx", true);
    public static final JJMetricEvents PAQMAN_GET_ALL_USER_QUALIFICATIONS_5XX = new JJMetricEvents("PAQMAN_GET_ALL_USER_QUALIFICATIONS_5XX", 142, "PaqmanGetAllUserQualifications5xx", true);
    public static final JJMetricEvents TRAINING_QUALIFICATION_FETCH = new JJMetricEvents("TRAINING_QUALIFICATION_FETCH", 143, "TrainingQualificationFetch", true);
    public static final JJMetricEvents TRAINING_QUALIFICATION_CHECK_FAILED = new JJMetricEvents("TRAINING_QUALIFICATION_CHECK_FAILED", 144, "TrainingQualificationCheckFailed", true);
    public static final JJMetricEvents MAX_SUPPORTED_SUBSTOPS_CONFIG_APPLIED = new JJMetricEvents("MAX_SUPPORTED_SUBSTOPS_CONFIG_APPLIED", 145, "MaxSupportedSubstopsConfigApplied", false, 2, null);
    public static final JJMetricEvents MAX_SUPPORTED_SUBSTOPS_CONFIG_FETCH_FAILED = new JJMetricEvents("MAX_SUPPORTED_SUBSTOPS_CONFIG_FETCH_FAILED", 146, "MaxSupportedSubstopsConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents UNSUPPORTED_INSTRUCTIONS_CONFIG_APPLIED = new JJMetricEvents("UNSUPPORTED_INSTRUCTIONS_CONFIG_APPLIED", 148, "UnsupportedInstructionsConfigApplied", false, 2, null);
    public static final JJMetricEvents UNSUPPORTED_INSTRUCTIONS_CONFIG_FETCH_FAILED = new JJMetricEvents("UNSUPPORTED_INSTRUCTIONS_CONFIG_FETCH_FAILED", 149, "UnsupportedInstructionsConfigFetchFailed", false, 2, null);
    public static final JJMetricEvents UNSUPPORTED_INSTRUCTIONS_FETCH_THREW = new JJMetricEvents("UNSUPPORTED_INSTRUCTIONS_FETCH_THREW", 150, "UnsupportedInstructionsFetchThrew", false, 2, null);
    public static final JJMetricEvents UNSUPPORTED_DELIVERY_SUBSTOP_LIMIT = new JJMetricEvents("UNSUPPORTED_DELIVERY_SUBSTOP_LIMIT", 151, "UnsupportedDeliverySubstopLimit", false, 2, null);
    public static final JJMetricEvents SIGNATURE_SUBSTOP_STARTED = new JJMetricEvents("SIGNATURE_SUBSTOP_STARTED", 152, "SignatureSubstopStarted", false, 2, null);
    public static final JJMetricEvents HANDOFF_INTENT_RECEIVED = new JJMetricEvents("HANDOFF_INTENT_RECEIVED", 153, "HandoffIntentReceived", false, 2, null);
    public static final JJMetricEvents SUBSTOP_STATE_PUSHED = new JJMetricEvents("SUBSTOP_STATE_PUSHED", 154, "SubstopStatePushed", false, 2, null);
    public static final JJMetricEvents SUBSTOP_STATE_QUERY_ANSWERED = new JJMetricEvents("SUBSTOP_STATE_QUERY_ANSWERED", 156, "SubstopStateQueryAnswered", false, 2, null);
    public static final JJMetricEvents SUBSTOP_STATE_QUERY_FAILED = new JJMetricEvents("SUBSTOP_STATE_QUERY_FAILED", 157, "SubstopStateQueryFailed", false, 2, null);

    private static final /* synthetic */ JJMetricEvents[] $values() {
        return new JJMetricEvents[]{UnsupportedDelivery, SubstopResponseIgnored, JJ_TEAR_DOWN, JJ_BT_CONNECTED, JJ_SESSION_ACTIVE, JJ_BT_DISCONNECTED, COMMS_SERVICE_NOT_AVAILABLE, JJ_SESSION_START_FAILED, JJ_BT_PAIR_ATTEMPT, JJ_BT_PAIR_FAILED, JJ_BT_PAIR_SUCCESS, JJ_BT_PAIR_NOT_START, RABBIT_STOP_START, JJ_BT_ADAPTER_ON, JJ_BT_ADAPTER_OFF, JJ_BROADCASTING_START, JJ_BT_DISCOVERABLE, JJ_REMOVE_BOND_SUCCESS, JJ_REMOVE_BOND_FAILED, JJ_UI_PAGE_ENTERED, JJ_UI_STATE_CHANGED, JJ_TROUBLESHOOT_PANEL_OPENED, JJ_TROUBLESHOOT_BUTTON_CLICKED, JJ_DEVICE_ACCESS_NOT_ALLOWED, JJ_WHATS_NEW_SHOWN, JJ_WHATS_NEW_PAGE_VIEWED, JJ_WHATS_NEW_DISMISSED, JJ_WHATS_NEW_CONFIG_RESOLVED, JJ_WHATS_NEW_CONFIG_NO_CONTENT, JJ_WHATS_NEW_CONFIG_FETCH_FAILED, JJ_WHATS_NEW_PREFETCH_LATENCY, RABBIT_SUBSTOP_COMPLETE_BY_JJ, RABBIT_STOP_COMPLETE_BY_JJ, RABBIT_STOPS_STATUS, RABBIT_CHANGE_STOP_ABORT_JJ, RABBIT_UNABLE_TO_DELIVER_ABORT_JJ, VEHICLE_GNSS_VALID, VEHICLE_GNSS_INVALID, VEHICLE_GNSS_ARRIVAL_SUMMARY, DSN_RECEIVED, RAUS_POINT_ONE_TOKEN_FETCH_ATTEMPT, RAUS_POINT_ONE_TOKEN_FETCH_SUCCESS, RAUS_POINT_ONE_TOKEN_FETCH_FAILED, POINT_ONE_API_KEY_FETCH_ATTEMPT, POINT_ONE_API_KEY_FETCH_SUCCESS, POINT_ONE_API_KEY_FETCH_FAILED, POLARIS_INIT_AUTH_ATTEMPT, POLARIS_INIT_AUTH_SUCCESS, POLARIS_INIT_AUTH_FAILED, POLARIS_CONNECTION_ATTEMPT, POLARIS_CONNECTION_SUCCESS, POLARIS_CONNECTION_FAILED, POLARIS_CONNECTION_LOST, POLARIS_WORK_ERROR, POLARIS_RTCM_BATCH_RECEIVED, POLARIS_SEND_LOCATION_FAILED, LOCATION_NOT_AVAILABLE, POLARIS_WORK_START, POLARIS_WORK_END, POLARIS_LOCATION_UPDATE_START, POLARIS_LOCATION_UPDATE_END, POLARIS_DISCONNECT, OTA_APK_DOWNLOAD_FAILED, OTA_APK_DOWNLOAD_STARTED, OTA_APK_DOWNLOAD_SUCCESS, OTA_APK_TRANSFER_COMPLETE_WITH_DURATION, OTA_APK_TRANSFER_DATA_NULL, OTA_APK_TRANSFER_FAILED, OTA_APK_TRANSFER_STARTED, OTA_APK_TRANSFER_DUPLICATE_FILE_SKIPPED, OTA_APK_DUPLICATE_TRANSFER_SKIPPED, OTA_APK_TRANSFER_RESUMED, OTA_CHUNK_TRANSFER_CANCELLED, OTA_CHUNK_TRANSFER_COMPLETE_WITH_DURATION, OTA_CHUNK_TRANSFER_EXCEPTION, OTA_CHUNK_TRANSFER_FAILED, OTA_CHUNK_TRANSFER_STARTED, OTA_CONFIG_FETCH_FAILED, OTA_CONFIG_FETCH_REQUEST_CONTENT, OTA_CONFIG_FETCH_REQUEST_RECEIVED_FROM_JJ, OTA_CONFIG_FETCH_DUPLICATE_REQUEST_RECEIVED_FROM_JJ, OTA_CONFIG_FETCH_REQUEST_RECEIVED_NULL, OTA_CONFIG_FETCH_STARTED, OTA_CONFIG_FETCH_SUCCESS, OTA_CONFIG_PROCESSING_STARTED, OTA_CONFIG_READ, OTA_DIRECTORY_CREATION_FAILED, OTA_FILE_CLEANUP_FAILED, OTA_FILE_DELETION_FAILED_AFTER_UPDATE, OTA_NOT_REQUIRED, PENDING_QUEUE_NEAR_CAPACITY, PENDING_QUEUE_OVERFLOW, PENDING_QUEUE_LOAD_FAILURE, MapSnapshotCapture, MapSnapshotCaptureSuccess, MapSnapshotCaptureFailed, SNAPSHOT_SEND_SUCCESS, SNAPSHOT_SEND_FAILED, NEXT_STOP_SEND_SUCCESS, NEXT_STOP_SEND_FAILED, NEXT_STOP_PARSE_FAILED, IM_ALREADY_HERE_STOP_MISMATCH, IM_ALREADY_HERE_STOP_NOT_AVAILABLE, NEXT_STOP_ACTION_UNHANDLED, SYSTEM_HEALTH, UNKNOWN_EVENT, BUNNY_DISCONNECTED, BUNNY_CONNECTED, BUNNY_NAVIGATION_STATE, VEHICLE_INFO_SENT, JJ_GEOFENCE_NON_CIRCULAR, JJ_GEOFENCE_UNAVAILABLE, JJ_GEOFENCE_ENFORCED, JJ_NAV_HINTS_UNAVAILABLE, JJ_NAV_HINTS_SENT, JJ_HWC_LOOKUP_FAILED, JJ_USER_SELECTED_UNABLE_TO_TAKE_PHOTO, SD_ELIGIBILITY_COMPUTED, SD_POD_UPLOAD, PHONE_CALL_REQUEST_RECEIVED, PHONE_CALL_INITIATED, PHONE_CALL_FAILED, PHONE_CALL_UNSUPPORTED_TYPE, OUTGOING_MESSAGE_DROPPED, LOCATION_FUSION_ATTACHED, LOCATION_FUSION_DETACHED, LOCATION_FUSION_STOP_SUMMARY, LOCATION_FUSION_SUBSTOP_SUMMARY, LOCATION_SOURCE_DROPPED, JJ_LOCATION_SOURCE_ENABLED, JJ_LOCATION_SOURCE_DISABLED, BUNNY_LOCATION_SOURCE_ENABLED, BUNNY_LOCATION_SOURCE_DISABLED, REMOTE_CONFIG_FETCH_SUCCESS, REMOTE_CONFIG_FETCH_FAILED, REMOTE_CONFIG_DECODE_FAILED, REMOTE_CONFIG_SYNC_THROTTLED, DEVICE_ELIGIBILITY_CONFIG_APPLIED, DEVICE_ELIGIBILITY_CONFIG_FETCH_FAILED, DEVICE_ELIGIBILITY_FETCH_THREW, PAQMAN_GET_ALL_USER_QUALIFICATIONS, PAQMAN_GET_ALL_USER_QUALIFICATIONS_4XX, PAQMAN_GET_ALL_USER_QUALIFICATIONS_5XX, TRAINING_QUALIFICATION_FETCH, TRAINING_QUALIFICATION_CHECK_FAILED, MAX_SUPPORTED_SUBSTOPS_CONFIG_APPLIED, MAX_SUPPORTED_SUBSTOPS_CONFIG_FETCH_FAILED, MAX_SUPPORTED_SUBSTOPS_FETCH_THREW, UNSUPPORTED_INSTRUCTIONS_CONFIG_APPLIED, UNSUPPORTED_INSTRUCTIONS_CONFIG_FETCH_FAILED, UNSUPPORTED_INSTRUCTIONS_FETCH_THREW, UNSUPPORTED_DELIVERY_SUBSTOP_LIMIT, SIGNATURE_SUBSTOP_STARTED, HANDOFF_INTENT_RECEIVED, SUBSTOP_STATE_PUSHED, SUBSTOP_STATE_PUSH_SKIPPED, SUBSTOP_STATE_QUERY_ANSWERED, SUBSTOP_STATE_QUERY_FAILED};
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        JJ_SESSION_START_FAILED = new JJMetricEvents("JJ_SESSION_START_FAILED", 7, "JJSessionStartFailed", false, 2, defaultConstructorMarker);
        JJ_BROADCASTING_START = new JJMetricEvents("JJ_BROADCASTING_START", 15, "JJBroadcastingStart", false, 2, defaultConstructorMarker);
        JJ_DEVICE_ACCESS_NOT_ALLOWED = new JJMetricEvents("JJ_DEVICE_ACCESS_NOT_ALLOWED", 23, "JJDeviceAccessNotAllowed", false, 2, defaultConstructorMarker);
        RABBIT_SUBSTOP_COMPLETE_BY_JJ = new JJMetricEvents("RABBIT_SUBSTOP_COMPLETE_BY_JJ", 31, "RabbitSubstopCompleteByJJ", false, 2, defaultConstructorMarker);
        DSN_RECEIVED = new JJMetricEvents("DSN_RECEIVED", 39, "DsnReceived", false, 2, defaultConstructorMarker);
        POLARIS_INIT_AUTH_SUCCESS = new JJMetricEvents("POLARIS_INIT_AUTH_SUCCESS", 47, "PolarisInitAndAuthSuccess", false, 2, defaultConstructorMarker);
        POLARIS_SEND_LOCATION_FAILED = new JJMetricEvents("POLARIS_SEND_LOCATION_FAILED", 55, "PolarisSendLocationFailed", false, 2, defaultConstructorMarker);
        OTA_APK_DOWNLOAD_STARTED = new JJMetricEvents("OTA_APK_DOWNLOAD_STARTED", 63, "OtaApkDownloadStarted", false, 2, defaultConstructorMarker);
        OTA_APK_TRANSFER_RESUMED = new JJMetricEvents("OTA_APK_TRANSFER_RESUMED", 71, "OtaApkTransferResumed", false, 2, defaultConstructorMarker);
        OTA_CONFIG_FETCH_REQUEST_RECEIVED_FROM_JJ = new JJMetricEvents("OTA_CONFIG_FETCH_REQUEST_RECEIVED_FROM_JJ", 79, "OtaConfigFetchRequestReceivedFromJJ", false, 2, defaultConstructorMarker);
        OTA_FILE_CLEANUP_FAILED = new JJMetricEvents("OTA_FILE_CLEANUP_FAILED", 87, "OtaFileCleanupFailed", false, 2, defaultConstructorMarker);
        MapSnapshotCaptureFailed = new JJMetricEvents("MapSnapshotCaptureFailed", 95, "MapSnapshotCaptureFailed", false, 2, defaultConstructorMarker);
        NEXT_STOP_ACTION_UNHANDLED = new JJMetricEvents("NEXT_STOP_ACTION_UNHANDLED", 103, "NextStopActionUnhandled", false, 2, defaultConstructorMarker);
        JJ_GEOFENCE_UNAVAILABLE = new JJMetricEvents("JJ_GEOFENCE_UNAVAILABLE", 111, "JJGeofenceUnavailable", false, 2, defaultConstructorMarker);
        PHONE_CALL_REQUEST_RECEIVED = new JJMetricEvents("PHONE_CALL_REQUEST_RECEIVED", 119, "PhoneCallRequestReceived", false, 2, defaultConstructorMarker);
        LOCATION_FUSION_SUBSTOP_SUMMARY = new JJMetricEvents("LOCATION_FUSION_SUBSTOP_SUMMARY", 127, "LocationFusionSubstopSummary", false, 2, defaultConstructorMarker);
        REMOTE_CONFIG_DECODE_FAILED = new JJMetricEvents("REMOTE_CONFIG_DECODE_FAILED", 135, "RemoteConfigDecodeFailed", false, 2, defaultConstructorMarker);
        MAX_SUPPORTED_SUBSTOPS_FETCH_THREW = new JJMetricEvents("MAX_SUPPORTED_SUBSTOPS_FETCH_THREW", 147, "MaxSupportedSubstopsFetchThrew", false, 2, defaultConstructorMarker);
        SUBSTOP_STATE_PUSH_SKIPPED = new JJMetricEvents("SUBSTOP_STATE_PUSH_SKIPPED", 155, "SubstopStatePushSkipped", false, 2, defaultConstructorMarker);
        JJMetricEvents[] jJMetricEventsArr$values = $values();
        $VALUES = jJMetricEventsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(jJMetricEventsArr$values);
    }

    private JJMetricEvents(String str, int i2, String str2, boolean z2) {
        super(str, i2);
        this.eventName = str2;
        this.publishWhenTrainingGated = z2;
    }

    public /* synthetic */ JJMetricEvents(String str, int i2, String str2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, (i3 & 2) != 0 ? false : z2);
    }

    public static EnumEntries<JJMetricEvents> getEntries() {
        return $ENTRIES;
    }

    public static JJMetricEvents valueOf(String str) {
        return (JJMetricEvents) Enum.valueOf(JJMetricEvents.class, str);
    }

    public static JJMetricEvents[] values() {
        return (JJMetricEvents[]) $VALUES.clone();
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final boolean getPublishWhenTrainingGated() {
        return this.publishWhenTrainingGated;
    }
}
