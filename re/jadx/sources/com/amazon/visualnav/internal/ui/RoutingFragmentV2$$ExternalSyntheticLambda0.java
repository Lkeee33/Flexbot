package com.amazon.visualnav.internal.ui;

import com.amazon.lastmile.itinerary.models.QuestionInformationWorkflowConstruct;
import com.amazon.rabbit.android.data.ptrs.model.MutableItem;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class RoutingFragmentV2$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ RoutingFragmentV2$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return RoutingFragmentV2.setUpViewModel$lambda$0$0();
            case 1:
                return Unit.INSTANCE;
            case 2:
                return Unit.INSTANCE;
            case 3:
                return QuestionInformationWorkflowConstruct._childSerializers$_anonymous_();
            case 4:
                return MutableItem._childSerializers$_anonymous_();
            case 5:
                return Unit.INSTANCE;
            default:
                return Drawable0_commonMainKt.ic_paper_inspection_delegate$lambda$0();
        }
    }
}
