package com.amazon.lastmile.mobile.services;

import androidx.compose.ui.unit.IntSize;
import com.amazon.flex.scheduling.offers.replacement.ui.ReplacementOfferScreenKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class ServiceRegistryExtensionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 f$0;

    public /* synthetic */ ServiceRegistryExtensionsKt$$ExternalSyntheticLambda0(Function1 function1, int i2) {
        this.$r8$classId = i2;
        this.f$0 = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i2) {
            case 0:
                return ServiceRegistryExtensionsKt.dumpRemoteServices$lambda$1$0$0(function1, obj);
            default:
                return ReplacementOfferScreenKt.ReplacementOfferSheetContent$lambda$4$2$1$0(function1, (IntSize) obj);
        }
    }
}
