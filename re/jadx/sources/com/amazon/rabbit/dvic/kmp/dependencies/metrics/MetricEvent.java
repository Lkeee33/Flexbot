package com.amazon.rabbit.dvic.kmp.dependencies.metrics;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricEvent.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0004\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J?\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/dvic/kmp/dependencies/metrics/MetricEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", MessageBusConstant.ATTRIBUTES, "", "metrics", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getEventName", "()Ljava/lang/String;", "getAttributes", "()Ljava/util/Map;", "getMetrics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dvic-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricEvent {
    public static final String ATTR_ACTION_TYPE = "action_type";
    public static final String ATTR_ADDITIONAL_DATA = "additional_data";
    public static final String ATTR_CAUGHT_EXCEPTION_CLASS = "caught_exception_class";
    public static final String ATTR_CAUGHT_EXCEPTION_MESSAGE = "caught_exception_message";
    public static final String ATTR_DOCUMENT_ID = "document_id";
    public static final String ATTR_ERROR_TYPE = "error_type";
    public static final String ATTR_INSPECTION_TYPE = "action_source";
    public static final String ATTR_PHOTO_TYPE = "photo_type";
    public static final String ATTR_REASON_CODE = "reason_code";
    public static final String ATTR_SESSION_ID = "session_id";
    public static final String ATTR_STATUS = "status";
    public static final String ATTR_UI_ELEMENT = "ui_element";
    public static final String ATTR_UI_FEATURE_TYPE = "ui_feature_type";
    public static final String ATTR_VIN = "vehicle_id_number";
    public static final String ATTR_WORKFLOW_TYPE = "workflow_type";
    public static final String EVENT_USER_COMPLETED_WORKFLOW = "user_completed_workflow";
    public static final String EVENT_USER_INTERACTED_WITH_FEATURE = "user_interactedwith_feature";
    public static final String EVENT_USER_STARTED_WORKFLOW = "user_started_workflow";
    public static final String EVENT_USER_TAPPED_UI_ELEMENT = "user_tapped_ui_element";
    public static final String EVENT_USER_UPDATED_WORKFLOW = "user_updated_workflow";
    public static final String METRIC_ADDED_COUNT = "added_count";
    public static final String METRIC_DURATION = "duration";
    public static final String METRIC_FILE_SIZE_BYTES = "file_size_bytes";
    public static final String METRIC_ITEM_COUNT = "item_count";
    public static final String METRIC_REMOVED_COUNT = "removed_count";
    public static final String METRIC_RETRY_COUNT = "retry_count";
    public static final String METRIC_SCANNED_COUNT = "scanned_count";
    public static final String METRIC_SELECTED_COUNT = "selected_count";
    public static final String METRIC_STOP_COUNT = "stop_count";
    public static final String METRIC_SUCCESS = "success";
    private final Map<String, String> attributes;
    private final String eventName;
    private final Map<String, Number> metrics;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public MetricEvent(String eventName, Map<String, String> attributes, Map<String, ? extends Number> metrics) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.eventName = eventName;
        this.attributes = attributes;
        this.metrics = metrics;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricEvent copy$default(MetricEvent metricEvent, String str, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metricEvent.eventName;
        }
        if ((i2 & 2) != 0) {
            map = metricEvent.attributes;
        }
        if ((i2 & 4) != 0) {
            map2 = metricEvent.metrics;
        }
        return metricEvent.copy(str, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, String> component2() {
        return this.attributes;
    }

    public final Map<String, Number> component3() {
        return this.metrics;
    }

    public final MetricEvent copy(String eventName, Map<String, String> attributes, Map<String, ? extends Number> metrics) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        return new MetricEvent(eventName, attributes, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricEvent)) {
            return false;
        }
        MetricEvent metricEvent = (MetricEvent) other;
        return Intrinsics.areEqual(this.eventName, metricEvent.eventName) && Intrinsics.areEqual(this.attributes, metricEvent.attributes) && Intrinsics.areEqual(this.metrics, metricEvent.metrics);
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, Number> getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        return this.metrics.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.attributes, this.eventName.hashCode() * 31, 31);
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.metrics, NativeModuleInitializer$$ExternalSyntheticLambda54.m("MetricEvent(eventName=", this.eventName, ", attributes=", ", metrics=", this.attributes));
    }
}
