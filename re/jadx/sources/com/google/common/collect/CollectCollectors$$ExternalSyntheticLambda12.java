package com.google.common.collect;

import com.amazon.bivisandroidkeyattestationsource.AuthorizationList;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda12 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CollectCollectors$$ExternalSyntheticLambda12(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((ImmutableBiMap.Builder) obj).buildOrThrow();
            default:
                return AuthorizationList.toYearMonth((String) obj);
        }
    }
}
