package com.swmansion.rnscreens;

import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.ui.layout.Placeable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class ScreenStack$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Ref$ObjectRef f$0;

    public /* synthetic */ ScreenStack$$ExternalSyntheticLambda4(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.$r8$classId = i2;
        this.f$0 = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.$r8$classId;
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        switch (i2) {
            case 0:
                return Boolean.valueOf(ScreenStack.onUpdate$lambda$5$2(ref$ObjectRef, (ScreenFragmentWrapper) obj));
            default:
                return FlowLayoutKt.breakDownItems_di9J0FM$lambda$0$0(ref$ObjectRef, (Placeable) obj);
        }
    }
}
