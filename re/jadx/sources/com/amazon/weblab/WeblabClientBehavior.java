package com.amazon.weblab;

import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import com.amazon.weblab.util.AmazonWeblabHasLocalOverrideResult;
import com.amazon.weblab.util.AmazonWeblabResult;
import com.amazon.weblab.util.AmazonWeblabTreatmentNoTriggerResult;
import com.amazon.weblab.util.AmazonWeblabTreatmentResult;
import com.amazon.weblab.util.AmazonWeblabVisitorIdType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: WeblabClientBehavior.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J,\u0010\b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000fH&J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\n\u001a\u00020\tH&J,\u0010\u0011\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000fH&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0013H&J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH&J \u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\tH&J(\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH&J,\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000fH&J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020%H&¨\u0006&"}, d2 = {"Lcom/amazon/weblab/WeblabClientBehavior;", "", "addSubscriber", "", "onWeblabClientUpdateCallback", "Ljava/lang/Runnable;", "flush", "Lcom/amazon/weblab/util/AmazonWeblabResult;", "getTreatment", "", "weblabName", "Lcom/amazon/weblab/util/AmazonWeblabTreatmentResult;", "obfuscatedMarketplaceId", "experimentId", "visitorIds", "", "Lcom/amazon/weblab/util/AmazonWeblabVisitorIdType;", "getTreatmentNoTrigger", "Lkotlin/Pair;", "Lcom/amazon/weblab/util/AmazonWeblabTreatmentNoTriggerResult;", "hasLocalOverride", "Lcom/amazon/weblab/util/AmazonWeblabHasLocalOverrideResult;", "recordTrigger", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "removeLocalOverride", "sendCountMetric", "operation", "value", "", "sendErrorMetric", "statusCode", "errorMessage", "sendMetric", "metricType", "dimensions", "sendTimeMetric", "setLocalOverride", "", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface WeblabClientBehavior {
    void addSubscriber(Runnable onWeblabClientUpdateCallback);

    AmazonWeblabResult flush();

    AmazonWeblabTreatmentResult getTreatment(String obfuscatedMarketplaceId, String experimentId, Map<AmazonWeblabVisitorIdType, String> visitorIds);

    String getTreatment(String weblabName);

    AmazonWeblabTreatmentNoTriggerResult getTreatmentNoTrigger(String obfuscatedMarketplaceId, String experimentId, Map<AmazonWeblabVisitorIdType, String> visitorIds);

    Pair<String, AmazonWeblabTreatmentNoTriggerResult> getTreatmentNoTrigger(String weblabName);

    AmazonWeblabHasLocalOverrideResult hasLocalOverride(String experimentId);

    AmazonWeblabResult recordTrigger(AmazonWeblabTreatmentNoTriggerResult treatment);

    AmazonWeblabResult removeLocalOverride(String experimentId);

    void sendCountMetric(String operation, long value);

    void sendErrorMetric(String operation, long value);

    void sendErrorMetric(String operation, long value, String statusCode);

    void sendErrorMetric(String operation, long value, String statusCode, String errorMessage);

    void sendMetric(String metricType, long value, Map<String, String> dimensions);

    void sendTimeMetric(String operation, long value);

    AmazonWeblabResult setLocalOverride(String experimentId, int treatment);
}
