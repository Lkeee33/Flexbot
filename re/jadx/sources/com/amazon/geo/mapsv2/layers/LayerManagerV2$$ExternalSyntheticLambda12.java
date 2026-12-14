package com.amazon.geo.mapsv2.layers;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.rabbit.activityhub.standingsV3.recordkeeping.RequestRecordStatusProvider;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorActivity;
import com.amazon.rabbit.android.presentation.wayfinding.WayfindingSelectionFragment;
import com.amazon.rabbit.lasthundredyards.models.Substop;
import com.amazon.rabbit.platform.context.DataStoreResourceProvider;
import com.amazon.rabbit.platform.tasks.taskhandlers.RabbitDatastoreUpsertInput;
import com.amazon.rabbit.quickcommerce.QuickCommerceGatingManagerImpl;
import com.amazon.rabbitjj.jackjack.rabbit.JackJackConnectionFragment;
import com.amazon.visualnav.internal.ui.views.InstructionViewHolodeck;
import com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class LayerManagerV2$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LayerManagerV2$$ExternalSyntheticLambda12(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                return LayerManagerV2.setLayerVisible$lambda$0((String) obj);
            case 1:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isMethodClearActivityStackAttributesCalculatorValid$lambda$58((SafeActivityEmbeddingComponentProvider) obj));
            case 2:
                return RequestRecordStatusProvider.initWaitJobs$lambda$0((RequestRecordStatusProvider) obj);
            case 3:
                return InjectRabbitAppComponent._get_whatsNewConfigManager_$lambda$0$0$0$0((InjectRabbitAppComponent) obj);
            case 4:
                return DriverGuidanceExecutorActivity.onBackPressed$lambda$0((DriverGuidanceExecutorActivity) obj);
            case 5:
                return WayfindingSelectionFragment.showSecureAccessAlert$lambda$1((WayfindingSelectionFragment) obj);
            case 6:
                return Boolean.valueOf(Substop._get_state_$lambda$4((Substop) obj));
            case 7:
                return DataStoreResourceProvider.upsert$lambda$0((RabbitDatastoreUpsertInput) obj);
            case 8:
                return Boolean.valueOf(QuickCommerceGatingManagerImpl.shortReservationWeblabIsT3OrGreater_delegate$lambda$0((QuickCommerceGatingManagerImpl) obj));
            case 9:
                return JackJackConnectionFragment.setupPairViews$lambda$0((JackJackConnectionFragment) obj);
            case 10:
                return InstructionViewHolodeck.laneGuidanceViewFrame_delegate$lambda$0((InstructionViewHolodeck) obj);
            default:
                return SelfieStepStateManager.renderCapture$lambda$58((SelfieStepStateManager) obj);
        }
    }
}
