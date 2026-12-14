package com.squareup.workflow1.ui.backstack;

import com.squareup.workflow1.ui.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BackStackContainer.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/squareup/workflow1/ui/Named;", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
public final class BackStackContainer$update$named$1 extends Lambda implements Function1<Object, Named<?>> {
    public static final BackStackContainer$update$named$1 INSTANCE = new BackStackContainer$update$named$1();

    public BackStackContainer$update$named$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Named<?> invoke(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Named<>(it, "backstack");
    }
}
