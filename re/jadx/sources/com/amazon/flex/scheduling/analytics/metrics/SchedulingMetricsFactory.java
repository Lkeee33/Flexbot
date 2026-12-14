package com.amazon.flex.scheduling.analytics.metrics;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import java.util.UUID;
import kotlin.Metadata;

/* JADX INFO: compiled from: SchedulingMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0004\b\u0003\u0010\u00042\u00020\u0005J-\u0010\u0006\u001a\u00028\u00032\u0006\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00032\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ'\u0010\u0010\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00028\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0014J+\u0010\u0015\u001a\u00028\u00032\u0006\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0002\u0010\u0017J\u0015\u0010\u0018\u001a\u00028\u00032\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0019\u001a\u00028\u00032\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u001a\u001a\u00028\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&¢\u0006\u0002\u0010\u001dJ!\u0010\u001e\u001a\u00028\u00032\u0006\u0010\u001f\u001a\u00028\u00002\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010!J!\u0010\"\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u00012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010!J\u001d\u0010#\u001a\u00028\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH&¢\u0006\u0002\u0010&J\u0015\u0010'\u001a\u00028\u00032\u0006\u0010(\u001a\u00020)H&¢\u0006\u0002\u0010*¨\u0006+À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/analytics/metrics/SchedulingMetricsFactory;", "Element", JsonDocumentFields.ACTION, ExifInterface.TAG_MODEL, "Metric", "", "makeAppRenderedUIElementMetric", "element", "action", "status", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "makeAppDisplayedDialogMetric", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;)Ljava/lang/Object;", "makeUserPerformedActionOnModelMetric", "model", "success", "", "(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;", "makeUserTappedUIElementMetric", "dataType", "(Ljava/lang/Object;Ljava/lang/String;Z)Ljava/lang/Object;", "makePrimaryDialogAcknowledgementMetric", "makeSecondaryPrimaryDialogAcknowledgementMetric", "makeAppDownloadedDataMetric", "count", "", "(I)Ljava/lang/Object;", "makeUserRefreshedDataMetric", "actionType", "data", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "makeActionCompletedMetric", "makeAppHasInvalidDataMetric", "clazz", MetricsConstants.DESCRIPTION, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "makeLoadedUIFeatureMetric", "feature", "Lcom/amazon/flex/scheduling/analytics/metrics/UIFeatureType;", "(Lcom/amazon/flex/scheduling/analytics/metrics/UIFeatureType;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface SchedulingMetricsFactory<Element, Action, Model, Metric> {

    /* JADX INFO: compiled from: SchedulingMetricsFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object makeActionCompletedMetric$default(SchedulingMetricsFactory schedulingMetricsFactory, Object obj, String str, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeActionCompletedMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return schedulingMetricsFactory.makeActionCompletedMetric(obj, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object makeAppRenderedUIElementMetric$default(SchedulingMetricsFactory schedulingMetricsFactory, Object obj, Object obj2, String str, int i2, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeAppRenderedUIElementMetric");
        }
        if ((i2 & 2) != 0) {
            obj2 = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        return schedulingMetricsFactory.makeAppRenderedUIElementMetric(obj, obj2, str);
    }

    static /* synthetic */ Object makeUserPerformedActionOnModelMetric$default(SchedulingMetricsFactory schedulingMetricsFactory, Object obj, Object obj2, boolean z2, int i2, Object obj3) {
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeUserPerformedActionOnModelMetric");
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        return schedulingMetricsFactory.makeUserPerformedActionOnModelMetric(obj, obj2, z2);
    }

    static /* synthetic */ Object makeUserRefreshedDataMetric$default(SchedulingMetricsFactory schedulingMetricsFactory, Object obj, String str, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeUserRefreshedDataMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return schedulingMetricsFactory.makeUserRefreshedDataMetric(obj, str);
    }

    static /* synthetic */ Object makeUserTappedUIElementMetric$default(SchedulingMetricsFactory schedulingMetricsFactory, Object obj, String str, boolean z2, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeUserTappedUIElementMetric");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        return schedulingMetricsFactory.makeUserTappedUIElementMetric(obj, str, z2);
    }

    Metric makeActionCompletedMetric(Action action, String status);

    Metric makeAppDisplayedDialogMetric(UUID uuid);

    Metric makeAppDownloadedDataMetric(int count);

    Metric makeAppHasInvalidDataMetric(String clazz, String description);

    Metric makeAppRenderedUIElementMetric(Element element, Action action, String status);

    Metric makeLoadedUIFeatureMetric(UIFeatureType feature);

    Metric makePrimaryDialogAcknowledgementMetric(UUID uuid);

    Metric makeSecondaryPrimaryDialogAcknowledgementMetric(UUID uuid);

    Metric makeUserPerformedActionOnModelMetric(Action action, Model model, boolean success);

    Metric makeUserRefreshedDataMetric(Element actionType, String data);

    Metric makeUserTappedUIElementMetric(Element element, String dataType, boolean success);
}
