package com.amazon.meridian.compose.button;

import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProviderKt;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.bundles.StopBundle;
import com.amazon.rabbit.android.accesspoints.business.coreblelockers.CoreBleManager;
import com.amazon.rabbit.android.executors.RabbitExecutors;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.config.BreachType;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda10 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda10(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                return TextContextMenuProviderKt.LocalTextContextMenuDropdownProvider$lambda$0();
            case 2:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_routePauseTimeProvider_$lambda$0();
            case 3:
                return StopBundle._childSerializers$_anonymous_();
            case 4:
                return Long.valueOf(CoreBleManager._init_$lambda$2());
            case 5:
                return RabbitExecutors.overflowExecutor_delegate$lambda$0();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return String0_commonMainKt.d2v_vin_length_not_match_warning_delegate$lambda$0();
            case 8:
                return BreachType._init_$_anonymous_();
            default:
                return ContextualNavigationPointsManager.drawSafetyCuesLayerOptimized$lambda$0$0$0$0();
        }
    }
}
