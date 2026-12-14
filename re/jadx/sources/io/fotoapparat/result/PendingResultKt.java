package io.fotoapparat.result;

import io.fotoapparat.hardware.ExecutorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PendingResult.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class PendingResultKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void notifyCallbackOnMainThread(final T t2, final Function1<? super T, Unit> function1) {
        ExecutorKt.executeMainThread(new Function0<Unit>() { // from class: io.fotoapparat.result.PendingResultKt.notifyCallbackOnMainThread.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                function1.invoke(t2);
                return Unit.INSTANCE;
            }
        });
    }
}
