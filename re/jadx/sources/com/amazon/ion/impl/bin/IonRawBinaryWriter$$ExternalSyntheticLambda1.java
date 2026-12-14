package com.amazon.ion.impl.bin;

import com.amazon.ion.impl._Private_RecyclingQueue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class IonRawBinaryWriter$$ExternalSyntheticLambda1 implements _Private_RecyclingQueue.Recycler {
    @Override // com.amazon.ion.impl._Private_RecyclingQueue.Recycler
    public final void recycle(Object obj) {
        ((IonRawBinaryWriter.PatchPoint) obj).clear();
    }
}
