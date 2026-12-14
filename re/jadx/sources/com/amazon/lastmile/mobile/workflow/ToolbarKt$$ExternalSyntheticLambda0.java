package com.amazon.lastmile.mobile.workflow;

import android.os.SystemClock;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.app.platform.InjectRabbitAppComponent;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ToolbarKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ToolbarKt$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ToolbarKt.LocalToolbarProvider$lambda$0();
            case 1:
                return UUID.randomUUID();
            case 2:
                return FulfillmentBundle._childSerializers$_anonymous_$1();
            case 3:
                return InjectRabbitAppComponent._get_userDataProvider_$lambda$0();
            case 4:
                return Long.valueOf(SystemClock.elapsedRealtime());
            default:
                return String0_commonMainKt.d2v_scan_instruction_delegate$lambda$0();
        }
    }
}
