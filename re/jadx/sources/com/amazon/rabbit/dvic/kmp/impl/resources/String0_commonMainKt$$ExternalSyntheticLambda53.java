package com.amazon.rabbit.dvic.kmp.impl.resources;

import com.amazon.rabbit.android.business.gating.CounterExtraPickupGate;
import com.amazon.visualnav.internal.ui.managers.ContextualNavigationPointsManagerV3;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class String0_commonMainKt$$ExternalSyntheticLambda53 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ String0_commonMainKt$$ExternalSyntheticLambda53(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return String0_commonMainKt.dvic_loading_retry_button_delegate$lambda$0();
            case 1:
                return CounterExtraPickupGate.isFromDisabledLocations$lambda$2();
            case 2:
                return Unit.INSTANCE;
            case 3:
                return ContextualNavigationPointsManagerV3.clearFreeDrivingSafetyCues$lambda$0();
            default:
                return AmplifyOutputsDataImpl.Geo.SearchIndices._childSerializers$_anonymous_();
        }
    }
}
