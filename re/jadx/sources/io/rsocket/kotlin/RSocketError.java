package io.rsocket.kotlin;

import com.amazon.rabbit.android.error.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RSocketError.kt */
/* JADX INFO: loaded from: classes20.dex */
public abstract class RSocketError extends Throwable {
    public final int errorCode;

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class ApplicationError extends RSocketError {
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class Canceled extends RSocketError {
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class ConnectionClose extends RSocketError {
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class ConnectionError extends RSocketError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConnectionError(String message) {
            super(257, message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class Custom extends RSocketError {
        public static final Companion Companion = new Companion(0);
        public static final int MaxAllowedCode = -2;
        public static final int MinAllowedCode = 769;

        /* JADX INFO: compiled from: RSocketError.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lio/rsocket/kotlin/RSocketError$Custom$Companion;", "", "<init>", "()V", "", "MaxAllowedCode", "I", "MinAllowedCode", "rsocket-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i2) {
                this();
            }
        }
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class Invalid extends RSocketError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Invalid(String message) {
            super(ErrorCode.SYNC_FETCH_REGION_INFO, message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class Rejected extends RSocketError {
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static final class RejectedResume extends RSocketError {
    }

    /* JADX INFO: compiled from: RSocketError.kt */
    public static abstract class Setup extends RSocketError {

        /* JADX INFO: compiled from: RSocketError.kt */
        public static final class Invalid extends Setup {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Invalid(String message) {
                super(1, message);
                Intrinsics.checkNotNullParameter(message, "message");
            }
        }

        /* JADX INFO: compiled from: RSocketError.kt */
        public static final class Rejected extends Setup {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Rejected(String message) {
                super(3, message);
                Intrinsics.checkNotNullParameter(message, "message");
            }
        }

        /* JADX INFO: compiled from: RSocketError.kt */
        public static final class Unsupported extends Setup {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unsupported(String message) {
                super(2, message);
                Intrinsics.checkNotNullParameter(message, "message");
            }
        }
    }

    public RSocketError(int i2, String str) {
        super(str);
        this.errorCode = i2;
    }
}
