package io.rsocket.kotlin.payload;

import io.ktor.utils.io.core.ByteReadPacket;
import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: Payload.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Payload extends Closeable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Payload.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/rsocket/kotlin/payload/Payload$Companion;", "", "()V", "Empty", "Lio/rsocket/kotlin/payload/Payload;", "getEmpty", "()Lio/rsocket/kotlin/payload/Payload;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Payload Empty;

        static {
            ByteReadPacket.Companion.getClass();
            Empty = PayloadKt.Payload$default(ByteReadPacket.Empty, null, 2, null);
        }

        private Companion() {
        }

        public static Payload getEmpty() {
            return Empty;
        }
    }

    /* JADX INFO: compiled from: Payload.kt */
    public static final class DefaultImpls {
        public static void close(Payload payload) {
            payload.getData().close();
            ByteReadPacket metadata = payload.getMetadata();
            if (metadata != null) {
                metadata.close();
            }
        }

        public static Payload copy(Payload payload) {
            ByteReadPacket byteReadPacketCopy = payload.getData().copy();
            ByteReadPacket metadata = payload.getMetadata();
            return new DefaultPayload(byteReadPacketCopy, metadata != null ? metadata.copy() : null);
        }
    }

    Payload copy();

    ByteReadPacket getData();

    ByteReadPacket getMetadata();
}
