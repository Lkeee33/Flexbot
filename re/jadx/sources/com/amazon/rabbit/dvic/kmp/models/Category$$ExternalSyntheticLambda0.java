package com.amazon.rabbit.dvic.kmp.models;

import com.amazon.lastmile.itinerary.models.TerminationStatus;
import com.amazon.lastmile.mobile.tasks.QueryResponse;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.visualnav.internal.ui.managers.ArbitrarySafetyCuesManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class Category$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Category$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Category._childSerializers$_anonymous_();
            case 1:
                return TerminationStatus._init_$_anonymous_();
            case 2:
                return QueryResponse._childSerializers$_anonymous_();
            case 3:
                return Unit.INSTANCE;
            case 4:
                return String0_commonMainKt.AVI_scanned_scan_complete_btn_delegate$lambda$0();
            default:
                return ArbitrarySafetyCuesManager.draw$lambda$0$0();
        }
    }
}
