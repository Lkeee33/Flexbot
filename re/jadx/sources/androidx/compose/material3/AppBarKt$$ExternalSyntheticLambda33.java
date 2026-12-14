package androidx.compose.material3;

import androidx.compose.material.DefaultElevationOverlay;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneTrafficLightNotification;
import com.amazon.geospatial.itinerary.model.SubstopType;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcementType;
import com.amazon.mobile.attestation.AttestationManagerInternal;
import com.amazon.rabbit.android.business.routeassignment.GroceryRouteAutoAssignRequirement;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionRouter;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda33 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda33(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return DefaultTwoRowsTopAppBarOverride.INSTANCE;
            case 1:
                return DefaultElevationOverlay.INSTANCE;
            case 2:
                return AtStopNetradyneTrafficLightNotification._childSerializers$_anonymous_$0();
            case 3:
                return SubstopType._init_$_anonymous_();
            case 4:
                return RoutePauseEnforcementType._init_$_anonymous_();
            case 5:
                return Boolean.valueOf(AttestationManagerInternal._init_$lambda$3());
            case 6:
                return GroceryRouteAutoAssignRequirement.launchRequirementFetchActivity$lambda$0();
            case 7:
                return SubstopSelectionRouter.onAttach$lambda$2();
            default:
                return String0_commonMainKt.AVI_modal_add_your_issues_btn_delegate$lambda$0();
        }
    }
}
