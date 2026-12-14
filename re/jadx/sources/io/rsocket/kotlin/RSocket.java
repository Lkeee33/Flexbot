package io.rsocket.kotlin;

import io.ktor.utils.io.core.ByteReadPacket;
import io.rsocket.kotlin.payload.Payload;
import java.io.IOException;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: RSocket.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface RSocket extends CoroutineScope {

    /* JADX INFO: compiled from: RSocket.kt */
    public static final class DefaultImpls {
        public static Object fireAndForget(RSocket rSocket, Payload payload, Continuation<? super Unit> continuation) throws IOException {
            payload.close();
            RSocketKt.notImplemented("Fire and Forget");
            throw new KotlinNothingValueException();
        }

        public static Object metadataPush(RSocket rSocket, ByteReadPacket byteReadPacket, Continuation<? super Unit> continuation) {
            byteReadPacket.close();
            RSocketKt.notImplemented("Metadata Push");
            throw new KotlinNothingValueException();
        }

        public static Flow<Payload> requestChannel(RSocket rSocket, Payload initPayload, Flow<? extends Payload> payloads) throws IOException {
            Intrinsics.checkNotNullParameter(initPayload, "initPayload");
            Intrinsics.checkNotNullParameter(payloads, "payloads");
            initPayload.close();
            RSocketKt.notImplemented("Request Channel");
            throw new KotlinNothingValueException();
        }

        public static Object requestResponse(RSocket rSocket, Payload payload, Continuation<? super Payload> continuation) throws IOException {
            payload.close();
            RSocketKt.notImplemented("Request Response");
            throw new KotlinNothingValueException();
        }

        public static Flow<Payload> requestStream(RSocket rSocket, Payload payload) throws IOException {
            Intrinsics.checkNotNullParameter(payload, "payload");
            payload.close();
            RSocketKt.notImplemented("Request Stream");
            throw new KotlinNothingValueException();
        }
    }

    Object fireAndForget(Payload payload, ContinuationImpl continuationImpl);

    Object metadataPush(ByteReadPacket byteReadPacket, ContinuationImpl continuationImpl);

    Flow<Payload> requestChannel(Payload payload, Flow<? extends Payload> flow);

    Object requestResponse(Payload payload, ContinuationImpl continuationImpl);

    Flow<Payload> requestStream(Payload payload);
}
