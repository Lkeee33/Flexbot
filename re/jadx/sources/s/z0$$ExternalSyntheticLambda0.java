package s;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.geospatial.offline.RegionManagerImpl;
import com.amazon.lastmile.itinerary.models.DelegatedScannableIdsWorkflowConstruct;
import com.amazon.lastmile.itinerary.models.LabelName;
import com.amazon.rabbit.android.mapsinterface.RabbitStateMachineFeatureAdapter;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.model.Strings;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import com.amazon.rabbit.remoteconfig.model.VersionMode;
import com.amazon.visualnav.internal.ui.views.NavigationViewPagerHolodeck;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class z0$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ z0$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return z0.a();
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodSetAnimationParamsValid$lambda$48());
            case 2:
                return Unit.INSTANCE;
            case 3:
                return RegionManagerImpl.getStorageRegions$lambda$0();
            case 4:
                return DelegatedScannableIdsWorkflowConstruct._childSerializers$_anonymous_();
            case 5:
                return LabelName._init_$_anonymous_();
            case 6:
                return RabbitStateMachineFeatureAdapter.stopTransporterAttributesChecks$lambda$0();
            case 7:
                return Drawable0_commonMainKt.ic_dvcr_front_defualt_delegate$lambda$0();
            case 8:
                return String1_commonMainKt.vsa_grounding_title_delegate$lambda$0();
            case 9:
                return Strings._childSerializers$_anonymous_();
            case 10:
                return SynchronizedMessageBusQueueServiceManagerInternal.inboxEnqueueProcessorChain$lambda$0$3();
            case 11:
                return VersionMode._init_$_anonymous_();
            case 12:
                return Unit.INSTANCE;
            case 13:
                return NavigationViewPagerHolodeck.resubscribe$lambda$1();
            default:
                return Unit.INSTANCE;
        }
    }
}
