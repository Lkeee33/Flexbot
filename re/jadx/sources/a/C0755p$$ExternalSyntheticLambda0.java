package a;

import androidx.compose.foundation.lazy.LazyListScope;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.amazon.flex.scheduling.data.offer.ReserveNowModel;
import com.amazon.flex.scheduling.network.service.calls.GetOffersForProviderServiceCall;
import com.amazon.rabbit.android.presentation.offers.OffersExperienceCardsUXActivity;
import com.amazon.rabbit.issuecenter.view.screens.BlocksScreen;
import com.amazon.rabbit.onroad.workflow.StopExecutionWorkflowV6Enhanced;
import com.withpersona.sdk2.camera.camera2.Camera2ManagerFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: a.p$$ExternalSyntheticLambda0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0755p$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ C0755p$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i2) {
            case 0:
                return C0754p.a((C0754p) obj2, (SqlPreparedStatement) obj);
            case 1:
                return GetOffersForProviderServiceCall.execute$lambda$0$0((Ref$ObjectRef) obj2, (ReserveNowModel) obj);
            case 2:
                return OffersExperienceCardsUXActivity.setupObservers$lambda$4$0((OffersExperienceCardsUXActivity) obj2, ((Boolean) obj).booleanValue());
            case 3:
                return BlocksScreen.Content$lambda$0$0$0((BlocksScreen) obj2, (LazyListScope) obj);
            case 4:
                return StopExecutionWorkflowV6Enhanced.UpdatedInMemoryFulfillments.after$lambda$0(obj2, obj);
            default:
                return Camera2ManagerFactory.lambda$4$lambda$3((Camera2ManagerFactory) obj2, (String) obj);
        }
    }
}
