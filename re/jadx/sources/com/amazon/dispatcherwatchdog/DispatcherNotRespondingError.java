package com.amazon.dispatcherwatchdog;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DispatcherNotRespondingError.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \n2\u00060\u0001j\u0002`\u0002:\u0001\nB\u0017\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/dispatcherwatchdog/DispatcherNotRespondingError;", "Ljava/lang/Error;", "Lkotlin/Error;", "message", "", "root", "Lcom/amazon/dispatcherwatchdog/TraceNode;", "(Ljava/lang/String;Lcom/amazon/dispatcherwatchdog/TraceNode;)V", "getRoot", "()Lcom/amazon/dispatcherwatchdog/TraceNode;", "Companion", "DispatcherWatchDog"}, k = 1, mv = {1, 4, 1})
public class DispatcherNotRespondingError extends Error {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final TraceNode root;

    /* JADX INFO: compiled from: DispatcherNotRespondingError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/dispatcherwatchdog/DispatcherNotRespondingError$Companion;", "", "()V", "from", "Lcom/amazon/dispatcherwatchdog/DispatcherNotRespondingError;", "thread", "Ljava/lang/Thread;", "lastTrace", "", "Ljava/lang/StackTraceElement;", "root", "Lcom/amazon/dispatcherwatchdog/TraceNode;", "from$DispatcherWatchDog", "(Ljava/lang/Thread;[Ljava/lang/StackTraceElement;Lcom/amazon/dispatcherwatchdog/TraceNode;)Lcom/amazon/dispatcherwatchdog/DispatcherNotRespondingError;", "DispatcherWatchDog"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DispatcherNotRespondingError from$DispatcherWatchDog(final Thread thread, final StackTraceElement[] lastTrace, final TraceNode root) {
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(lastTrace, "lastTrace");
            Intrinsics.checkNotNullParameter(root, "root");
            final String str = "Dispatcher not responding (thread = " + thread.getName() + ", state = " + thread.getState() + ')';
            return new DispatcherNotRespondingError(str, root) { // from class: com.amazon.dispatcherwatchdog.DispatcherNotRespondingError$Companion$from$1
                {
                    DefaultConstructorMarker defaultConstructorMarker = null;
                }

                @Override // java.lang.Throwable
                public Throwable fillInStackTrace() {
                    setStackTrace(lastTrace);
                    return this;
                }
            };
        }
    }

    private DispatcherNotRespondingError(String str, TraceNode traceNode) {
        super(str);
        this.root = traceNode;
    }

    public /* synthetic */ DispatcherNotRespondingError(String str, TraceNode traceNode, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, traceNode);
    }

    public final TraceNode getRoot() {
        return this.root;
    }
}
