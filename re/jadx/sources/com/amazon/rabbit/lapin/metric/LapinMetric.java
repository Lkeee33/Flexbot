package com.amazon.rabbit.lapin.metric;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LapinMetric.kt */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0001IBµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0000J\u0018\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u00010\u0005J\u0010\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00100\u001a\u00020\u0012J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011HÆ\u0003J\u0017\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0017HÆ\u0003J¹\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0014\u0010E\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010F\u001a\u00020GHÖ\u0081\u0004J\n\u0010H\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u00103\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006J"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "workflowType", "", "pageLoaded", "Lcom/amazon/rabbit/lapin/metric/Page;", "uiElement", "Lcom/amazon/rabbit/lapin/metric/UiElement;", "actionSource", "type", "subtype", MetricsConstants.DESCRIPTION, "status", "substatus", "extraAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "success", "", "<init>", "(Lcom/amazon/rabbitmobilemetrics/keys/EventNames;Ljava/lang/String;Lcom/amazon/rabbit/lapin/metric/Page;Lcom/amazon/rabbit/lapin/metric/UiElement;Lcom/amazon/rabbit/lapin/metric/Page;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Z)V", "getEventName", "()Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "getWorkflowType", "()Ljava/lang/String;", "getPageLoaded", "()Lcom/amazon/rabbit/lapin/metric/Page;", "getUiElement", "()Lcom/amazon/rabbit/lapin/metric/UiElement;", "getActionSource", "getType", "getSubtype", "getDescription", "getStatus", "getSubstatus", "getExtraAttributes", "()Ljava/util/Map;", "getEventMetrics", "getSuccess", "()Z", "copyCommonAttributes", "other", "addExtraAttribute", "attribute", "value", "getExtraAttribute", "metric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "getMetric", "()Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "hashCode", "", "toString", "Companion", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LapinMetric {
    private final Page actionSource;
    private final String description;
    private final Map<EventMetrics, Number> eventMetrics;
    private final EventNames eventName;
    private final Map<EventAttributes, String> extraAttributes;
    private final Page pageLoaded;
    private final String status;
    private final String substatus;
    private final String subtype;
    private final boolean success;
    private final String type;
    private final UiElement uiElement;
    private final String workflowType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: LapinMetric.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jl\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J6\u0010\u0013\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000fJt\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0092\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020&\u0018\u00010\u000fJ\u0018\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\tJ\u0018\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\t¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/lapin/metric/LapinMetric$Companion;", "", "<init>", "()V", "createAppLoadedPageMetric", "Lcom/amazon/rabbit/lapin/metric/LapinMetric;", "pageLoaded", "Lcom/amazon/rabbit/lapin/metric/Page;", "type", "", "subtype", MetricsConstants.DESCRIPTION, "status", "substatus", "extraAttributes", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "success", "", "createReceivedDeeplinkMetric", "eventMetrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "createUserTappedUiElementMetric", "uiElement", "Lcom/amazon/rabbit/lapin/metric/UiElement;", "pageMetric", "createErrorMetric", "severity", "caughtLocation", "message", "throwable", "", "exceptionClass", "exceptionMessage", "errorType", "errorSubtype", "errorCode", "", "createInvalidDataMetric", "errorMessage", "callerSignature", "createInvalidTranslationMetric", "resourceKey", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LapinMetric createAppLoadedPageMetric$default(Companion companion, Page page, String str, String str2, String str3, String str4, String str5, Map map, boolean z2, int i2, Object obj) {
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
            return companion.createAppLoadedPageMetric(page, str, str2, str3, str4, str5, map, z2);
        }

        public static /* synthetic */ LapinMetric createErrorMetric$default(Companion companion, String str, String str2, String str3, Throwable th, String str4, String str5, String str6, String str7, String str8, Map map, Map map2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                th = null;
            }
            if ((i2 & 16) != 0) {
                str4 = null;
            }
            if ((i2 & 32) != 0) {
                str5 = null;
            }
            if ((i2 & 64) != 0) {
                str6 = null;
            }
            if ((i2 & 128) != 0) {
                str7 = null;
            }
            if ((i2 & 256) != 0) {
                str8 = null;
            }
            return companion.createErrorMetric(str, str2, str3, th, str4, str5, str6, str7, str8, map, map2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LapinMetric createReceivedDeeplinkMetric$default(Companion companion, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                map = null;
            }
            return companion.createReceivedDeeplinkMetric(str, str2, map);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LapinMetric createUserTappedUiElementMetric$default(Companion companion, UiElement uiElement, LapinMetric lapinMetric, String str, String str2, String str3, String str4, String str5, Map map, boolean z2, int i2, Object obj) {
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
            if ((i2 & 256) != 0) {
                z2 = true;
            }
            return companion.createUserTappedUiElementMetric(uiElement, lapinMetric, str, str2, str3, str4, str5, map, z2);
        }

        public final LapinMetric createAppLoadedPageMetric(Page pageLoaded, String type, String subtype, String description, String status, String substatus, Map<EventAttributes, String> extraAttributes, boolean success) {
            Intrinsics.checkNotNullParameter(pageLoaded, "pageLoaded");
            return new LapinMetric(EventNames.APP_LOADED_PAGE, null, pageLoaded, null, null, type, subtype, description, status, substatus, extraAttributes, null, success, 2074, null);
        }

        public final LapinMetric createErrorMetric(String severity, String caughtLocation, String message, Throwable throwable, String exceptionClass, String exceptionMessage, String errorType, String errorSubtype, String errorCode, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, Double> eventMetrics) {
            String message2;
            Intrinsics.checkNotNullParameter(severity, "severity");
            Intrinsics.checkNotNullParameter(caughtLocation, "caughtLocation");
            Intrinsics.checkNotNullParameter(message, "message");
            LapinMetric lapinMetricAddExtraAttribute = LapinMetric.copy$default(new LapinMetric(EventNames.APP_GENERAL_WORKFLOW_ERROR, null, null, null, null, errorType, errorSubtype, message, null, null, null, null, false, 7966, null), null, null, null, null, null, null, null, null, null, null, extraAttributes, eventMetrics, false, 5119, null).addExtraAttribute(EventAttributes.SEVERITY, severity).addExtraAttribute(EventAttributes.CAUGHT_LOCATION, caughtLocation).addExtraAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, throwable != null ? throwable.getClass().getSimpleName() : exceptionClass);
            EventAttributes eventAttributes = EventAttributes.CAUGHT_EXCEPTION_MESSAGE;
            if (throwable == null || (message2 = throwable.getMessage()) == null) {
                message2 = exceptionMessage;
            }
            return lapinMetricAddExtraAttribute.addExtraAttribute(eventAttributes, message2).addExtraAttribute(EventAttributes.FAILURE_REASON, errorCode);
        }

        public final LapinMetric createInvalidDataMetric(String errorMessage, String callerSignature) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new LapinMetric(EventNames.APP_HAS_INVALID_DATA, null, null, null, null, null, null, errorMessage, null, null, null, null, false, 8062, null).addExtraAttribute(EventAttributes.CAUGHT_LOCATION, callerSignature);
        }

        public final LapinMetric createInvalidTranslationMetric(String resourceKey, String callerSignature) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            return new LapinMetric(EventNames.FAILED_TO_TRANSLATE_STRING_KEY, null, null, null, null, null, null, null, null, null, null, null, false, 8190, null).addExtraAttribute(EventAttributes.RESOURCE, resourceKey).addExtraAttribute(EventAttributes.DESCRIPTION, callerSignature);
        }

        public final LapinMetric createReceivedDeeplinkMetric(String type, String subtype, Map<EventMetrics, ? extends Number> eventMetrics) {
            return new LapinMetric(EventNames.APP_RECEIVED_DEEPLINK, null, null, null, null, type, subtype, null, null, null, null, eventMetrics, false, 6046, null);
        }

        public final LapinMetric createUserTappedUiElementMetric(UiElement uiElement, LapinMetric pageMetric, String type, String subtype, String description, String status, String substatus, Map<EventAttributes, String> extraAttributes, boolean success) {
            Intrinsics.checkNotNullParameter(uiElement, "uiElement");
            Intrinsics.checkNotNullParameter(pageMetric, "pageMetric");
            return new LapinMetric(EventNames.USER_TAPPED_UI_ELEMENT, null, null, uiElement, pageMetric.getPageLoaded(), type, subtype, description, status, substatus, extraAttributes, null, success, 2054, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LapinMetric(EventNames eventName, String str, Page page, UiElement uiElement, Page page2, String str2, String str3, String str4, String str5, String str6, Map<EventAttributes, String> map, Map<EventMetrics, ? extends Number> map2, boolean z2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.workflowType = str;
        this.pageLoaded = page;
        this.uiElement = uiElement;
        this.actionSource = page2;
        this.type = str2;
        this.subtype = str3;
        this.description = str4;
        this.status = str5;
        this.substatus = str6;
        this.extraAttributes = map;
        this.eventMetrics = map2;
        this.success = z2;
    }

    public /* synthetic */ LapinMetric(EventNames eventNames, String str, Page page, UiElement uiElement, Page page2, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(eventNames, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : page, (i2 & 8) != 0 ? null : uiElement, (i2 & 16) != 0 ? null : page2, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? null : str4, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? null : str6, (i2 & 1024) != 0 ? null : map, (i2 & 2048) == 0 ? map2 : null, (i2 & 4096) != 0 ? true : z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LapinMetric copy$default(LapinMetric lapinMetric, EventNames eventNames, String str, Page page, UiElement uiElement, Page page2, String str2, String str3, String str4, String str5, String str6, Map map, Map map2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventNames = lapinMetric.eventName;
        }
        return lapinMetric.copy(eventNames, (i2 & 2) != 0 ? lapinMetric.workflowType : str, (i2 & 4) != 0 ? lapinMetric.pageLoaded : page, (i2 & 8) != 0 ? lapinMetric.uiElement : uiElement, (i2 & 16) != 0 ? lapinMetric.actionSource : page2, (i2 & 32) != 0 ? lapinMetric.type : str2, (i2 & 64) != 0 ? lapinMetric.subtype : str3, (i2 & 128) != 0 ? lapinMetric.description : str4, (i2 & 256) != 0 ? lapinMetric.status : str5, (i2 & 512) != 0 ? lapinMetric.substatus : str6, (i2 & 1024) != 0 ? lapinMetric.extraAttributes : map, (i2 & 2048) != 0 ? lapinMetric.eventMetrics : map2, (i2 & 4096) != 0 ? lapinMetric.success : z2);
    }

    public final LapinMetric addExtraAttribute(EventAttributes attribute, String value) {
        Map mapMapOf;
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (value == null) {
            return this;
        }
        Pair pair = TuplesKt.to(attribute, value);
        Map<EventAttributes, String> map = this.extraAttributes;
        if (map == null || (mapMapOf = MapsKt__MapsKt.plus(map, pair)) == null) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(pair);
        }
        return copy$default(this, null, null, null, null, null, null, null, null, null, null, mapMapOf, null, false, 7167, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventNames getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSubstatus() {
        return this.substatus;
    }

    public final Map<EventAttributes, String> component11() {
        return this.extraAttributes;
    }

    public final Map<EventMetrics, Number> component12() {
        return this.eventMetrics;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Page getPageLoaded() {
        return this.pageLoaded;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UiElement getUiElement() {
        return this.uiElement;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Page getActionSource() {
        return this.actionSource;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubtype() {
        return this.subtype;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final LapinMetric copy(EventNames eventName, String workflowType, Page pageLoaded, UiElement uiElement, Page actionSource, String type, String subtype, String description, String status, String substatus, Map<EventAttributes, String> extraAttributes, Map<EventMetrics, ? extends Number> eventMetrics, boolean success) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new LapinMetric(eventName, workflowType, pageLoaded, uiElement, actionSource, type, subtype, description, status, substatus, extraAttributes, eventMetrics, success);
    }

    public final LapinMetric copyCommonAttributes(LapinMetric other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return copy$default(this, null, null, null, null, null, other.type, other.subtype, other.description, other.status, other.substatus, other.extraAttributes, null, false, 6175, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LapinMetric)) {
            return false;
        }
        LapinMetric lapinMetric = (LapinMetric) other;
        return this.eventName == lapinMetric.eventName && Intrinsics.areEqual(this.workflowType, lapinMetric.workflowType) && Intrinsics.areEqual(this.pageLoaded, lapinMetric.pageLoaded) && Intrinsics.areEqual(this.uiElement, lapinMetric.uiElement) && Intrinsics.areEqual(this.actionSource, lapinMetric.actionSource) && Intrinsics.areEqual(this.type, lapinMetric.type) && Intrinsics.areEqual(this.subtype, lapinMetric.subtype) && Intrinsics.areEqual(this.description, lapinMetric.description) && Intrinsics.areEqual(this.status, lapinMetric.status) && Intrinsics.areEqual(this.substatus, lapinMetric.substatus) && Intrinsics.areEqual(this.extraAttributes, lapinMetric.extraAttributes) && Intrinsics.areEqual(this.eventMetrics, lapinMetric.eventMetrics) && this.success == lapinMetric.success;
    }

    public final Page getActionSource() {
        return this.actionSource;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<EventMetrics, Number> getEventMetrics() {
        return this.eventMetrics;
    }

    public final EventNames getEventName() {
        return this.eventName;
    }

    public final String getExtraAttribute(EventAttributes attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Map<EventAttributes, String> map = this.extraAttributes;
        if (map != null) {
            return map.get(attribute);
        }
        return null;
    }

    public final Map<EventAttributes, String> getExtraAttributes() {
        return this.extraAttributes;
    }

    public final RabbitMetric getMetric() {
        RabbitMetric rabbitMetric = new RabbitMetric(this.eventName);
        Map<EventAttributes, String> map = this.extraAttributes;
        if (map != null) {
            rabbitMetric.addAttributes(map);
        }
        Map<EventMetrics, Number> map2 = this.eventMetrics;
        if (map2 != null) {
            rabbitMetric.addMetrics(map2);
        }
        String str = this.workflowType;
        if (str != null) {
            rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, str);
        }
        Page page = this.pageLoaded;
        if (page != null) {
            rabbitMetric.addAttribute(EventAttributes.PAGE_LOADED, page.getName());
        }
        UiElement uiElement = this.uiElement;
        if (uiElement != null) {
            rabbitMetric.addAttribute(EventAttributes.UI_ELEMENT, uiElement.getName());
        }
        Page page2 = this.actionSource;
        if (page2 != null) {
            rabbitMetric.addAttribute(EventAttributes.ACTION_SOURCE, page2.getName());
        }
        String str2 = this.type;
        if (str2 != null) {
            rabbitMetric.addAttribute(EventAttributes.TYPE, str2);
        }
        String str3 = this.subtype;
        if (str3 != null) {
            rabbitMetric.addAttribute(EventAttributes.SUBTYPE, str3);
        }
        String str4 = this.description;
        if (str4 != null) {
            rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, str4);
        }
        String str5 = this.status;
        if (str5 != null) {
            rabbitMetric.addAttribute(EventAttributes.STATUS, str5);
        }
        String str6 = this.substatus;
        if (str6 != null) {
            rabbitMetric.addAttribute(EventAttributes.SUBSTATUS, str6);
        }
        rabbitMetric.addSuccessMetric(this.success);
        return rabbitMetric;
    }

    public final Page getPageLoaded() {
        return this.pageLoaded;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSubstatus() {
        return this.substatus;
    }

    public final String getSubtype() {
        return this.subtype;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getType() {
        return this.type;
    }

    public final UiElement getUiElement() {
        return this.uiElement;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        String str = this.workflowType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Page page = this.pageLoaded;
        int iHashCode3 = (iHashCode2 + (page == null ? 0 : page.hashCode())) * 31;
        UiElement uiElement = this.uiElement;
        int iHashCode4 = (iHashCode3 + (uiElement == null ? 0 : uiElement.hashCode())) * 31;
        Page page2 = this.actionSource;
        int iHashCode5 = (iHashCode4 + (page2 == null ? 0 : page2.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtype;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.substatus;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<EventAttributes, String> map = this.extraAttributes;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        Map<EventMetrics, Number> map2 = this.eventMetrics;
        return Boolean.hashCode(this.success) + ((iHashCode11 + (map2 != null ? map2.hashCode() : 0)) * 31);
    }

    public String toString() {
        EventNames eventNames = this.eventName;
        String str = this.workflowType;
        Page page = this.pageLoaded;
        UiElement uiElement = this.uiElement;
        Page page2 = this.actionSource;
        String str2 = this.type;
        String str3 = this.subtype;
        String str4 = this.description;
        String str5 = this.status;
        String str6 = this.substatus;
        Map<EventAttributes, String> map = this.extraAttributes;
        Map<EventMetrics, Number> map2 = this.eventMetrics;
        boolean z2 = this.success;
        StringBuilder sb = new StringBuilder("LapinMetric(eventName=");
        sb.append(eventNames);
        sb.append(", workflowType=");
        sb.append(str);
        sb.append(", pageLoaded=");
        sb.append(page);
        sb.append(", uiElement=");
        sb.append(uiElement);
        sb.append(", actionSource=");
        sb.append(page2);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", subtype=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", description=", str4, ", status=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str5, ", substatus=", str6, ", extraAttributes=");
        sb.append(map);
        sb.append(", eventMetrics=");
        sb.append(map2);
        sb.append(", success=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
