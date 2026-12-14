package aws.smithy.kotlin.runtime.io;

import java.io.Closeable;
import java.io.IOException;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Closeable.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CloseableKt {
    public static final void closeIfCloseable(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof Closeable) {
            ((Closeable) obj).close();
        }
    }

    public static final <C extends Closeable, R> R use(C c2, Function1<? super C, ? extends R> block) throws IOException {
        Intrinsics.checkNotNullParameter(c2, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            R rInvoke = block.invoke(c2);
            InlineMarker.finallyStart(1);
            c2.close();
            InlineMarker.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                try {
                    c2.close();
                } catch (Throwable th2) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th2;
                }
            } catch (Throwable th3) {
                ExceptionsKt__ExceptionsKt.addSuppressed(th, th3);
            }
            throw th;
        }
    }
}
