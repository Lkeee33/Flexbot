package io.reactivex.rxjava3.core;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class Flowable$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Flowable$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Flowable.just(obj);
            default:
                return ((ImmutableMap.Builder) obj).buildOrThrow();
        }
    }
}
