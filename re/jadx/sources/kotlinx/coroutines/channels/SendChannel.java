package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.selects.SelectClause2Impl;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface SendChannel<E> {

    /* JADX INFO: compiled from: Channel.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean close$default(SendChannel sendChannel, Throwable th, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i2 & 1) != 0) {
                th = null;
            }
            return sendChannel.close(th);
        }

        public static /* synthetic */ void isClosedForSend$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Deprecated
        public static <E> boolean offer(SendChannel<? super E> sendChannel, E e2) throws Throwable {
            Object objMo20251trySendJP2dKIU = sendChannel.mo20251trySendJP2dKIU(e2);
            if (ChannelResult.m22906isSuccessimpl(objMo20251trySendJP2dKIU)) {
                return true;
            }
            Throwable thM22900exceptionOrNullimpl = ChannelResult.m22900exceptionOrNullimpl(objMo20251trySendJP2dKIU);
            if (thM22900exceptionOrNullimpl == null) {
                return false;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(thM22900exceptionOrNullimpl);
        }
    }

    boolean close(Throwable th);

    SelectClause2Impl getOnSend();

    void invokeOnClose(Function1<? super Throwable, Unit> function1);

    boolean isClosedForSend();

    @Deprecated
    boolean offer(E e2);

    Object send(E e2, Continuation<? super Unit> continuation);

    /* JADX INFO: renamed from: trySend-JP2dKIU */
    Object mo20251trySendJP2dKIU(E e2);
}
