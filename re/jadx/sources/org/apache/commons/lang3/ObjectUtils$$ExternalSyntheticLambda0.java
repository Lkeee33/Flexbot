package org.apache.commons.lang3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;
import org.apache.commons.lang3.function.FailableBiConsumer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class ObjectUtils$$ExternalSyntheticLambda0 implements Arrangement.SpacingAlignmentCalculator, FailableBiConsumer {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ObjectUtils$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // org.apache.commons.lang3.function.FailableBiConsumer
    public void accept(Long l2, Integer num) throws InterruptedException {
        this.f$0.wait(l2.longValue(), num.intValue());
    }

    @Override // androidx.compose.foundation.layout.Arrangement.SpacingAlignmentCalculator
    public int align(int i2, LayoutDirection layoutDirection) {
        return Arrangement.aligned$lambda$1((Alignment.Vertical) this.f$0, i2, layoutDirection);
    }
}
