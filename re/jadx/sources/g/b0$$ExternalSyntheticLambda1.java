package g;

import com.amazon.lastmile.itinerary.models.UnknownWorkflowConstructData;
import com.amazon.lux.instrumentation.view.LuxLinearLayout;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.models.Location;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.jvm.functions.Function0;
import kotlinx.io.SourcesJvmKt;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class b0$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ b0$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3362b0.e();
            case 1:
                return UnknownWorkflowConstructData._init_$_anonymous_();
            case 2:
                return LuxLinearLayout.luxCollectors_delegate$lambda$0();
            case 3:
                return String0_commonMainKt.d2v_ftux_navi_confirm_button_delegate$lambda$0();
            case 4:
                return Location._childSerializers$_anonymous_();
            case 5:
                return ContextualNavigationPointsManager.drawContextualPointsLegacy$lambda$0$1$0();
            default:
                return Boolean.valueOf(SourcesJvmKt.asInputStream$lambda$2());
        }
    }
}
