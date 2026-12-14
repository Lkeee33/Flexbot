package i;

import com.amazon.geo.routingv2.listeners.LaneGuidanceListenerImpl;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.issuecenter.view.viewmodel.IssueCenterViewModel;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class N$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ N$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return N.a();
            case 1:
                return LaneGuidanceListenerImpl.removeLaneGuidanceListener$lambda$0();
            case 2:
                return ConcurrentHashMap.newKeySet();
            case 3:
                return MediaAnnotationController.setupShapeButtons$lambda$0();
            case 4:
                return Unit.INSTANCE;
            case 5:
                return String0_commonMainKt.dot_no_certify_issues_text_delegate$lambda$0();
            case 6:
                return IssueCenterViewModel.isChatWithSupportEnabled$lambda$0();
            case 7:
                return ContextualNavigationPointsManagerV3.getIconLayerId$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Auth.Oauth._childSerializers$_anonymous_$2();
        }
    }
}
