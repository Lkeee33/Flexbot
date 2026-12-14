package androidx.compose.material3;

import androidx.compose.foundation.text.KeyboardActionScope;
import app.cash.sqldelight.db.SqlCursor;
import com.amazon.geo.routingv2.elcamino.onroadevents.OnRoadEventsManagerImpl;
import com.amazon.geo.routingv2.elcamino.onroadevents.listeners.OnRoadSpeedLimitListenerContainer;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.squareup.workflow1.WorkflowAction;
import com.withpersona.sdk2.inquiry.permissions.PermissionRequestWorkflow;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SearchBarDefaults$$ExternalSyntheticLambda2(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return SearchBarDefaults.InputField$lambda$42$lambda$41((Function1) this.f$0, (String) this.f$1, (KeyboardActionScope) obj);
            case 1:
                return Boolean.valueOf(OnRoadEventsManagerImpl.compactSpeedLimitListeners$lambda$0((Ref$IntRef) this.f$0, (OnRoadEventsManagerImpl) this.f$1, (OnRoadSpeedLimitListenerContainer) obj));
            case 2:
                return ItineraryQueries.getStop$lambda$0((Function9) this.f$0, (ItineraryQueries) this.f$1, (SqlCursor) obj);
            default:
                return PermissionRequestWorkflow.render$lambda$20$lambda$19((PermissionRequestWorkflow) this.f$0, (PermissionRequestWorkflow.Props) this.f$1, (WorkflowAction.Updater) obj);
        }
    }
}
