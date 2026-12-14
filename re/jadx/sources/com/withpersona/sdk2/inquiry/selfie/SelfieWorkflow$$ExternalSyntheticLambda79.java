package com.withpersona.sdk2.inquiry.selfie;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigId;
import com.amazon.rabbit.android.remoteconfig.RemoteConfigRouter;
import com.amazon.rabbit.returns.business.revy.adolselection.ADOLSelectionView;
import com.squareup.workflow1.StatefulWorkflow;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SelfieWorkflow$$ExternalSyntheticLambda79 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SelfieWorkflow$$ExternalSyntheticLambda79(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SelfieWorkflow.renderShowInstructions$lambda$3((StatefulWorkflow.RenderContext) this.f$0, (SelfieWorkflow) this.f$1);
            case 1:
                return Boolean.valueOf(RemoteConfigRouter.isFeatureEnabledForServiceArea$lambda$2((RemoteConfigRouter) this.f$0, (RemoteConfigId) this.f$1));
            default:
                return ADOLSelectionView.showStationConfirmationModal$lambda$2((ADOLSelectionView) this.f$0, (String) this.f$1);
        }
    }
}
