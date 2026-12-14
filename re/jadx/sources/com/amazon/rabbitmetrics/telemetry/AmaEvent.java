package com.amazon.rabbitmetrics.telemetry;

import androidx.media3.common.MimeTypes;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import com.amazon.rabbit.android.minerva.JourneyMinervaEmitter;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* JADX INFO: loaded from: classes17.dex */
class AmaEvent<AttributeType, MetricType> {

    @SerializedName(MessageBusConstant.ATTRIBUTES)
    Map<AttributeType, String> attributes;

    @SerializedName(JourneyMinervaEmitter.KEY_EVENT_TIMESTAMP)
    Long eventTimestamp;

    @SerializedName(MAPWebViewEventHelper.KEY_EVENT_TYPE)
    String eventType;

    @SerializedName("event_version")
    String eventVersion;

    @SerializedName(MimeTypes.BASE_TYPE_APPLICATION)
    AndroidAppDetails mAndroidAppDetails;

    @SerializedName(DeviceLocationProviderAdapter.PROVIDER_NAME)
    AndroidDeviceDetails mAndroidDeviceDetails;

    @SerializedName("client")
    ClientInfo mClientInfo;

    @SerializedName("metrics")
    Map<MetricType, Double> metrics;

    public void setAttributes(Map<AttributeType, String> map) {
        this.attributes = map;
    }

    public void setEventTimestamp(Long l2) {
        this.eventTimestamp = l2;
    }

    public void setEventType(String str) {
        this.eventType = str;
    }

    public void setEventVersion(String str) {
        this.eventVersion = str;
    }

    public void setMAndroidAppDetails(AndroidAppDetails androidAppDetails) {
        this.mAndroidAppDetails = androidAppDetails;
    }

    public void setMAndroidDeviceDetails(AndroidDeviceDetails androidDeviceDetails) {
        this.mAndroidDeviceDetails = androidDeviceDetails;
    }

    public void setMClientInfo(ClientInfo clientInfo) {
        this.mClientInfo = clientInfo;
    }

    public void setMetrics(Map<MetricType, Double> map) {
        this.metrics = map;
    }
}
