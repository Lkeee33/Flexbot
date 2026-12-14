package androidx.window.embedding;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import com.amazon.flex.scheduling.instantoffers.ui.reach.InstantOfferReachViewModelFactory;
import com.amazon.rabbit.android.data.device.ForceRefreshPushNotificationHandler;
import com.amazon.rabbit.android.presentation.debug.DebugOptionsActivity;
import com.amazon.rabbit.android.presentation.navigation.shim.NavigationShimActivity;
import com.amazon.rabbit.platform.messagebus.SynchronizedMessageBusQueueServiceManagerInternal;
import com.amazon.visualnav.internal.ui.views.NavigationViewPagerHolodeck;
import com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepFragment;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes22.dex */
public final /* synthetic */ class SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda60 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SafeActivityEmbeddingComponentProvider$$ExternalSyntheticLambda60(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodUpdateSplitAttributesWithTokenValid$lambda$33((SafeActivityEmbeddingComponentProvider) obj));
            case 1:
                return TextFieldSelectionState.derivedVisibleContentBounds_delegate$lambda$0((TextFieldSelectionState) obj);
            case 2:
                return InstantOfferReachViewModelFactory.create$lambda$0((CoroutineScope) obj);
            case 3:
                return ForceRefreshPushNotificationHandler.updateWeblabs$lambda$0((ForceRefreshPushNotificationHandler) obj);
            case 4:
                return DebugOptionsActivity.setupDebugOptions$lambda$8((DebugOptionsActivity) obj);
            case 5:
                return Boolean.valueOf(NavigationShimActivity.isMfnClientIdEnabled_delegate$lambda$0((NavigationShimActivity) obj));
            case 6:
                return SynchronizedMessageBusQueueServiceManagerInternal.inboxEnqueueProcessorChain$lambda$0$1((SynchronizedMessageBusQueueServiceManagerInternal) obj);
            case 7:
                return NavigationViewPagerHolodeck.tripObserver_delegate$lambda$0((NavigationViewPagerHolodeck) obj);
            default:
                return GovernmentIdStepFragment.viewEnvironment_delegate$lambda$0((GovernmentIdStepFragment) obj);
        }
    }
}
