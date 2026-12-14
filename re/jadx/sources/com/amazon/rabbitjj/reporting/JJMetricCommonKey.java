package com.amazon.rabbitjj.reporting;

import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.business.swa.containers.controllers.ShipperContainerMessagePayload;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.gallery.main.GalleryBricExtras;
import com.amazon.rabbit.android.minerva.JourneyIdentitySnapshotProvider;
import com.amazon.rabbit.dvic.kmp.dependencies.metrics.MetricEvent;
import com.amazon.rabbitkirchhoff.database.KirchhoffDaoConstants;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.util.CognitoServiceConstants;
import com.facebook.react.modules.appstate.AppStateModule;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: JJMetricHelper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u0006/"}, d2 = {"Lcom/amazon/rabbitjj/reporting/JJMetricCommonKey;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", JourneyIdentitySnapshotProvider.KEY_APP_VERSION, "DEVICE_SERIAL_NUMBER", "EVENT_NAME", "JJ_APP_VERSION", "LOCAL_TIME", "METADATA", "METADATA_STOP_ID", "METADATA_SUBSTOP_COUNT", "METADATA_SUBSTOP_ID_LIST", "METADATA_EVENT_STOP_ID", "METADATA_BT_NAME_BEFORE", "METADATA_BT_NAME_AFTER", "METADATA_BT_MAC_ADDRESS", "METADATA_JJ_DSN", "METADATA_PAIR_FAIL_REASON", "METADATA_BT_IS_DISCOVERABLE", "METADATA_MAP_SNAPSHOT_FAILURE", "METADATA_IS_VAN_UP", "METADATA_ERR_MSG", "METADATA_LATENCY", "METADATA_ERROR", "METADATA_ACTIVE", "METADATA_RETRY_COUNT", "METADATA_SIZE", "METADATA_NAVIGATION_EVENT_TYPE", "METADATA_LOCALE", "METADATA_STOP_COMPLETE", "METADATA_STATE_COUNT", "METADATA_WORKFLOW_TYPE", "METADATA_REJECTION_REASON", "REASON_CODE", JourneyIdentitySnapshotProvider.KEY_SERVICE_AREA_ID, "SESSION_STATE", GalleryBricExtras.STOP_ID, "SUBEVENT_NAME", "SUBSTOP_ID", CognitoServiceConstants.CHLG_RESP_TIMESTAMP, "TIMESTAMP_ZONE", JourneyIdentitySnapshotProvider.KEY_TRANSPORTER_ID, "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum JJMetricCommonKey {
    APP_VERSION("appVersion"),
    DEVICE_SERIAL_NUMBER(ExecutionEventDaoConstants.COLUMN_DEVICE_SERIAL),
    EVENT_NAME(ExecutionEventDaoConstants.COLUMN_EVENT_NAME),
    JJ_APP_VERSION("jjAppVersion"),
    LOCAL_TIME("timestampLocal"),
    METADATA("metadata"),
    METADATA_STOP_ID("stop_id"),
    METADATA_SUBSTOP_COUNT("substop_count"),
    METADATA_SUBSTOP_ID_LIST("substop_id_list"),
    METADATA_EVENT_STOP_ID("event_stop_id"),
    METADATA_BT_NAME_BEFORE("bt_name_before"),
    METADATA_BT_NAME_AFTER("bt_name_after"),
    METADATA_BT_MAC_ADDRESS("bt_mac_address"),
    METADATA_JJ_DSN("jj_dsn"),
    METADATA_PAIR_FAIL_REASON("pair_fail_reason"),
    METADATA_BT_IS_DISCOVERABLE("bt_is_discoverable"),
    METADATA_MAP_SNAPSHOT_FAILURE("map_snapshot_failure"),
    METADATA_IS_VAN_UP("is_van_up"),
    METADATA_ERR_MSG("err_msg"),
    METADATA_LATENCY("latencyMs"),
    METADATA_ERROR("error"),
    METADATA_ACTIVE(AppStateModule.APP_STATE_ACTIVE),
    METADATA_RETRY_COUNT(MetricEvent.METRIC_RETRY_COUNT),
    METADATA_SIZE(MetricsConfigurationConstants.SIZE_KEY),
    METADATA_NAVIGATION_EVENT_TYPE("navigation_event_type"),
    METADATA_LOCALE("locale"),
    METADATA_STOP_COMPLETE("stop_complete"),
    METADATA_STATE_COUNT("state_count"),
    METADATA_WORKFLOW_TYPE("workflow_type"),
    METADATA_REJECTION_REASON("rejection_reason"),
    REASON_CODE("reasonCode"),
    SERVICE_AREA_ID(ShipperContainerMessagePayload.SERVICE_AREA_ID),
    SESSION_STATE("sessionState"),
    STOP_ID("stopId"),
    SUBEVENT_NAME("subeventName"),
    SUBSTOP_ID("substopId"),
    TIMESTAMP(KirchhoffDaoConstants.COLUMN_TIMESTAMP),
    TIMESTAMP_ZONE("timestampZone"),
    TRANSPORTER_ID("transporterId");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String key;

    JJMetricCommonKey(String str) {
        this.key = str;
    }

    public static EnumEntries<JJMetricCommonKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }
}
