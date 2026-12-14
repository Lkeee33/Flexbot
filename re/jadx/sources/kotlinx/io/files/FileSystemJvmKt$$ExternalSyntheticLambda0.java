package kotlinx.io.files;

import com.amazon.lux.instrumentation.view.LuxViewComponentDelegate;
import com.amazon.rabbit.android.accessinformation.repository.FulfillmentSubstopRepositoryImpl;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.models.VehicleData;
import com.amazon.rabbit.olsen.QueryMessage;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManager;
import com.withpersona.sdk2.inquiry.appdomethreatevents.ThreatEventStateKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class FileSystemJvmKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FileSystemJvmKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return FileSystemJvmKt.mover_delegate$lambda$0();
            case 1:
                return LuxViewComponentDelegate.luxCollectors_delegate$lambda$0();
            case 2:
                return FulfillmentSubstopRepositoryImpl.substopBundleListType_delegate$lambda$0();
            case 3:
                return String0_commonMainKt.AVI_button_tunnel_is_unavailable_delegate$lambda$0();
            case 4:
                return VehicleData._childSerializers$_anonymous_();
            case 5:
                return QueryMessage._childSerializers$_anonymous_();
            case 6:
                return Unit.INSTANCE;
            case 7:
                return ContextualNavigationPointsManager.buildContextualPointFeatures$lambda$0$3();
            default:
                return ThreatEventStateKt.threatEventReceiver_delegate$lambda$0();
        }
    }
}
