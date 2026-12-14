package io.rsocket.kotlin.internal;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloseOperations.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
public /* synthetic */ class CloseOperationsKt$onUndeliveredCloseable$1 extends FunctionReferenceImpl implements Function1<Closeable, Unit> {
    public static final CloseOperationsKt$onUndeliveredCloseable$1 INSTANCE = new CloseOperationsKt$onUndeliveredCloseable$1();

    public CloseOperationsKt$onUndeliveredCloseable$1() {
        super(1, Closeable.class, "close", "close()V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Closeable closeable) throws IOException {
        Closeable p0 = closeable;
        Intrinsics.checkNotNullParameter(p0, "p0");
        p0.close();
        return Unit.INSTANCE;
    }
}
