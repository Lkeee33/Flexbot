package io.rsocket.kotlin.internal;

import io.rsocket.kotlin.RSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReconnectableRSocket.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lio/rsocket/kotlin/internal/ReconnectState;", "", "()V", "Connected", "Connecting", "Failed", "Lio/rsocket/kotlin/internal/ReconnectState$Connecting;", "Lio/rsocket/kotlin/internal/ReconnectState$Failed;", "Lio/rsocket/kotlin/internal/ReconnectState$Connected;", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ReconnectState {

    /* JADX INFO: compiled from: ReconnectableRSocket.kt */
    public static final class Connected extends ReconnectState {
        public final RSocket rSocket;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(RSocket rSocket) {
            super(0);
            Intrinsics.checkNotNullParameter(rSocket, "rSocket");
            this.rSocket = rSocket;
        }

        public static Connected copy$default(Connected connected, RSocket rSocket, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                rSocket = connected.rSocket;
            }
            connected.getClass();
            Intrinsics.checkNotNullParameter(rSocket, "rSocket");
            return new Connected(rSocket);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Connected) && Intrinsics.areEqual(this.rSocket, ((Connected) obj).rSocket);
        }

        public final int hashCode() {
            return this.rSocket.hashCode();
        }

        public final String toString() {
            return "Connected(rSocket=" + this.rSocket + ')';
        }
    }

    /* JADX INFO: compiled from: ReconnectableRSocket.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/rsocket/kotlin/internal/ReconnectState$Connecting;", "Lio/rsocket/kotlin/internal/ReconnectState;", "()V", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Connecting extends ReconnectState {
        public static final Connecting INSTANCE = new Connecting();

        private Connecting() {
            super(0);
        }
    }

    /* JADX INFO: compiled from: ReconnectableRSocket.kt */
    public static final class Failed extends ReconnectState {
        public final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(Throwable error) {
            super(0);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static Failed copy$default(Failed failed, Throwable error, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                error = failed.error;
            }
            failed.getClass();
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) obj).error);
        }

        public final int hashCode() {
            return this.error.hashCode();
        }

        public final String toString() {
            return "Failed(error=" + this.error + ')';
        }
    }

    private ReconnectState() {
    }

    public /* synthetic */ ReconnectState(int i2) {
        this();
    }
}
