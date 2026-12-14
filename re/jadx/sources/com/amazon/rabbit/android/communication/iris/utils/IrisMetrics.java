package com.amazon.rabbit.android.communication.iris.utils;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IrisMetrics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/communication/iris/utils/IrisMetrics;", "", "mobileAnalyticsHelper", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "recordIrisLoadedFromRausEvent", "", "success", "", "recordUseBottomSheetForFeedbackEvent", "recordUseFullscreenForFeedbackEvent", "Companion", "RabbitFeedback-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IrisMetrics {
    public static final String IRIS_STATE_MACHINE_LOADED_FROM_RAUS = "Iris_State_Machine_Loaded_From_Raus";
    public static final String USE_BOTTOM_SHEET_FOR_FEEDBACK = "USE_BOTTOM_SHEET_FOR_FEEDBACK";
    public static final String USE_FULLSCREEN_FOR_FEEDBACK = "USE_FULLSCREEN_FOR_FEEDBACK";
    private final MobileAnalyticsHelper mobileAnalyticsHelper;

    @Inject
    public IrisMetrics(MobileAnalyticsHelper mobileAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mobileAnalyticsHelper, "mobileAnalyticsHelper");
        this.mobileAnalyticsHelper = mobileAnalyticsHelper;
    }

    public final void recordIrisLoadedFromRausEvent(boolean success) {
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.APP_RETRIEVED_ASSET).addAttribute(EventAttributes.DESCRIPTION, IRIS_STATE_MACHINE_LOADED_FROM_RAUS).addMetric(EventMetrics.SUCCESS, (Number) Integer.valueOf(success ? 1 : 0)));
    }

    public final void recordUseBottomSheetForFeedbackEvent() {
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.USER_STARTED_WORKFLOW).addAttribute(EventAttributes.DESCRIPTION, USE_BOTTOM_SHEET_FOR_FEEDBACK));
    }

    public final void recordUseFullscreenForFeedbackEvent() {
        this.mobileAnalyticsHelper.record(new RabbitMetric(EventNames.USER_STARTED_WORKFLOW).addAttribute(EventAttributes.DESCRIPTION, USE_FULLSCREEN_FOR_FEEDBACK));
    }
}
