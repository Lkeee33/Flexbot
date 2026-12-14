package com.amazon.rabbit.android.bunny;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: CoroutinesCompat.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"offerCompat", "", "E", "Lkotlinx/coroutines/channels/SendChannel;", "element", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)Z", "RabbitBunnyIntegration-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CoroutinesCompatKt {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static final <E> boolean offerCompat(SendChannel<? super E> sendChannel, E e2) {
        Intrinsics.checkNotNullParameter(sendChannel, "<this>");
        Object objMo20251trySendJP2dKIU = sendChannel.mo20251trySendJP2dKIU(e2);
        if (!(objMo20251trySendJP2dKIU instanceof ChannelResult.Closed)) {
            return ChannelResult.m22906isSuccessimpl(objMo20251trySendJP2dKIU);
        }
        Throwable thM22900exceptionOrNullimpl = ChannelResult.m22900exceptionOrNullimpl(objMo20251trySendJP2dKIU);
        if (thM22900exceptionOrNullimpl == null) {
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        throw thM22900exceptionOrNullimpl;
    }
}
