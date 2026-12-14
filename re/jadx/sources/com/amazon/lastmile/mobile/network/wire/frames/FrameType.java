package com.amazon.lastmile.mobile.network.wire.frames;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FrameType.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0080\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/amazon/lastmile/mobile/network/wire/frames/FrameType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "PING_FRAME", "ACK_FRAME", "ACK_ECN_FRAME", "RESET_STREAM_FRAME", "STOP_SENDING_FRAME", "CRYPTO_FRAME", "NEW_TOKEN_FRAME", "MAX_DATA_FRAME", "MAX_STREAM_DATA_FRAME", "BIDI_MAX_STREAMS_FRAME", "UNI_MAX_STREAMS_FRAME", "DATA_BLOCKED_FRAME", "STREAM_DATA_BLOCKED_FRAME", "BIDI_STREAM_BLOCKED_FRAME", "UNI_STREAM_BLOCKED_FRAME", "NEW_CONNECTION_ID_FRAME", "RETIRE_CONNECTION_ID_FRAME", "PATH_CHALLENGE_FRAME", "PATH_RESPONSE_FRAME", "CONNECTION_CLOSE_FRAME", "APPLICATION_CLOSE_FRAME", "HANDSHAKE_DONE_FRAME", "Companion", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum FrameType {
    PING_FRAME(1),
    ACK_FRAME(2),
    ACK_ECN_FRAME(3),
    RESET_STREAM_FRAME(4),
    STOP_SENDING_FRAME(5),
    CRYPTO_FRAME(6),
    NEW_TOKEN_FRAME(7),
    MAX_DATA_FRAME(16),
    MAX_STREAM_DATA_FRAME(17),
    BIDI_MAX_STREAMS_FRAME(18),
    UNI_MAX_STREAMS_FRAME(19),
    DATA_BLOCKED_FRAME(20),
    STREAM_DATA_BLOCKED_FRAME(21),
    BIDI_STREAM_BLOCKED_FRAME(22),
    UNI_STREAM_BLOCKED_FRAME(23),
    NEW_CONNECTION_ID_FRAME(24),
    RETIRE_CONNECTION_ID_FRAME(25),
    PATH_CHALLENGE_FRAME(26),
    PATH_RESPONSE_FRAME(27),
    CONNECTION_CLOSE_FRAME(28),
    APPLICATION_CLOSE_FRAME(29),
    HANDSHAKE_DONE_FRAME(30);

    private final int type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FrameType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0007¨\u0006\u000b"}, d2 = {"Lcom/amazon/lastmile/mobile/network/wire/frames/FrameType$Companion;", "", "<init>", "()V", "isStreamFrame", "", "frameType", "", "fromType", "Lcom/amazon/lastmile/mobile/network/wire/frames/FrameType;", "type", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FrameType fromType(int type) {
            for (FrameType frameType : FrameType.values()) {
                if (frameType.getType() == type) {
                    return frameType;
                }
            }
            return null;
        }

        public final boolean isStreamFrame(int frameType) {
            return (frameType & 248) == 8;
        }
    }

    FrameType(int i2) {
        this.type = i2;
    }

    public static EnumEntries<FrameType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }
}
