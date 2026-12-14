package com.withpersona.sdk2.camera.analyzers;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import com.amazon.lastmile.itinerary.models.FulfillmentBasedItinerary;
import com.amazon.lastmile.itinerary.models.QuestionAction;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class MrzAnalyzer$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MrzAnalyzer$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MrzAnalyzer.textDetector_delegate$lambda$0();
            case 1:
                return Boolean.valueOf(DragGestureDetectorKt.detectDragGestures$lambda$5());
            case 2:
                return FulfillmentBasedItinerary._childSerializers$_anonymous_$6();
            case 3:
                return QuestionAction._childSerializers$_anonymous_();
            default:
                return Drawable0_commonMainKt.ic_dvic_ungrounded_three_wheeler_delegate$lambda$0();
        }
    }
}
