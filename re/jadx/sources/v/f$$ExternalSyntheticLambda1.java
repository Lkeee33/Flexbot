package v;

import com.amazon.geo.routing.GranTorinoInitializer;
import com.amazon.lastmile.itinerary.models.amazonkey.AmazonKeyDeviceAttributes;
import com.amazon.maps.engagement.widget.PreviewMediaDialog;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.models.VehicleServiceTier;
import com.amazon.rabbit.olsen.ResponseStatus;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class f$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ f$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return f.f();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return GranTorinoInitializer.sensorDataConverter_delegate$lambda$0();
            case 3:
                return AmazonKeyDeviceAttributes._childSerializers$_anonymous_();
            case 4:
                return PreviewMediaDialog.onCreateView$lambda$0();
            case 5:
                return String0_commonMainKt.d2v_link_delegate$lambda$0();
            case 6:
                return VehicleServiceTier._init_$_anonymous_();
            case 7:
                return ResponseStatus._init_$_anonymous_();
            default:
                return ContextualNavigationPointsManager.clearFreeDrivingSafetyCuesLegacy$lambda$0();
        }
    }
}
