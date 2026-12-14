package io.reactivex.rxjava3.core;

import com.google.common.collect.ImmutableListMultimap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class Observable$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Observable$$ExternalSyntheticLambda1(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return Observable.empty();
            default:
                return ImmutableListMultimap.builder();
        }
    }
}
