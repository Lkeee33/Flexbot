package com.amazon.rabbit.platform.demo.subscriptions;

import androidx.compose.material.SwitchKt$$ExternalSyntheticLambda5;
import com.amazon.rabbit.platform.demo.models.LocalOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalOperationObserverImpl.kt */
/* JADX INFO: loaded from: classes16.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/platform/demo/subscriptions/LocalOperationObserverImpl;", "Lcom/amazon/rabbit/platform/demo/subscriptions/LocalOperationObserver;", "<init>", "()V", "listeners", "", "Lcom/amazon/rabbit/platform/demo/subscriptions/LocalOperationListener;", "addListener", "", "listener", "removeListener", "notify", "operation", "Lcom/amazon/rabbit/platform/demo/models/LocalOperation;", "notify$RabbitPlatformDemoLib_Android_release", "RabbitPlatformDemoLib-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocalOperationObserverImpl implements LocalOperationObserver {
    private final List<LocalOperationListener> listeners = new ArrayList();

    @Inject
    public LocalOperationObserverImpl() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeListener$lambda$0(LocalOperationListener localOperationListener, LocalOperationListener it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, localOperationListener);
    }

    @Override // com.amazon.rabbit.platform.demo.subscriptions.LocalOperationObserver
    public void addListener(LocalOperationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.add(listener);
    }

    public final void notify$RabbitPlatformDemoLib_Android_release(LocalOperation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((LocalOperationListener) it.next()).onOperationReceived(operation);
        }
    }

    @Override // com.amazon.rabbit.platform.demo.subscriptions.LocalOperationObserver
    public void removeListener(LocalOperationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.listeners, (Function1) new SwitchKt$$ExternalSyntheticLambda5(listener, 10));
    }
}
