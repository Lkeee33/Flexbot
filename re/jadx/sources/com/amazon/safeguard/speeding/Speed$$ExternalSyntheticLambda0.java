package com.amazon.safeguard.speeding;

import androidx.compose.material.ripple.DebugRippleTheme;
import com.amazon.lastmile.mobile.workflow.resources.ActualResourceCollectorsKt;
import com.amazon.rabbit.android.presentation.autoassign.grocery.AutoAssignWaitForRoutePreparedInteractor;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.rabbit.platform.attestation.HTTPURLConnectionSigner;
import com.amazon.rabbit.routeassignment.presentation.routereadywithcart.AutoAssignRouteReadyWithCartInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonElementSerializer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class Speed$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Speed$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Speed._childSerializers$_anonymous_();
            case 1:
                return DebugRippleTheme.INSTANCE;
            case 2:
                return ActualResourceCollectorsKt.allPluralStringResources_delegate$lambda$0();
            case 3:
                return AutoAssignWaitForRoutePreparedInteractor.routeIsReady$lambda$2();
            case 4:
                return Unit.INSTANCE;
            case 5:
                return String0_commonMainKt.dvic_post_trip_desc_delegate$lambda$0();
            case 6:
                return Boolean.valueOf(HTTPURLConnectionSigner.IS_SIGNING_ENTIRE_BODY_ENABLED$lambda$0());
            case 7:
                return AutoAssignRouteReadyWithCartInteractor.onEvent$lambda$3();
            default:
                return JsonElementSerializer.descriptor$lambda$5$lambda$0();
        }
    }
}
