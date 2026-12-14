package a;

import androidx.compose.foundation.lazy.LazyListIntervalContent;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.flex.scheduling.network.service.ServiceCallResult;
import com.amazon.flex.scheduling.network.service.calls.AcceptWorkOfferServiceCall;
import com.amazon.flex.scheduling.offers.utils.OneTimeEvent;
import com.amazon.lastmile.mobile.workflow.migration.JsonArrayBuilder;
import com.amazon.rabbit.android.app.platform.RabbitScopesManager;
import com.amazon.rabbit.android.presentation.offers.OffersExperienceCardsUXActivity;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import software.amazon.app.platform.scope.Scope;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ l$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return C0747l.a((C0747l) this.f$0, (SqlPreparedStatement) obj);
            case 1:
                return LazyListIntervalContent.item$lambda$1(this.f$0, ((Integer) obj).intValue());
            case 2:
                return Boolean.valueOf(((Collection) this.f$0).contains(obj));
            case 3:
                return AcceptWorkOfferServiceCall.execute$lambda$0$0((Ref$ObjectRef) this.f$0, (ServiceCallResult) obj);
            case 4:
                return RabbitScopesManager.onOnDuty$lambda$3((Scope) this.f$0, (Scope.Builder) obj);
            case 5:
                return OffersExperienceCardsUXActivity.setupObservers$lambda$3((OffersExperienceCardsUXActivity) this.f$0, (OneTimeEvent) obj);
            default:
                return StopExecutionWorkflowV6Enhanced.SetPrepareToInProgressFilterInput.before$lambda$0$0((StopExecutionWorkflowV6Enhanced.SetPrepareToInProgressFilterInput) this.f$0, (JsonArrayBuilder) obj);
        }
    }
}
