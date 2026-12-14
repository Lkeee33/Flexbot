package g;

import androidx.compose.material.internal.ExposedDropdownMenuPopup_androidKt;
import androidx.compose.material3.SearchBarDefaults;
import com.amazon.lastmile.itinerary.models.itemquestions.PackageVerificationSource;
import com.amazon.majixplatform.featureflag.TripSafetyViewConfigHelper;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.issuecenter.view.screens.SummaryScreen;
import com.amazon.safeguard.enforcement.config.SafetyEventType;
import com.amplifyframework.core.configuration.AmplifyOutputsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class u0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ u0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return C3388u0.b();
            case 1:
                return ExposedDropdownMenuPopup_androidKt.LocalPopupTestTag$lambda$0();
            case 2:
                return Boolean.valueOf(SearchBarDefaults.enterAlwaysSearchBarScrollBehavior$lambda$1$lambda$0());
            case 3:
                return PackageVerificationSource._init_$_anonymous_();
            case 4:
                return TripSafetyViewConfigHelper.instance_delegate$lambda$0();
            case 5:
                return Unit.INSTANCE;
            case 6:
                return String0_commonMainKt.dot_confirm_modal_primary_button_delegate$lambda$0();
            case 7:
                return SummaryScreen.Content$lambda$0$0();
            case 8:
                return Long.valueOf(System.currentTimeMillis());
            case 9:
                return SafetyEventType._init_$_anonymous_();
            case 10:
                return AmplifyOutputsData.Auth.UsernameAttributes._init_$_anonymous_();
            default:
                return Unit.INSTANCE;
        }
    }
}
