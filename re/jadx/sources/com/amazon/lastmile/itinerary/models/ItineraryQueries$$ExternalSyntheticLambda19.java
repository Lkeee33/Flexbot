package com.amazon.lastmile.itinerary.models;

import com.amazon.flex.scheduling.dashboard.domain.TodayDashboardMediator;
import com.amazon.lastmile.mobile.workflow.WorkflowComposableKt;
import com.amazon.rabbit.android.communication.iris.media.capturemedia.TakePhotoTaskInteractor;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.geostudio.diagnostics.GeoStudioContextLog;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ItineraryQueries$$ExternalSyntheticLambda19 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ItineraryQueries$$ExternalSyntheticLambda19(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ItineraryQueries.clearFulfillments$lambda$0((Function1) obj);
            case 1:
                return TodayDashboardMediator._init_$lambda$0((RabbitMetric) obj);
            case 2:
                return Integer.valueOf(WorkflowComposableKt.WorkflowComposable$lambda$7$0$0(((Integer) obj).intValue()));
            case 3:
                return TakePhotoTaskInteractor.resume$lambda$0((Throwable) obj);
            case 4:
                return GeoStudioContextLog.queryParams$lambda$1((Map.Entry) obj);
            default:
                return DocumentWorkflow.render$lambda$34$lambda$32((WorkflowAction.Updater) obj);
        }
    }
}
