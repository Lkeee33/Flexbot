package com.amazon.flex.scheduling.lux;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.lux.instrumentation.event.GlanceViewTracker;
import com.amazon.minerva.client.thirdparty.api.Predefined;
import com.amazon.minerva.client.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.lux.publishers.minerva.MinervaAttributeSet;
import com.amazon.rabbit.lux.publishers.minerva.MinervaAttributeSetKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlexSchedulingMetric.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR$\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR$\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR$\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR$\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\fR$\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR$\u0010\"\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\fR$\u0010%\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR$\u0010(\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR$\u0010+\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010\fR$\u0010.\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\n\"\u0004\b0\u0010\fR$\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010:\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R$\u0010=\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00104\"\u0004\b?\u00106R$\u0010@\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00104\"\u0004\bB\u00106R$\u0010C\u001a\u0002012\u0006\u0010\u0007\u001a\u000201@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00104\"\u0004\bE\u00106¨\u0006F"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingMetric;", "Lcom/amazon/rabbit/lux/publishers/minerva/MinervaAttributeSet;", "metricGroupId", "", MetricsConfigurationConstants.SCHEMA_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "value", MetricsConstants.ATTR_SDK, "getSdk", "()Ljava/lang/String;", "setSdk", "(Ljava/lang/String;)V", "uiElement", "getUiElement", "setUiElement", "pageType", "getPageType", "setPageType", "sessionId", "getSessionId", "setSessionId", "rootSessionId", "getRootSessionId", "setRootSessionId", "event", "getEvent", "setEvent", "totalItemCount", "getTotalItemCount", "setTotalItemCount", "maxScrollDepthPercentage", "getMaxScrollDepthPercentage", "setMaxScrollDepthPercentage", "glanceItems", "getGlanceItems", "setGlanceItems", GlanceViewTracker.JSON_KEY_ITEM_POSITION, "getItemPosition", "setItemPosition", GlanceViewTracker.JSON_KEY_ITEM_ID, "getItemId", "setItemId", "itemType", "getItemType", "setItemType", "objectId", "getObjectId", "setObjectId", "", "predefinedCountryOfResidence", "getPredefinedCountryOfResidence", "()Z", "setPredefinedCountryOfResidence", "(Z)V", "predefinedCustomerId", "getPredefinedCustomerId", "setPredefinedCustomerId", "predefinedPlatform", "getPredefinedPlatform", "setPredefinedPlatform", "predefinedSoftwareVersion", "getPredefinedSoftwareVersion", "setPredefinedSoftwareVersion", "predefinedModel", "getPredefinedModel", "setPredefinedModel", "predefinedHardware", "getPredefinedHardware", "setPredefinedHardware", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FlexSchedulingMetric extends MinervaAttributeSet {
    public static final int $stable = 8;
    private String event;
    private String glanceItems;
    private String itemId;
    private String itemPosition;
    private String itemType;
    private String maxScrollDepthPercentage;
    private String objectId;
    private String pageType;
    private boolean predefinedCountryOfResidence;
    private boolean predefinedCustomerId;
    private boolean predefinedHardware;
    private boolean predefinedModel;
    private boolean predefinedPlatform;
    private boolean predefinedSoftwareVersion;
    private String rootSessionId;
    private String sdk;
    private String sessionId;
    private String totalItemCount;
    private String uiElement;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexSchedulingMetric(String metricGroupId, String schemaId) {
        super(metricGroupId, schemaId, -1);
        Intrinsics.checkNotNullParameter(metricGroupId, "metricGroupId");
        Intrinsics.checkNotNullParameter(schemaId, "schemaId");
        this.sdk = "";
        this.uiElement = "";
        this.pageType = "";
        this.sessionId = "";
        this.rootSessionId = "";
        this.event = "";
        this.totalItemCount = "";
        this.maxScrollDepthPercentage = "";
        this.glanceItems = "";
        this.itemPosition = "";
        this.itemId = "";
        this.itemType = "";
        this.objectId = "";
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getGlanceItems() {
        return this.glanceItems;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemPosition() {
        return this.itemPosition;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final String getMaxScrollDepthPercentage() {
        return this.maxScrollDepthPercentage;
    }

    public final String getObjectId() {
        return this.objectId;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final boolean getPredefinedCountryOfResidence() {
        return this.predefinedCountryOfResidence;
    }

    public final boolean getPredefinedCustomerId() {
        return this.predefinedCustomerId;
    }

    public final boolean getPredefinedHardware() {
        return this.predefinedHardware;
    }

    public final boolean getPredefinedModel() {
        return this.predefinedModel;
    }

    public final boolean getPredefinedPlatform() {
        return this.predefinedPlatform;
    }

    public final boolean getPredefinedSoftwareVersion() {
        return this.predefinedSoftwareVersion;
    }

    public final String getRootSessionId() {
        return this.rootSessionId;
    }

    public final String getSdk() {
        return this.sdk;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTotalItemCount() {
        return this.totalItemCount;
    }

    public final String getUiElement() {
        return this.uiElement;
    }

    public final void setEvent(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("event", value);
    }

    public final void setGlanceItems(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("glanceItems", value);
    }

    public final void setItemId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString(GlanceViewTracker.JSON_KEY_ITEM_ID, value);
    }

    public final void setItemPosition(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString(GlanceViewTracker.JSON_KEY_ITEM_POSITION, value);
    }

    public final void setItemType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("itemType", value);
    }

    public final void setMaxScrollDepthPercentage(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("maxScrollDepthPercentage", value);
    }

    public final void setObjectId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("objectId", value);
    }

    public final void setPageType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("pageType", value);
    }

    public final void setPredefinedCountryOfResidence(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.COUNTRY_OF_RESIDENCE);
    }

    public final void setPredefinedCustomerId(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.CUSTOMER_ID);
    }

    public final void setPredefinedHardware(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.HARDWARE);
    }

    public final void setPredefinedModel(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.MODEL);
    }

    public final void setPredefinedPlatform(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.PLATFORM);
    }

    public final void setPredefinedSoftwareVersion(boolean z2) {
        MinervaAttributeSetKt.addPredefined(getMetricEvent(), z2, Predefined.SOFTWARE_VERSION);
    }

    public final void setRootSessionId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("rootSessionId", value);
    }

    public final void setSdk(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString(MetricsConstants.ATTR_SDK, value);
    }

    public final void setSessionId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("sessionId", value);
    }

    public final void setTotalItemCount(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("totalItemCount", value);
    }

    public final void setUiElement(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMetricEvent().addString("uiElement", value);
    }
}
