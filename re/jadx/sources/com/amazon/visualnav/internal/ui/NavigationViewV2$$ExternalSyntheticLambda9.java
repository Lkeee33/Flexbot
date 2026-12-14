package com.amazon.visualnav.internal.ui;

import com.amazon.lastmile.itinerary.models.FulfillmentCompletionStatus;
import com.amazon.lastmile.itinerary.models.QuestionActionType;
import com.amazon.rabbit.android.data.ptrs.model.ItemReasonCode;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.withpersona.sdk2.camera.camera2.Camera2Controller;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class NavigationViewV2$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ NavigationViewV2$$ExternalSyntheticLambda9(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(NavigationViewV2.isOnMapsWidgetEnhanced_delegate$lambda$0());
            case 1:
                return FulfillmentCompletionStatus._init_$_anonymous_();
            case 2:
                return QuestionActionType._init_$_anonymous_();
            case 3:
                return ItemReasonCode._init_$_anonymous_();
            case 4:
                return Drawable0_commonMainKt.ic_dvic_ungrounded_two_wheeler_delegate$lambda$0();
            case 5:
                return Long.valueOf(System.currentTimeMillis());
            default:
                return Camera2Controller.tryNextCameraChoice$lambda$2();
        }
    }
}
