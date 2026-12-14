package com.amazon.lastmile.mobile.services.rpc;

import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.serialization.BinaryFormat;

/* JADX INFO: compiled from: RpcChannel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000bJ$\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\rH¦@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H&J$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/RpcChannel;", "", "format", "Lkotlinx/serialization/BinaryFormat;", "getFormat", "()Lkotlinx/serialization/BinaryFormat;", "_call1", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", HistoryManagerImpl.INPUT_KEY, "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_call2", "Lkotlinx/coroutines/flow/Flow;", "(Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_call3", "_call4", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RpcChannel {
    Object _call1(String str, byte[] bArr, Continuation<? super byte[]> continuation);

    Object _call2(String str, Flow<byte[]> flow, Continuation<? super byte[]> continuation);

    Flow<byte[]> _call3(String path, byte[] input);

    Flow<byte[]> _call4(String path, Flow<byte[]> input);

    BinaryFormat getFormat();
}
