package s;

import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode;
import com.amazon.flex.scheduling.instantoffers.ui.HistogramView;
import com.amazon.flex.scheduling.offers.offerexperience.SchedulingShellAssembler;
import com.amazon.flex.scheduling.offers.offerexperience.SchedulingShellSelectionHolder;
import com.amazon.lastmile.app.platform.scope.loggedin.InjectLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.maps.visualnav.ViewportTrackingMode;
import com.amazon.maps.visualnav.ui.NavigationFooterView;
import com.amazon.rabbit.android.util.encryption.PicassoEncryptedImageLoader;
import com.amazon.rabbit.smartpackage.ui.QrScaffoldKt;
import com.amazon.rabbitjj.remoteconfigclient.JJRemoteConfigOverrideStoreImpl;
import com.amazon.visualnav.internal.ui.NavigationViewV2;
import com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes21.dex */
public final /* synthetic */ class d0$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ d0$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return d0.b((String) obj);
            case 1:
                return OnBackPressedDispatcher.eventInput_delegate$lambda$0((OnBackPressedDispatcher) obj);
            case 2:
                return Boolean.valueOf(TextFieldDecoratorModifierNode.applySemantics$lambda$8((TextFieldDecoratorModifierNode) obj));
            case 3:
                return Float.valueOf(HistogramView.maxBarAreaHeight_delegate$lambda$0((HistogramView) obj));
            case 4:
                return SchedulingShellAssembler.todayDashboardDelegate$lambda$2((SchedulingShellSelectionHolder) obj);
            case 5:
                return InjectLoggedInScopeComponentFinalRabbitAppComponent._get_loggedInScopedInstances_$lambda$18$0$1((InjectLoggedInScopeComponentFinalRabbitAppComponent) obj);
            case 6:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_minervaAnalyticsClientFactory_$lambda$0$0((InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent) obj);
            case 7:
                return NavigationFooterView.cancelNavButton_delegate$lambda$0((NavigationFooterView) obj);
            case 8:
                return PicassoEncryptedImageLoader.memoryCacheLazy$lambda$0((PicassoEncryptedImageLoader) obj);
            case 9:
                return QrScaffoldKt.QrScaffold$lambda$0$1$0$0((Function1) obj);
            case 10:
                return JJRemoteConfigOverrideStoreImpl.prefs_delegate$lambda$0((JJRemoteConfigOverrideStoreImpl) obj);
            case 11:
                return NavigationViewV2.externalTrackingModeChange$lambda$0((ViewportTrackingMode) obj);
            default:
                return DocumentStepStateManager.handleState$lambda$25((DocumentStepStateManager) obj);
        }
    }
}
