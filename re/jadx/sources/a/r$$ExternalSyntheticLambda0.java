package a;

import android.view.View;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.driversafety.enforcement.manager.EnforcementManager;
import com.amazon.driversafety.enforcement.manager.ParkingAlertLifeCycleState;
import com.amazon.flex.scheduling.network.service.calls.RejectSchedulingOfferServiceCall;
import com.amazon.lastmile.mobile.workflow.migration.JsonObjectBuilder;
import com.amazon.maps.engagement.model.places.BusinessHoursSet;
import com.amazon.maps.engagement.widget.BusinessHoursWidget;
import com.amazon.rabbit.android.presentation.offers.OffersExperienceCardsUXActivity;
import com.amazon.rabbit.android.presentation.scan.CubeOutScanFragment;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ r$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return r.a((r) obj2, (SqlPreparedStatement) obj);
            case 1:
                return EnforcementManager.parkingAlertLifeCycleObserver$lambda$0((EnforcementManager) obj2, (ParkingAlertLifeCycleState) obj);
            case 2:
                return RejectSchedulingOfferServiceCall.execute$lambda$0$0((Ref$ObjectRef) obj2, ((Boolean) obj).booleanValue());
            case 3:
                return BusinessHoursWidget.showBusinessHoursDialog$lambda$0((BusinessHoursWidget) obj2, (BusinessHoursSet) obj);
            case 4:
                return OffersExperienceCardsUXActivity.setupObservers$lambda$2$0((OffersExperienceCardsUXActivity) obj2, ((Boolean) obj).booleanValue());
            case 5:
                return CubeOutScanFragment.setupViews$lambda$1((CubeOutScanFragment) obj2, (View) obj);
            default:
                return StopExecutionWorkflowV6Enhanced.UpsertStatusReasonMap.before$lambda$0$0$0((StopExecutionWorkflowV6Enhanced.UpsertStatusReasonMap) obj2, (JsonObjectBuilder) obj);
        }
    }
}
