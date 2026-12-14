package b;

import com.amazon.lastmile.itinerary.models.StagingArea;
import com.amazon.rabbit.dvic.kmp.impl.resources.Plurals0_commonMainKt;
import com.amazon.rabbit.widgets.homescreen.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.AmbiguousDestinationManagerV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class O$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ O$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return O.f();
            case 1:
                return StagingArea._childSerializers$_anonymous_();
            case 2:
                return Plurals0_commonMainKt.vehicle_inspection_checklist_issues_delegate$lambda$0();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return String0_commonMainKt.settings_delegate$lambda$0();
            default:
                return AmbiguousDestinationManagerV3.clearAmbiguousRouteDestination$lambda$0();
        }
    }
}
