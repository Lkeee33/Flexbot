package androidx.compose.material3;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopNetradyneSpeedingNotification;
import com.amazon.geospatial.itinerary.model.Substop;
import com.amazon.lastmile.incidentreport.models.SubmitDriverSafetyIncidentV1Request;
import com.amazon.lastmile.routepause.models.RoutePauseEnforcement;
import com.amazon.mobile.attestation.AttestationManagerInternal;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class ShapesKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ShapesKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ShapesKt.LocalShapes$lambda$0();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodGetSplitInfoTokenValid$lambda$34());
            case 2:
                return AtStopNetradyneSpeedingNotification._childSerializers$_anonymous_$0();
            case 3:
                return Substop._childSerializers$_anonymous_$1();
            case 4:
                return SubmitDriverSafetyIncidentV1Request._childSerializers$_anonymous_$4();
            case 5:
                return RoutePauseEnforcement._childSerializers$_anonymous_$1();
            case 6:
                return AttestationManagerInternal._init_$lambda$1();
            case 7:
                return Unit.INSTANCE;
            default:
                return String0_commonMainKt.recertify_offline_delegate$lambda$0();
        }
    }
}
