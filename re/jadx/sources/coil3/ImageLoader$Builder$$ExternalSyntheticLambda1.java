package coil3;

import coil3.disk.UtilsKt;
import com.amazon.driversafety.safetyenforcement.enforcement.processors.HardCorneringEnforcementProcessor;
import com.amazon.lastmile.itinerary.models.itemquestions.QuestionBody;
import com.amazon.majixplatform.internal.SharedPreferenceConstants;
import com.amazon.rabbit.android.stopdetail.metrics.DeliverEaseMetricsHelper;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.config.SpeedingConfiguration;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class ImageLoader$Builder$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageLoader$Builder$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return UtilsKt.singletonDiskCache();
            case 1:
                return HardCorneringEnforcementProcessor.configuration_delegate$lambda$0();
            case 2:
                return QuestionBody._childSerializers$_anonymous_();
            case 3:
                return SharedPreferenceConstants.offlineTempPreferences_delegate$lambda$0();
            case 4:
                return DeliverEaseMetricsHelper.sharedExecutor_delegate$lambda$0();
            case 5:
                return String0_commonMainKt.dot_confirm_title_delegate$lambda$0();
            case 6:
                return SpeedingConfiguration._childSerializers$_anonymous_();
            default:
                return AmplifyOutputsDataImpl.Auth._childSerializers$_anonymous_$1();
        }
    }
}
