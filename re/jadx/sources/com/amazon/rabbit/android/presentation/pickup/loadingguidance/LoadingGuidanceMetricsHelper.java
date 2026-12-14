package com.amazon.rabbit.android.presentation.pickup.loadingguidance;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingGuidanceMetricsHelper.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0017\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/loadingguidance/LoadingGuidanceMetricsHelper;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordUserStartedWorkflowMetric", "", "recordWorkflowUpdatedMetric", "methodType", "", "recordSwipeToFinish", "recordReverseLoadOrder", "recordHandleWithCare", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class LoadingGuidanceMetricsHelper {
    public static final String HANDLE_WITH_CARE_CLICKED = "HANDLE_WITH_CARE_CLICKED";
    public static final String LOADING_GUIDANCE = "LOADING_GUIDANCE";
    public static final String REVERSE_LOAD_ORDER = "REVERSE_LOAD_ORDER";
    public static final String SWIPE_TO_FINISH = "SWIPE_TO_FINISH";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;
    public static final int $stable = 8;

    @Inject
    public LoadingGuidanceMetricsHelper(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordHandleWithCare() {
        recordWorkflowUpdatedMetric(HANDLE_WITH_CARE_CLICKED);
    }

    public final void recordReverseLoadOrder() {
        recordWorkflowUpdatedMetric(REVERSE_LOAD_ORDER);
    }

    public final void recordSwipeToFinish() {
        recordWorkflowUpdatedMetric(SWIPE_TO_FINISH);
    }

    public void recordUserStartedWorkflowMetric() {
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_STARTED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, LOADING_GUIDANCE);
        mobileAnalyticsHelper.record(rabbitMetric);
    }

    public void recordWorkflowUpdatedMetric(String methodType) {
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        MobileAnalyticsHelper mobileAnalyticsHelper = this.mobileAnalyticsHelper;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.USER_UPDATED_WORKFLOW);
        rabbitMetric.addAttribute(EventAttributes.WORKFLOW_TYPE, LOADING_GUIDANCE);
        rabbitMetric.addAttribute(EventAttributes.METHOD_TYPE, methodType);
        mobileAnalyticsHelper.record(rabbitMetric);
    }
}
