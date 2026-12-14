package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.geo.routingv2.treatments.NavigationCameraValuesTreatment;
import com.amazon.lastmile.mobile.workflow.migration.LocalWorkflowInterceptorFactoryKt;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.android.accesspoints.business.elockers.openslot.OpenELockerSlotInteractor;
import com.amazon.rabbit.android.onroad.core.reasoncodeguardrails.ReasonCodeGuardrailsConfigModel;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda4(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.AVI_modal_scanner_drive_now_main_delegate$lambda$0();
            case 1:
                return NavigationCameraValuesTreatment.default_delegate$lambda$0();
            case 2:
                return LocalWorkflowInterceptorFactoryKt.LocalWorkflowInterceptorFactory$lambda$0();
            case 3:
                return MediaAnnotationController.setupShapeButtons$lambda$2();
            case 4:
                return OpenELockerSlotInteractor.defaultListener_delegate$lambda$0();
            case 5:
                return ReasonCodeGuardrailsConfigModel.Configurations._childSerializers$_anonymous_();
            case 6:
                return ContextualNavigationPointsManagerV3.clearContextualPoints$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Data._childSerializers$_anonymous_();
        }
    }
}
