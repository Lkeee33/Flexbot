package com.amazon.rabbitjj.polaris;

import com.amazon.rabbitjj.polaris.datamodel.RtcmData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PolarisService.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/polaris/PolarisService;", "", "rtcmFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/rabbitjj/polaris/datamodel/RtcmData;", "getRtcmFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "initializeAndAuthenticateSucceed", "Lkotlinx/coroutines/flow/StateFlow;", "", "getInitializeAndAuthenticateSucceed", "()Lkotlinx/coroutines/flow/StateFlow;", "startRTCMStreaming", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopRTCMStreaming", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PolarisService {
    StateFlow<Boolean> getInitializeAndAuthenticateSucceed();

    SharedFlow<RtcmData> getRtcmFlow();

    Object startRTCMStreaming(Continuation<? super Unit> continuation);

    void stopRTCMStreaming();
}
