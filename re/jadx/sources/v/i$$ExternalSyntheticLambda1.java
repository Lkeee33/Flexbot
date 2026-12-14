package v;

import androidx.compose.material.RippleKt;
import com.amazon.driversafety.rabbit.enforcement.storage.enforcements.InMemoryStorage;
import com.amazon.lastmile.criticalnotifications.PresentationState;
import com.amazon.lastmile.itinerary.models.bundles.ItineraryBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.Enforcement;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class i$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ i$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return i.b();
            case 1:
                return RippleKt.LocalRippleConfiguration$lambda$0();
            case 2:
                return InMemoryStorage.enforcements_delegate$lambda$0();
            case 3:
                return PresentationState._init_$_anonymous_();
            case 4:
                return ItineraryBundle._childSerializers$_anonymous_$0();
            case 5:
                return String0_commonMainKt.AVI_button_yes_delegate$lambda$0();
            case 6:
                return Enforcement._childSerializers$_anonymous_();
            default:
                return ContextualNavigationPointsManager.getIconLayerId$lambda$0();
        }
    }
}
