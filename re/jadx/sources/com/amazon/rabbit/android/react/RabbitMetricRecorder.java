package com.amazon.rabbit.android.react;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitMetricRecorder.kt */
/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bJ\f\u0010\u000e\u001a\u00020\u0007*\u00020\u000fH\u0002J\u001c\u0010\u0010\u001a\u00020\u0007*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u001c\u0010\u0013\u001a\u00020\u0007*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/react/RabbitMetricRecorder;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "record", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "metrics", "", "", MessageBusConstant.ATTRIBUTES, "tagEmitter", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "applyAttribute", "key", "value", "applyMetric", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitMetricRecorder {

    @Deprecated
    public static final String SDK_REACT_NATIVE = "REACT_NATIVE";
    private final IRabbitEventClient eventClient;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RabbitMetricRecorder.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/react/RabbitMetricRecorder$Companion;", "", "<init>", "()V", "SDK_REACT_NATIVE", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RabbitMetricRecorder(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    private final void applyAttribute(RabbitMetric rabbitMetric, String str, String str2) {
        rabbitMetric.addAttribute(EventAttributes.valueOf(str), str2);
    }

    private final void applyMetric(RabbitMetric rabbitMetric, String str, Number number) {
        rabbitMetric.addMetric(EventMetrics.valueOf(str), (Number) Double.valueOf(number.doubleValue()));
    }

    private final void tagEmitter(RabbitMetric rabbitMetric) {
        rabbitMetric.addAttribute(EventAttributes.SDK, SDK_REACT_NATIVE);
    }

    public final void record(String eventName, Map<String, ? extends Number> metrics, Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IRabbitEvent iRabbitEventCreate = this.eventClient.create(EventNames.valueOf(eventName));
        Intrinsics.checkNotNull(iRabbitEventCreate, "null cannot be cast to non-null type com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric");
        RabbitMetric rabbitMetric = (RabbitMetric) iRabbitEventCreate;
        tagEmitter(rabbitMetric);
        if (attributes != null) {
            for (Map.Entry<String, String> entry : attributes.entrySet()) {
                applyAttribute(rabbitMetric, entry.getKey(), entry.getValue());
            }
        }
        if (metrics != null) {
            for (Map.Entry<String, ? extends Number> entry2 : metrics.entrySet()) {
                applyMetric(rabbitMetric, entry2.getKey(), entry2.getValue());
            }
        }
        this.eventClient.record(rabbitMetric);
    }
}
