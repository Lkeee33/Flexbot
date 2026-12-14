package com.amazon.lastmile.itinerary.models;

import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionCardViewModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.visualnav.internal.ui.camera.NavigationCameraV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class QuestionMetaData$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QuestionMetaData$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return QuestionMetaData._childSerializers$_anonymous_$2();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return FulfillmentUpdate._childSerializers$_anonymous_$1();
            case 3:
                return Integer.valueOf(RouteInjectionCardViewModel._init_$lambda$1());
            case 4:
                return Drawable0_commonMainKt.meridian_error_delegate$lambda$0();
            case 5:
                return NavigationCameraV2.showFollowMeView$lambda$1();
            default:
                return Unit.INSTANCE;
        }
    }
}
