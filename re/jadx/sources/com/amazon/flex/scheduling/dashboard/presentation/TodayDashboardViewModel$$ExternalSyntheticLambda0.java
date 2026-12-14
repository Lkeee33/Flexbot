package com.amazon.flex.scheduling.dashboard.presentation;

import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.onroad.core.presentation.renderablelistrendering.CheckBoxRowViewHolder;
import com.amazon.rabbit.onroad.workflow.StopExecutionConsolidateAndSaveUpdatesWorkflowV4;
import com.amazon.rabbit.routeassignment.presentation.dsplite.contactdsp.DSPLiteContactDSPInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class TodayDashboardViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ TodayDashboardViewModel$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return TodayDashboardViewModel.mediator$lambda$0((MobileAnalyticsHelper) obj2, (RabbitMetric) obj);
            case 1:
                return CheckBoxRowViewHolder.checkEvents$lambda$0((CheckBoxRowViewHolder) obj2, (Unit) obj);
            case 2:
                return StopExecutionConsolidateAndSaveUpdatesWorkflowV4.SetPendingFulfillmentsFilterInput.before$lambda$0((StopExecutionConsolidateAndSaveUpdatesWorkflowV4.SetPendingFulfillmentsFilterInput) obj2, (JsonObjectBuilder) obj);
            default:
                return DSPLiteContactDSPInteractor.checkForNewRoute$lambda$0((DSPLiteContactDSPInteractor) obj2, ((Boolean) obj).booleanValue());
        }
    }
}
