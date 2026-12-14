package com.amazon.rabbit.lapin.metric;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureMetrics.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jn\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0016J8\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rH\u0016Jl\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rH\u0016¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/FeatureMetrics;", "", "createAppLoadedPageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "pageLoaded", "Lcom/amazon/rabbit/lapin/metric/Page;", "type", "", "subtype", MetricsConstants.DESCRIPTION, "status", "substatus", "extraAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "success", "", "createReceivedDeeplinkMetric", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "createUserTappedUiElementMetric", "uiElement", "Lcom/amazon/rabbit/lapin/metric/UiElement;", "pageMetric", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeatureMetrics {

    /* JADX INFO: compiled from: FeatureMetrics.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static LapinMetric createAppLoadedPageMetric(FeatureMetrics featureMetrics, Page pageLoaded, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map, boolean z2) {
            Intrinsics.checkNotNullParameter(pageLoaded, "pageLoaded");
            return FeatureMetrics.super.createAppLoadedPageMetric(pageLoaded, str, str2, str3, str4, str5, map, z2);
        }

        @Deprecated
        public static LapinMetric createReceivedDeeplinkMetric(FeatureMetrics featureMetrics, String str, String str2, Map<EventMetrics, ? extends Number> map) {
            return FeatureMetrics.super.createReceivedDeeplinkMetric(str, str2, map);
        }

        @Deprecated
        public static LapinMetric createUserTappedUiElementMetric(FeatureMetrics featureMetrics, UiElement uiElement, LapinMetric pageMetric, String str, String str2, String str3, String str4, String str5, Map<EventAttributes, String> map) {
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
            return FeatureMetrics.super.createUserTappedUiElementMetric(uiElement, pageMetric, str, str2, str3, str4, str5, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LapinMetric createAppLoadedPageMetric$default(FeatureMetrics featureMetrics, Page page, String str, String str2, String str3, String str4, String str5, Map map, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAppLoadedPageMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        if ((i2 & 64) != 0) {
            map = null;
        }
        if ((i2 & 128) != 0) {
            z2 = true;
        }
        return featureMetrics.createAppLoadedPageMetric(page, str, str2, str3, str4, str5, map, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LapinMetric createReceivedDeeplinkMetric$default(FeatureMetrics featureMetrics, String str, String str2, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createReceivedDeeplinkMetric");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            map = null;
        }
        return featureMetrics.createReceivedDeeplinkMetric(str, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LapinMetric createUserTappedUiElementMetric$default(FeatureMetrics featureMetrics, UiElement uiElement, LapinMetric lapinMetric, String str, String str2, String str3, String str4, String str5, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createUserTappedUiElementMetric");
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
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
            map = null;
        }
        return featureMetrics.createUserTappedUiElementMetric(uiElement, lapinMetric, str, str2, str3, str4, str5, map);
    }

    default LapinMetric createAppLoadedPageMetric(Page pageLoaded, String type, String subtype, String description, String status, String substatus, Map<EventAttributes, String> extraAttributes, boolean success) {
        Intrinsics.checkNotNullParameter(pageLoaded, "pageLoaded");
        return LapinMetric.INSTANCE.createAppLoadedPageMetric(pageLoaded, type, subtype, description, status, substatus, extraAttributes, success);
    }

    default LapinMetric createReceivedDeeplinkMetric(String type, String subtype, Map<EventMetrics, ? extends Number> eventMetrics) {
        return LapinMetric.INSTANCE.createReceivedDeeplinkMetric(type, subtype, eventMetrics);
    }

    default LapinMetric createUserTappedUiElementMetric(UiElement uiElement, LapinMetric pageMetric, String type, String subtype, String description, String status, String substatus, Map<EventAttributes, String> extraAttributes) {
        Intrinsics.checkNotNullParameter(uiElement, "uiElement");
        Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
        return LapinMetric.Companion.createUserTappedUiElementMetric$default(LapinMetric.INSTANCE, uiElement, pageMetric, type, subtype, description, status, substatus, extraAttributes, false, 256, null);
    }
}
