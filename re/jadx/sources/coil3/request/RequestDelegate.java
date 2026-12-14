package coil3.request;

import coil3.RealImageLoader$execute$3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RequestDelegate.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface RequestDelegate {
    static /* synthetic */ Object awaitStarted$suspendImpl(RequestDelegate requestDelegate, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    default void assertActive() {
    }

    default Object awaitStarted(RealImageLoader$execute$3 realImageLoader$execute$3) {
        return awaitStarted$suspendImpl(this, realImageLoader$execute$3);
    }

    default void complete() {
    }

    default void start() {
    }
}
