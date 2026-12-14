package com.amazon.lastmile.mobile.network.wire.frames;

import com.jayway.jsonpath.internal.function.text.Length;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.Buffer;

/* JADX INFO: compiled from: Frame.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/wire/frames/Frame;", "", "isAckEliciting", "", "()Z", Length.TOKEN_NAME, "", "getLength", "()I", "writeTo", "", "buffer", "Lkotlinx/io/Buffer;", "(Lkotlinx/io/Buffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Frame {
    int getLength();

    boolean isAckEliciting();

    Object writeTo(Buffer buffer, Continuation<? super Unit> continuation);
}
