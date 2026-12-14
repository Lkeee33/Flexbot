package coil3;

import com.amazon.lastmile.itinerary.models.itemquestions.QuestionMetaData;
import com.amazon.majixplatform.internal.SharedPreferenceConstants;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcement.config.StationConfig;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class RealImageLoaderKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RealImageLoaderKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return RealImageLoaderKt.addServiceLoaderComponents$lambda$3();
            case 1:
                return QuestionMetaData._childSerializers$_anonymous_();
            case 2:
                return SharedPreferenceConstants.cellBasedOffline_delegate$lambda$0();
            case 3:
                return String0_commonMainKt.dot_navi_button_delegate$lambda$0();
            case 4:
                return StationConfig._childSerializers$_anonymous_();
            default:
                return AmplifyOutputsDataImpl.Auth._childSerializers$_anonymous_$2();
        }
    }
}
