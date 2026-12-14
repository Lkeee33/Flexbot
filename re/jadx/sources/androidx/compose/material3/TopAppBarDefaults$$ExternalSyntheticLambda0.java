package androidx.compose.material3;

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.DangerousGoodType;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.dvic.kmp.impl.resources.ActualResourceCollectorsKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.Questionnaire;
import com.amazon.rabbit.remoteconfig.model.FragmentResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class TopAppBarDefaults$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TopAppBarDefaults$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(TopAppBarDefaults.exitUntilCollapsedScrollBehavior$lambda$10$lambda$9());
            case 1:
                return LocalOnBackPressedDispatcherOwner.LocalOnBackPressedDispatcherOwner$lambda$0();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_timestampProvider_$lambda$0();
            case 4:
                return DangerousGoodType._init_$_anonymous_();
            case 5:
                return RabbitStateMachineFeatureAdapter.onOffDuty$lambda$0();
            case 6:
                return ActualResourceCollectorsKt.allFontResources_delegate$lambda$0();
            case 7:
                return String1_commonMainKt.vsa_grounding_question_description_delegate$lambda$0();
            case 8:
                return Questionnaire._childSerializers$_anonymous_$0();
            default:
                return FragmentResult._childSerializers$_anonymous_();
        }
    }
}
