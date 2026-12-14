package com.amazon.majixplatform.metrics.gson;

import androidx.media3.common.MimeTypes;
import com.amazon.identity.auth.device.api.MAPWebViewEventHelper;
import com.amazon.location.engine.source.fusion.DeviceLocationProviderAdapter;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.minerva.JourneyMinervaEmitter;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FirehoseEvent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u00010\u0005J\u001d\u00107\u001a\u0002042\u0006\u00105\u001a\u00020\u00052\b\u00106\u001a\u0004\u0018\u000100¢\u0006\u0002\u00108R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR \u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010#\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002000*8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.¨\u00069"}, d2 = {"Lcom/amazon/majixplatform/metrics/gson/FirehoseEvent;", "", "<init>", "()V", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "getEventType", "()Ljava/lang/String;", "setEventType", "(Ljava/lang/String;)V", "eventTimestamp", "", "getEventTimestamp", "()Ljava/lang/Long;", "setEventTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "arrivalTimestamp", "getArrivalTimestamp", "setArrivalTimestamp", "eventVersion", "getEventVersion", "setEventVersion", "mAndroidAppDetails", "Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails;", "getMAndroidAppDetails", "()Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails;", "setMAndroidAppDetails", "(Lcom/amazon/majixplatform/metrics/gson/AndroidAppDetails;)V", "mClientInfo", "Lcom/amazon/majixplatform/metrics/gson/ClientInfo;", "getMClientInfo", "()Lcom/amazon/majixplatform/metrics/gson/ClientInfo;", "setMClientInfo", "(Lcom/amazon/majixplatform/metrics/gson/ClientInfo;)V", "mAndroidDeviceDetails", "Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;", "getMAndroidDeviceDetails", "()Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;", "setMAndroidDeviceDetails", "(Lcom/amazon/majixplatform/metrics/gson/AndroidDeviceDetails;)V", MessageBusConstant.ATTRIBUTES, "", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics", "", "getMetrics", "setMetrics", "addAttribute", "", "key", "value", "addMetric", "(Ljava/lang/String;Ljava/lang/Double;)V", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FirehoseEvent {

    @SerializedName("arrival_timestamp")
    private Long arrivalTimestamp;

    @SerializedName(JourneyMinervaEmitter.KEY_EVENT_TIMESTAMP)
    private Long eventTimestamp;

    @SerializedName(MAPWebViewEventHelper.KEY_EVENT_TYPE)
    private String eventType;

    @SerializedName("event_version")
    private String eventVersion;

    @SerializedName(MimeTypes.BASE_TYPE_APPLICATION)
    private AndroidAppDetails mAndroidAppDetails;

    @SerializedName(DeviceLocationProviderAdapter.PROVIDER_NAME)
    private AndroidDeviceDetails mAndroidDeviceDetails;

    @SerializedName("client")
    private ClientInfo mClientInfo;

    @SerializedName(MessageBusConstant.ATTRIBUTES)
    private Map<String, String> attributes = new HashMap();

    @SerializedName("metrics")
    private Map<String, Double> metrics = new HashMap();

    public final void addAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null) {
            this.attributes.put(key, value);
        }
    }

    public final void addMetric(String key, Double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null) {
            this.metrics.put(key, Double.valueOf(value.doubleValue()));
        }
    }

    public final Long getArrivalTimestamp() {
        return this.arrivalTimestamp;
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final Long getEventTimestamp() {
        return this.eventTimestamp;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getEventVersion() {
        return this.eventVersion;
    }

    public final AndroidAppDetails getMAndroidAppDetails() {
        return this.mAndroidAppDetails;
    }

    public final AndroidDeviceDetails getMAndroidDeviceDetails() {
        return this.mAndroidDeviceDetails;
    }

    public final ClientInfo getMClientInfo() {
        return this.mClientInfo;
    }

    public final Map<String, Double> getMetrics() {
        return this.metrics;
    }

    public final void setArrivalTimestamp(Long l2) {
        this.arrivalTimestamp = l2;
    }

    public final void setAttributes(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.attributes = map;
    }

    public final void setEventTimestamp(Long l2) {
        this.eventTimestamp = l2;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setEventVersion(String str) {
        this.eventVersion = str;
    }

    public final void setMAndroidAppDetails(AndroidAppDetails androidAppDetails) {
        this.mAndroidAppDetails = androidAppDetails;
    }

    public final void setMAndroidDeviceDetails(AndroidDeviceDetails androidDeviceDetails) {
        this.mAndroidDeviceDetails = androidDeviceDetails;
    }

    public final void setMClientInfo(ClientInfo clientInfo) {
        this.mClientInfo = clientInfo;
    }

    public final void setMetrics(Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.metrics = map;
    }
}
