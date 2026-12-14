package com.amazon.geo.mapsv2.metrics;

import com.amazon.bivis.middleware.ble.BatteryOptimizationMonitorImpl;
import com.amazon.geo.mapsv2.metrics.rendering.RenderingMetricTracker;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.rabbit.androidPokedexLibrary.model.LearningPortalArticleDetails;
import com.amazon.rabbit.androidPokedexLibrary.statemachine.learningPortalHome.adapter.LearningPortalPersonalizedRecyclerViewAdapter;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapLibreMapViewEventListener$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapLibreMapViewEventListener$$ExternalSyntheticLambda7(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return MapLibreMapViewEventListener._init_$lambda$2((MapLibreMapViewEventListener) obj2, (RenderingMetricTracker.AggregatedRenderingMetrics) obj);
            case 1:
                return BatteryOptimizationMonitorImpl.start$lambda$0$0$0((BatteryOptimizationMonitorImpl) obj2, (Throwable) obj);
            case 2:
                return Boolean.valueOf(((Set) obj2).contains((String) obj));
            case 3:
                return LearningPortalPersonalizedRecyclerViewAdapter.setupDefaultContentRecyclerView$lambda$0((LearningPortalPersonalizedRecyclerViewAdapter) obj2, (LearningPortalArticleDetails) obj);
            case 4:
                return StopExecutionWorkflowV6Enhanced.PrepareInputForViewSummary.before$lambda$0((StopExecutionWorkflowV6Enhanced.PrepareInputForViewSummary) obj2, (JsonObjectBuilder) obj);
            default:
                return DocumentStepStateManager.componentNamesToActions$lambda$39((DocumentStepStateManager) obj2, (UiComponent) obj);
        }
    }
}
