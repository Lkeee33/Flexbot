package v;

import com.amazon.lastmile.itinerary.models.bundles.SubstopBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.config.PpsConfig;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import com.amplifyframework.core.configuration.AmplifyOutputsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class m$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ m$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return m.a();
            case 1:
                return SubstopBundle._childSerializers$_anonymous_();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return String0_commonMainKt.d2v_vin_special_char_warning_delegate$lambda$0();
            case 4:
                return PpsConfig._childSerializers$_anonymous_();
            case 5:
                return ContextualNavigationPointsManager.drawSafetyCuesLayerOptimized$lambda$0$0$1$0();
            default:
                return AmplifyOutputsData.Auth.Oauth.ResponseType._init_$_anonymous_();
        }
    }
}
