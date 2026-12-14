package com.amazon.lastmile.mobile.network.wire.frames;

import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: PingFrame.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/lastmile/mobile/network/wire/frames/PingFrame;", "Lcom/amazon/lastmile/mobile/network/wire/frames/Frame;", "<init>", "()V", "isAckEliciting", "", "()Z", Length.TOKEN_NAME, "", "getLength", "()I", "writeTo", "", "buffer", "Lkotlinx/io/Buffer;", "(Lkotlinx/io/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PingFrame implements Frame {
    private final boolean isAckEliciting = true;
    private final int length;

    @Override // com.amazon.lastmile.mobile.network.wire.frames.Frame
    public int getLength() {
        return this.length;
    }

    @Override // com.amazon.lastmile.mobile.network.wire.frames.Frame
    /* JADX INFO: renamed from: isAckEliciting, reason: from getter */
    public boolean getIsAckEliciting() {
        return this.isAckEliciting;
    }

    @Override // com.amazon.lastmile.mobile.network.wire.frames.Frame
    public Object writeTo(Buffer buffer, Continuation<? super Unit> continuation) {
        buffer.writeByte((byte) 1);
        return Unit.INSTANCE;
    }
}
