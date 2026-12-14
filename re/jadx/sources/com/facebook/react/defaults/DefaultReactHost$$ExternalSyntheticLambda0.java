package com.facebook.react.defaults;

import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.rabbit.android.presentation.scan.spoo.SpooVerifyInteractor;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.document.DocumentWorkflow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class DefaultReactHost$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DefaultReactHost$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DefaultReactHost.getDefaultReactHost$lambda$0((Exception) obj);
            case 1:
                return ItineraryQueries.clearStops$lambda$0((Function1) obj);
            case 2:
                return SpooVerifyInteractor.recordSpooWorkflowFinishMetric$lambda$0((String) obj);
            default:
                return DocumentWorkflow.onEvent$lambda$38((WorkflowAction.Updater) obj);
        }
    }
}
