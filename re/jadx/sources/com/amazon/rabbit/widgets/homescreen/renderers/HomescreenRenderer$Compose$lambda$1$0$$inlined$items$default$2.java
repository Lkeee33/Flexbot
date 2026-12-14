package com.amazon.rabbit.widgets.homescreen.renderers;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LazyDsl.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class HomescreenRenderer$Compose$lambda$1$0$$inlined$items$default$2 implements Function1<Integer, Object> {
    final /* synthetic */ List $items;
    final /* synthetic */ Function1 $key;

    public HomescreenRenderer$Compose$lambda$1$0$$inlined$items$default$2(Function1 function1, List list) {
        this.$key = function1;
        this.$items = list;
    }

    public final Object invoke(int i2) {
        return this.$key.invoke(this.$items.get(i2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
        return invoke(num.intValue());
    }
}
