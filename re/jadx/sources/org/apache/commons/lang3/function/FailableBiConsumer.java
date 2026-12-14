package org.apache.commons.lang3.function;

import com.google.crypto.tink.mac.AesCmacProtoSerialization$$ExternalSyntheticLambda0;
import java.lang.Throwable;

/* JADX INFO: loaded from: classes20.dex */
@FunctionalInterface
public interface FailableBiConsumer<T, U, E extends Throwable> {
    public static final FailableBiConsumer NOP = new AesCmacProtoSerialization$$ExternalSyntheticLambda0();

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(Object obj, Object obj2) throws Throwable {
    }

    static <T, U, E extends Throwable> FailableBiConsumer<T, U, E> nop() {
        return NOP;
    }

    void accept(Long l2, Integer num) throws Throwable;
}
