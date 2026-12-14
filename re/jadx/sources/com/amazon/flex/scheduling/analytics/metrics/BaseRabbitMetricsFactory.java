package com.amazon.flex.scheduling.analytics.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazonaws.auth.policy.internal.JsonDocumentFields;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseRabbitMetricsFactory.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 8)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00018\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J%\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0015J'\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00028\u00002\b\u0010 \u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00012\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010!J\u0018\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0016J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H\u0016¨\u0006)"}, d2 = {"Lcom/amazon/flex/scheduling/analytics/metrics/BaseRabbitMetricsFactory;", "Element", JsonDocumentFields.ACTION, ExifInterface.TAG_MODEL, "Lcom/amazon/flex/scheduling/analytics/metrics/RabbitMetricsFactory;", "<init>", "()V", "makeAppRenderedUIElementMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "element", "action", "status", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "makeAppDisplayedDialogMetric", "uuid", "Ljava/util/UUID;", "makeUserPerformedActionOnModelMetric", "model", "success", "", "(Ljava/lang/Object;Ljava/lang/Object;Z)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "makeUserTappedUIElementMetric", "dataType", "(Ljava/lang/Object;Ljava/lang/String;Z)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "makePrimaryDialogAcknowledgementMetric", "makeSecondaryPrimaryDialogAcknowledgementMetric", "makeAppDownloadedDataMetric", "count", "", "makeUserRefreshedDataMetric", "actionType", "data", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "makeActionCompletedMetric", "makeAppHasInvalidDataMetric", "clazz", MetricsConstants.DESCRIPTION, "makeLoadedUIFeatureMetric", "feature", "Lcom/amazon/flex/scheduling/analytics/metrics/UIFeatureType;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseRabbitMetricsFactory<Element, Action, Model> implements RabbitMetricsFactory<Element, Action, Model> {
    public static final int $stable = 0;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeActionCompletedMetric(Action action, String status) {
        Intrinsics.checkNotNullParameter("makeActionCompletedMetric not implemented", "message");
        throw new NotImplementedError("makeActionCompletedMetric not implemented");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeAppDisplayedDialogMetric(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter("makeAppDisplayedDialogMetric not implemented.", "message");
        throw new NotImplementedError("makeAppDisplayedDialogMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeAppDownloadedDataMetric(int count) {
        Intrinsics.checkNotNullParameter("makeAppDownloadedDataMetric not implemented.", "message");
        throw new NotImplementedError("makeAppDownloadedDataMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeAppHasInvalidDataMetric(String clazz, String description) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter("makeAppHasInvalidDataMetric not implemented", "message");
        throw new NotImplementedError("makeAppHasInvalidDataMetric not implemented");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeAppRenderedUIElementMetric(Element element, Action action, String status) {
        Intrinsics.checkNotNullParameter("makeAppRenderedUIElementMetric not implemented.", "message");
        throw new NotImplementedError("makeAppRenderedUIElementMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeLoadedUIFeatureMetric(UIFeatureType feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter("makeLoadedUIFeatureMetric not implemented", "message");
        throw new NotImplementedError("makeLoadedUIFeatureMetric not implemented");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makePrimaryDialogAcknowledgementMetric(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter("makePrimaryDialogAcknowledgementMetric not implemented.", "message");
        throw new NotImplementedError("makePrimaryDialogAcknowledgementMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeSecondaryPrimaryDialogAcknowledgementMetric(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter("makeSecondaryPrimaryDialogAcknowledgementMetric not implemented.", "message");
        throw new NotImplementedError("makeSecondaryPrimaryDialogAcknowledgementMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeUserPerformedActionOnModelMetric(Action action, Model model, boolean success) {
        Intrinsics.checkNotNullParameter("makeUserPerformedActionOnModelMetric not implemented.", "message");
        throw new NotImplementedError("makeUserPerformedActionOnModelMetric not implemented.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeUserRefreshedDataMetric(Element actionType, String data) {
        Intrinsics.checkNotNullParameter("makeUserRefreshedOffersMetric not implemented", "message");
        throw new NotImplementedError("makeUserRefreshedOffersMetric not implemented");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.flex.scheduling.analytics.metrics.SchedulingMetricsFactory
    public RabbitMetric makeUserTappedUIElementMetric(Element element, String dataType, boolean success) {
        Intrinsics.checkNotNullParameter("makeUserTappedUIElementMetric not implemented.", "message");
        throw new NotImplementedError("makeUserTappedUIElementMetric not implemented.");
    }
}
