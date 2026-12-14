package v;

import androidx.compose.material.ScaffoldKt;
import androidx.compose.material3.DatePickerKt;
import app.cash.molecule.AndroidUiDispatcher;
import com.amazon.lastmile.criticalnotifications.models.CriticalNotification;
import com.amazon.lastmile.itinerary.models.bundles.PackageBundle;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.EnforcementSeverity;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class i$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ i$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return i.a();
            case 1:
                return ScaffoldKt.LocalFabPlacement$lambda$0();
            case 2:
                return DatePickerKt.DatePickerContent$lambda$25$lambda$24();
            case 3:
                return AndroidUiDispatcher.Main_delegate$lambda$0();
            case 4:
                return CriticalNotification._childSerializers$_anonymous_();
            case 5:
                return PackageBundle._childSerializers$_anonymous_();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return String0_commonMainKt.d2v_vin_hint_delegate$lambda$0();
            case 8:
                return Long.valueOf(System.nanoTime());
            case 9:
                return EnforcementSeverity._childSerializers$_anonymous_();
            default:
                return ContextualNavigationPointsManager.getIconSourceId$lambda$0();
        }
    }
}
