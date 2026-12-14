package com.amazon.geo.mapsv2.util;

import com.amazon.lastmile.app.platform.scope.ondutysession.InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent;
import com.amazon.lastmile.itinerary.models.FulfillmentBasedItinerary;
import com.amazon.lastmile.itinerary.models.PhotoAttributesWorkflowConstruct;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class AmazonMapsModule$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ AmazonMapsModule$$ExternalSyntheticLambda7(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AmazonMapsModule.compassManager_delegate$lambda$0();
            case 1:
                return InjectOnDutySessionScopeComponentFinalLoggedInScopeComponentFinalRabbitAppComponent._get_safeguardConfigDownLoaderImpl_$lambda$0();
            case 2:
                return FulfillmentBasedItinerary._childSerializers$_anonymous_();
            case 3:
                return PhotoAttributesWorkflowConstruct._childSerializers$_anonymous_();
            default:
                return Drawable0_commonMainKt.ic_dvcr_cab_two_wheeler_delegate$lambda$0();
        }
    }
}
