package a;

import androidx.camera.core.CameraState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import androidx.fragment.app.FragmentActivity;
import app.cash.sqldelight.db.SqlCursor;
import com.amazon.flex.scheduling.offers.offerdetails.presentation.FSODetailFragment;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.omwbuseyservice.ScheduledAssignment;
import com.mrousavy.camera.core.CameraSession;
import com.mrousavy.camera.core.CameraSession_ConfigurationKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x$$ExternalSyntheticLambda86 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ x$$ExternalSyntheticLambda86(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return C0762x.a((x$$ExternalSyntheticLambda25) this.f$0, (C0762x) this.f$1, (SqlCursor) obj);
            case 1:
                return TextFieldSelectionManager_androidKt.textFieldMagnifier$lambda$0$4$0((Density) this.f$0, (MutableState) this.f$1, (Function0) obj);
            case 2:
                return FSODetailFragment.observeOfferReplacementAction$lambda$0$1((FSODetailFragment) this.f$0, (FragmentActivity) this.f$1, (ScheduledAssignment) obj);
            case 3:
                return ItineraryQueries.getStopPositions$lambda$0((Function2) this.f$0, (ItineraryQueries) this.f$1, (SqlCursor) obj);
            default:
                return CameraSession_ConfigurationKt.configureCamera$lambda$1((Ref$BooleanRef) this.f$0, (CameraSession) this.f$1, (CameraState) obj);
        }
    }
}
