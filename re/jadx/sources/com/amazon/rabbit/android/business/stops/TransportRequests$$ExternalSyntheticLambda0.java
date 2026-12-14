package com.amazon.rabbit.android.business.stops;

import com.amazon.bivisandroidkeyattestationsource.AttestationApplicationId;
import com.amazon.rabbit.android.data.ptrs.model.TRandItems;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes28.dex */
public final /* synthetic */ class TransportRequests$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ TransportRequests$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return TransportRequests.lambda$updateTransportRequestsAndItems$0((TRandItems) obj);
            default:
                return ((AttestationApplicationId) obj).getEncoded();
        }
    }
}
