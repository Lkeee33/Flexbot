package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.geo.routingv2.treatments.ShowDeprecatedOnNavigationArrivingButtonTreatment;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.android.onroad.core.reasoncodeguardrails.ReasonCodeGuardrailsConfigModel;
import com.amazon.rabbit.android.presentation.scheduling.deeplink.SchedulingHandlerRegistrar;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda50 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda50(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.dot_repairs_made_delegate$lambda$0();
            case 1:
                return ShowDeprecatedOnNavigationArrivingButtonTreatment.default_delegate$lambda$0();
            case 2:
                return MediaAnnotationController.setupShapeButtons$lambda$3();
            case 3:
                return ReasonCodeGuardrailsConfigModel.CountryConfig._childSerializers$_anonymous_();
            case 4:
                return Boolean.valueOf(SchedulingHandlerRegistrar.record$lambda$0());
            case 5:
                return ContextualNavigationPointsManagerV3.generatePointAnnotationsForSafetyCues$lambda$0$0();
            default:
                return AmplifyOutputsDataImpl.Data._childSerializers$_anonymous_$0();
        }
    }
}
