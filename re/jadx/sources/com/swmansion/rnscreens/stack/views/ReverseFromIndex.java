package com.swmansion.rnscreens.stack.views;

import java.util.ArrayList;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildDrawingOrderStrategyImpl.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ReverseFromIndex extends ChildrenDrawingOrderStrategyBase {
    public final int startIndex;

    public ReverseFromIndex(int i2) {
        super(0);
        this.startIndex = i2;
    }

    @Override // com.swmansion.rnscreens.stack.views.ChildrenDrawingOrderStrategy
    public final void apply(ArrayList drawingOperations) {
        Intrinsics.checkNotNullParameter(drawingOperations, "drawingOperations");
        if (this.enabled) {
            int i2 = this.startIndex;
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(drawingOperations); i2 < lastIndex; lastIndex--) {
                Collections.swap(drawingOperations, i2, lastIndex);
                i2++;
            }
        }
    }
}
