package io.rsocket.kotlin.internal;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RSocketResponder.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class RSocketResponder$closeOnCompletion$1 extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ Closeable $closeable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RSocketResponder$closeOnCompletion$1(Closeable closeable) {
        super(1);
        this.$closeable = closeable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) throws IOException {
        this.$closeable.close();
        return Unit.INSTANCE;
    }
}
