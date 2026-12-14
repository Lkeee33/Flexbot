package com.amazon.rabbit.olsen.impl;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.lastmile.mobile.logging.Logger;
import com.amazon.lastmile.mobile.logging.Severity;
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession;
import io.ktor.websocket.Frame;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* JADX INFO: compiled from: KtorWebSocketClient.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"com/amazon/rabbit/olsen/impl/KtorWebSocketClient$connect$2$session$1", "Lcom/amazon/rabbit/olsen/impl/WebSocketSession;", "send", "", "text", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "client-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KtorWebSocketClient$connect$2$session$1 implements WebSocketSession {
    final /* synthetic */ DefaultClientWebSocketSession $$this$webSocket;
    final /* synthetic */ KtorWebSocketClient this$0;

    public KtorWebSocketClient$connect$2$session$1(KtorWebSocketClient ktorWebSocketClient, DefaultClientWebSocketSession defaultClientWebSocketSession) {
        this.this$0 = ktorWebSocketClient;
        this.$$this$webSocket = defaultClientWebSocketSession;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x004c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.amazon.rabbit.olsen.impl.WebSocketSession
    public java.lang.Object receive(kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1$receive$1
            if (r0 == 0) goto L13
            r0 = r10
            com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1$receive$1 r0 = (com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1$receive$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1$receive$1 r0 = new com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1$receive$1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r10)
            goto L45
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
        L34:
            io.ktor.client.plugins.websocket.DefaultClientWebSocketSession r10 = r9.$$this$webSocket
            io.ktor.websocket.DefaultWebSocketSession r10 = r10.$$delegate_0
            kotlinx.coroutines.channels.ReceiveChannel r10 = r10.getIncoming()
            r0.label = r3
            java.lang.Object r10 = r10.receive(r0)
            if (r10 != r1) goto L45
            return r1
        L45:
            io.ktor.websocket.Frame r10 = (io.ktor.websocket.Frame) r10
            boolean r2 = r10 instanceof io.ktor.websocket.Frame.Text
            r4 = 0
            if (r2 == 0) goto L72
            io.ktor.websocket.Frame$Text r10 = (io.ktor.websocket.Frame.Text) r10
            java.lang.String r10 = io.ktor.websocket.FrameCommonKt.readText(r10)
            com.amazon.rabbit.olsen.impl.KtorWebSocketClient r9 = r9.this$0
            com.amazon.lastmile.mobile.logging.Logger r9 = com.amazon.rabbit.olsen.impl.KtorWebSocketClient.access$getLogger$p(r9)
            java.lang.String r0 = r9.getTag()
            com.amazon.lastmile.mobile.logging.Severity r1 = com.amazon.lastmile.mobile.logging.Severity.Debug
            com.amazon.lastmile.mobile.logging.Severity r2 = r9.getMinSeverity()
            int r2 = r2.compareTo(r1)
            if (r2 > 0) goto L71
            java.lang.String r2 = "<<< "
            java.lang.String r2 = androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(r2, r10)
            r9.write(r1, r4, r0, r2)
        L71:
            return r10
        L72:
            com.amazon.rabbit.olsen.impl.KtorWebSocketClient r2 = r9.this$0
            com.amazon.lastmile.mobile.logging.Logger r2 = com.amazon.rabbit.olsen.impl.KtorWebSocketClient.access$getLogger$p(r2)
            java.lang.String r5 = r2.getTag()
            com.amazon.lastmile.mobile.logging.Severity r6 = com.amazon.lastmile.mobile.logging.Severity.Warn
            com.amazon.lastmile.mobile.logging.Severity r7 = r2.getMinSeverity()
            int r7 = r7.compareTo(r6)
            if (r7 > 0) goto L34
            io.ktor.websocket.FrameType r10 = r10.frameType
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Skipping non-text frame: "
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r10 = r7.toString()
            r2.write(r6, r4, r5, r10)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amazon.rabbit.olsen.impl.KtorWebSocketClient$connect$2$session$1.receive(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.amazon.rabbit.olsen.impl.WebSocketSession
    public Object send(String str, Continuation<? super Unit> continuation) {
        Logger logger = this.this$0.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Debug;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m(">>> ", str));
        }
        Object objSend = this.$$this$webSocket.$$delegate_0.send(new Frame.Text(str), continuation);
        return objSend == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
    }
}
