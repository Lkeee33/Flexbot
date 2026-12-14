package io.rsocket.kotlin.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamId.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class StreamId {
    private static final int MASK = Integer.MAX_VALUE;
    public volatile /* synthetic */ int streamId;
    public static final Companion Companion = new Companion(0);
    private static final /* synthetic */ AtomicIntegerFieldUpdater streamId$FU = AtomicIntegerFieldUpdater.newUpdater(StreamId.class, "streamId");

    /* JADX INFO: compiled from: StreamId.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/rsocket/kotlin/internal/StreamId$Companion;", "", "<init>", "()V", "", "MASK", "I", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public StreamId(int i2) {
        this.streamId = i2;
    }

    public final int next(IntMap<?> streamIds) {
        Intrinsics.checkNotNullParameter(streamIds, "streamIds");
        while (true) {
            int iAddAndGet = streamId$FU.addAndGet(this, 2) & Integer.MAX_VALUE;
            if (iAddAndGet != 0 && streamIds.indexOf(iAddAndGet) < 0) {
                return iAddAndGet;
            }
        }
    }
}
